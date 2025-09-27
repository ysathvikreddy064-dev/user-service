package com.javaexpress.user_service.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.javaexpress.user_service.model.RoleBasedAuthority;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter

public class CredentialDto {

    private int credentialId;

    private String username;
    private String password;
    private RoleBasedAuthority roleBasedAuthority;
    private Boolean isEnabled;
    private Boolean isAccountNonExpired;
    private Boolean isAccountNonLocked;
    private Boolean isCredentialNonExpired;

    @JsonProperty("User")
    private UserDto userDto;

}
