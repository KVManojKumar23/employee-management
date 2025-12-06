package com.employee.service;

import com.employee.dto.AddressDTO;
import com.employee.entity.Address;
import com.employee.exception.AddressNotFound;
import com.employee.repository.AddressRepo;
import com.employee.service.interfaces.IAddress;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AddressService implements IAddress {

    private final AddressRepo addressRepo;

    public AddressService(AddressRepo addressRepo) {
        this.addressRepo = addressRepo;
    }

    private AddressDTO convertToDto(Address address) {
        return AddressDTO.builder()
                .id(address.getId())
                .address1(address.getAddress1())
                .address2(address.getAddress2())
                .landMark(address.getLandMark())
                .pin(address.getPin())
                .city(address.getCity())
                .state(address.getState())
                .country(address.getCountry())
                .build();
    }

    @Override
    public void updateAddress(AddressDTO addressDTO) {
        Address address = this.addressRepo.findById(addressDTO.getId())
                .orElseThrow(() -> new AddressNotFound("Address Not Found"));
        address.setAddress1(addressDTO.getAddress1());
        address.setAddress2(addressDTO.getAddress2());
        address.setLandMark(addressDTO.getLandMark());
        address.setCity(addressDTO.getCity());
        address.setState(addressDTO.getState());
        address.setCountry(addressDTO.getCountry());
        address.setPin(addressDTO.getPin());
        this.addressRepo.save(address);
    }

    @Override
    public AddressDTO getById(int id) {
        Address address = this.addressRepo.findById(id)
                .orElseThrow(() -> new AddressNotFound("Address Not Found"));
        return convertToDto(address);
    }

    @Override
    public List<AddressDTO> getAllAddress() {
        List<Address> addresses = this.addressRepo.findAll();
        return addresses.stream().map(this::convertToDto).toList();
    }
}
