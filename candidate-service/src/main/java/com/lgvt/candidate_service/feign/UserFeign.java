package com.lgvt.candidate_service.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@FeignClient(name = "USER-SERVICE")
public interface UserFeign {
    @GetMapping("/hello")
    String hello();

    @GetMapping("/api/auth/userexists/{id}")
    ResponseEntity<Boolean> checkIfUserExists(@PathVariable("id") int id);
}
