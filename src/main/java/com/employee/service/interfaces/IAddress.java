package com.employee.service.interfaces;

import com.employee.dto.AddressDTO;

import java.util.List;

public interface IAddress {

    void updateAddress(AddressDTO addressDTO);
    AddressDTO getById(int id);
    List<AddressDTO> getAllAddress();
}
