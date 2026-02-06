package com.microservice.payments.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "msvc-enrollment", url = "localhost:8080/api/enrollment")
public interface EnrollmentClient {

    @GetMapping("/is-enrolled")
    boolean isUserEnrolledInCourse(@RequestParam("userId") Long userId, @RequestParam("courseId") Long courseId);

}
