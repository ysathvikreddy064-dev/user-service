package com.javaexpress.user_service.Helper;

import org.springframework.beans.BeanUtils;

import com.javaexpress.user_service.dto.CredentialDto;
import com.javaexpress.user_service.dto.UserDto;
import com.javaexpress.user_service.model.Credential;


public interface CrdentialMappingHelper {

    public static CredentialDto map(Credential dbCredential){
        CredentialDto credentialDto = new CredentialDto();
        BeanUtils.copyProperties(dbCredential, credentialDto);
        
        if(dbCredential.getUser()!=null){
            UserDto userDto = new UserDto();
            BeanUtils.copyProperties(dbCredential.getUser(), userDto);
            credentialDto.setUserDto(userDto);
       }
        return credentialDto;
    }
}
