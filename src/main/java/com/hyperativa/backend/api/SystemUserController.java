package com.hyperativa.backend.api;

import com.hyperativa.backend.api.request.CreateSystemUserRequest;
import com.hyperativa.backend.service.SystemUserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/api/systemuser")
@RequiredArgsConstructor
@Slf4j
public class SystemUserController {

    private final SystemUserService systemUserService;

    @PostMapping("/new")
    public ResponseEntity<Void> createSystemUser(@RequestBody CreateSystemUserRequest createSystemUserRequest){
        log.info("Creating system user {}", createSystemUserRequest.getUsername());
        String createdSystemUserId = systemUserService.createSystemUser(createSystemUserRequest);

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(createdSystemUserId)
                .toUri();

        return ResponseEntity.created(location).build();
    }
}
