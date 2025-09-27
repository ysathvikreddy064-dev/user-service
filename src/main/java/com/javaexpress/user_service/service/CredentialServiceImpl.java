package com.javaexpress.user_service.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.javaexpress.user_service.Helper.CrdentialMappingHelper;
import com.javaexpress.user_service.dto.CredentialDto;
import com.javaexpress.user_service.model.Credential;
import com.javaexpress.user_service.repository.CredentialRepository;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class CredentialServiceImpl {

    @Autowired
    private CredentialRepository credentialRepository;

    public CredentialDto findByUsername(String username){
        Optional<Credential>optional = credentialRepository.findByUsername(username);
        if(optional.isPresent()){
            Credential dbCredential = optional.get();
            return CrdentialMappingHelper.map(dbCredential);
        }else {
            throw new RuntimeException("UserName not found in Db");
        }
    }
}
