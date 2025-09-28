package com.hyperativa.backend.api.request;

import lombok.Data;

@Data
public class CreateSystemUserRequest {
    private String username;
    private String password;
}
