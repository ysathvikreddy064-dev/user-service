package com.javaexpress.user_service.Helper; // lowercase is convention

import org.springframework.beans.BeanUtils;

import com.javaexpress.user_service.dto.CredentialDto;
import com.javaexpress.user_service.dto.UserDto;
import com.javaexpress.user_service.model.Credential;
import com.javaexpress.user_service.model.User;

public final class UserMappingHelper {

    private UserMappingHelper() {} // prevent instantiation

    // DTO -> Entity
    public static User map(UserDto userDto) {
        if (userDto == null) return null;

        User user = new User();
        BeanUtils.copyProperties(userDto, user);

        if (userDto.getCredentialDto() != null) {
            Credential credential = new Credential();
            BeanUtils.copyProperties(userDto.getCredentialDto(), credential);
            credential.setUser(user);   // keep both sides consistent if bidirectional
            user.setCredential(credential);
        }

        return user; // ✅ return user
    }

    // Entity -> DTO
    public static UserDto map(User user) {
        if (user == null) return null;

        UserDto dto = new UserDto();
        BeanUtils.copyProperties(user, dto);

        if (user.getCredential() != null) {
            CredentialDto cdto = new CredentialDto();
            BeanUtils.copyProperties(user.getCredential(), cdto);
            dto.setCredentialDto(cdto);
        }

        return dto; // ✅ return dto
    }
}
