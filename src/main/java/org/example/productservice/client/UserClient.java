package org.example.productservice.client;

import org.example.productservice.model.dto.response.ApiResponse;
import org.example.productservice.model.dto.response.AppUserResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "auth-service", path = "/api/v1/profiles")
public interface UserClient {
    @GetMapping
    ApiResponse<AppUserResponse> getCurrentUserProfile();
}
