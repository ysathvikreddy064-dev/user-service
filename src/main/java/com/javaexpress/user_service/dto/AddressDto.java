package com.javaexpress.user_service.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class AddressDto {

    private int addressId;
    private String fullAddress;
    private String postalcode;
    private String city;

    @JsonProperty("user")
    private UserDto userDto;
}
