package com.hyperativa.backend.service;

import com.hyperativa.backend.api.request.CreateSystemUserRequest;
import com.hyperativa.backend.model.SystemUser;
import com.hyperativa.backend.repository.SystemUserRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.util.UUID;

@ExtendWith(MockitoExtension.class)
public class SystemUserServiceTest {

    @Mock
    private SystemUserRepository systemUserRepository;

    @InjectMocks
    private SystemUserService systemUserService;

    @Test
    public void shouldSaveUserWhenUserNotExists(){
        Mockito.when(systemUserRepository.findByUsername("username")).thenReturn(Optional.empty());
        CreateSystemUserRequest createSystemUserRequest = new CreateSystemUserRequest();
        createSystemUserRequest.setUsername("username");
        createSystemUserRequest.setPassword("password");
        var createdUserId = systemUserService.createSystemUser(createSystemUserRequest);
        Assertions.assertNotNull(createdUserId);
        try{
            UUID.fromString(createdUserId);
        }catch (Exception e){
            Assertions.fail();
        }
    }

    @Test
    public void shouldThrowExceptionWhenUserExists(){
        try{
            Mockito.when(systemUserRepository.findByUsername("username")).thenReturn(Optional.of(buildSystemUser()));
            CreateSystemUserRequest createSystemUserRequest = new CreateSystemUserRequest();
            createSystemUserRequest.setUsername("username");
            createSystemUserRequest.setPassword("password");
            systemUserService.createSystemUser(createSystemUserRequest);
            Assertions.fail();
        }catch (Exception e){
            Assertions.assertEquals("Username already exists, try another one", e.getMessage());
        }
    }

    public SystemUser buildSystemUser(){
        SystemUser systemUser = new SystemUser();
        systemUser.setUsername("username");
        systemUser.setPassword("password");
        return systemUser;
    }
}
