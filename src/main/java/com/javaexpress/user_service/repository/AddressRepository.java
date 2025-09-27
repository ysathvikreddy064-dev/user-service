package com.javaexpress.user_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.javaexpress.user_service.model.Address;

public interface AddressRepository extends JpaRepository<Address, Integer>{

}
