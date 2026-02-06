package com.microservice.course.services;

import com.microservice.course.exception.StorageLimitExceededException;
import com.microservice.course.exception.VideoDurationExceededException;
import com.microservice.course.persistence.LessonRepository;
import org.mp4parser.IsoFile;
import org.mp4parser.boxes.iso14496.part12.MovieHeaderBox;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import software.amazon.awssdk.auth.credentials.AwsBasicCredentials;
import software.amazon.awssdk.auth.credentials.StaticCredentialsProvider;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;

import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;
import java.util.UUID;

@Service
public class VideoStorageService {


    // 1. Inyectamos las variables que viste en Medium
    @Value("${application.cloudflare.r2.access-key}")
    private String accessKey;

    @Value("${application.cloudflare.r2.secret-key}")
    private String secretKey;

    @Value("${application.cloudflare.r2.endpoint}")
    private String endpoint;

    @Value("${application.cloudflare.r2.bucket-name}")
    private String bucketName;

    @Value("${application.cloudflare.r2.public-url}")
    private String publicUrl;

    @Autowired
    private LessonRepository lessonRepository;

    private final long MAX_STORAGE_BYTES = 10737418240L; // 10 GB

    // 2. Creamos el cliente internamente o mediante un Bean
    private S3Client getS3Client() {
        return S3Client.builder()
                .endpointOverride(URI.create(endpoint))
                .region(Region.of("auto"))
                .credentialsProvider(StaticCredentialsProvider.create(
                        AwsBasicCredentials.create(accessKey, secretKey)))
                .build();
    }

    public String uploadVideo(MultipartFile file) throws IOException {
        // VALIDACIÓN 1: Espacio en R2 (Los 10GB)
        Long currentUsedSpace = lessonRepository.sumAllSizeBytes();
        if (currentUsedSpace == null) currentUsedSpace = 0L;

        if ((currentUsedSpace + file.getSize()) > MAX_STORAGE_BYTES) {
            throw new StorageLimitExceededException("Límite de almacenamiento gratuito alcanzado (10GB)");
        }

        // VALIDACIÓN 2: Duración (Los 5 minutos)
        double durationSeconds = getVideoDuration(file);
        if (durationSeconds > 300) {
            throw new VideoDurationExceededException("El video supera los 5 minutos permitidos");
        }

        // PROCESO DE SUBIDA (Ahora sí usamos las variables)
        String fileName = UUID.randomUUID() + "-" + file.getOriginalFilename();

        PutObjectRequest putObjectRequest = PutObjectRequest.builder()
                .bucket(bucketName) // Usamos la variable inyectada
                .key(fileName)
                .contentType(file.getContentType())
                .build();

        getS3Client().putObject(putObjectRequest, RequestBody.fromBytes(file.getBytes()));

        // Retornamos la URL completa usando la variable publicUrl
        return publicUrl + "/" + fileName;
    }

    // Método para obtener duración (necesita la librería isoparser)
    private double getVideoDuration(MultipartFile file) throws IOException {
        try (InputStream is = file.getInputStream();
             ReadableByteChannel rbc = Channels.newChannel(is);
             IsoFile isoFile = new IsoFile(rbc)) {
            MovieHeaderBox mhb = isoFile.getMovieBox().getMovieHeaderBox();
            return (double) mhb.getDuration() / mhb.getTimescale();
        } catch (Exception e) {
            throw new RuntimeException("Error al validar la duración del video");
        }
    }


}
