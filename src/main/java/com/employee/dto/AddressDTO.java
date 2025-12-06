package com.employee.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AddressDTO {

    private int id;
    private String landMark;
    private String address1;
    private String address2;
    private String city;
    private String state;
    private String country;
    private int pin;
}
