package com.hyperativa.backend.service;

import com.hyperativa.backend.api.request.CreateSystemUserRequest;
import com.hyperativa.backend.exception.UsernameExistsException;
import com.hyperativa.backend.model.SystemUser;
import com.hyperativa.backend.repository.SystemUserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class SystemUserService {

    private final SystemUserRepository systemUserRepository;

    public String createSystemUser(CreateSystemUserRequest request){
        if(systemUserRepository.findByUsername(request.getUsername()).isPresent()){
            log.error("Username {} already exists in database.", request.getUsername());
            throw new UsernameExistsException("Username already exists, try another one");
        }
        SystemUser systemUser = new SystemUser();
        systemUser.setUsername(request.getUsername());
        systemUser.setPassword(new BCryptPasswordEncoder().encode(request.getPassword()));
        systemUserRepository.save(systemUser);
        return systemUser.getId();
    }
}
