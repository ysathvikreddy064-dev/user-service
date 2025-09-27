package com.javaexpress.user_service.service;

import com.javaexpress.user_service.dto.AddressDto;

public interface AddressService {

    AddressDto save(AddressDto addressDto);
    AddressDto findById(Integer addressId);
}
