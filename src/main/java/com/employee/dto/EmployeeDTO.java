package com.employee.dto;

import com.employee.entity.enums.Gender;
import com.employee.entity.enums.Status;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeDTO {

    private int id;
    private String name;
    private String designation;
    private String employeeId;
    private boolean active;
    private Status status;
    private Gender gender;
    private String phoneNumber;
    private DepartmentDTO department;
    private AddressDTO address;
}
