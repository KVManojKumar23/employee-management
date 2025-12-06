package com.employee.service;

import com.employee.dto.AddressDTO;
import com.employee.dto.DepartmentDTO;
import com.employee.dto.EmployeeDTO;
import com.employee.entity.Address;
import com.employee.entity.Department;
import com.employee.entity.Employee;
import com.employee.exception.DepartmentNotFound;
import com.employee.exception.EmployeeNotFound;
import com.employee.repository.DepartmentRepo;
import com.employee.repository.EmployeeRepo;
import com.employee.service.interfaces.IEmployee;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Random;

@Service
public class EmployeeService implements IEmployee {

    private final EmployeeRepo employeeRepo;
    private final DepartmentRepo departmentRepo;

    public EmployeeService(EmployeeRepo employeeRepo, DepartmentRepo departmentRepo) {
        this.employeeRepo = employeeRepo;
        this.departmentRepo = departmentRepo;
    }

    private DepartmentDTO convertToDto(Department department) {
        return DepartmentDTO.builder()
                .id(department.getId())
                .name(department.getName())
                .code(department.getCode())
                .description(department.getDescription())
                .build();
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


    private EmployeeDTO convertToDto(Employee employee) {
        return EmployeeDTO.builder()
                .id(employee.getId())
                .name(employee.getName())
                .employeeId(employee.getEmployeeId())
                .active(employee.isActive())
                .status(employee.getStatus())
                .gender(employee.getGender())
                .designation(employee.getDesignation())
                .phoneNumber(employee.getPhoneNumber())
                .address(convertToDto(employee.getAddress()))
                .department(convertToDto(employee.getDepartment()))
                .build();
    }

    private Address convertToEntity(AddressDTO addressDTO) {
        return Address.builder()
                .address1(addressDTO.getAddress1())
                .address2(addressDTO.getAddress2())
                .landMark(addressDTO.getLandMark())
                .city(addressDTO.getCity())
                .state(addressDTO.getState())
                .country(addressDTO.getCountry())
                .pin(addressDTO.getPin())
                .build();
    }

    private String generateEmployeeId() {
        Random random = new Random();
        int num = 10000 + random.nextInt(90000);
        return "EMP" + num;
    }

    @Override
    public void createEmployee(EmployeeDTO employeeDTO) {
        if (employeeDTO == null) {
            throw new RuntimeException("Employee is NUll");
        }else if (!this.employeeRepo.existsByEmployeeId(employeeDTO.getEmployeeId())) {
            Department department = this.departmentRepo.findById(employeeDTO.getDepartment().getId())
                    .orElseThrow(() -> new DepartmentNotFound("Department Not Found"));
            Employee saveEmployee = Employee.builder()
                    .name(employeeDTO.getName())
                    .designation(employeeDTO.getDesignation())
                    .employeeId(generateEmployeeId())
                    .status(employeeDTO.getStatus())
                    .active(true)
                    .gender(employeeDTO.getGender())
                    .phoneNumber(employeeDTO.getPhoneNumber())
                    .address(convertToEntity(employeeDTO.getAddress()))
                    .department(department)
                    .build();
            this.employeeRepo.save(saveEmployee);
        } else {
            throw new RuntimeException("Employee Already there");
        }
    }

   @Override
public void updateEmployee(EmployeeDTO employeeDTO) {
    if (employeeDTO == null) {
        throw new RuntimeException("Employee is Null");
    }else if (this.employeeRepo.existsByEmployeeId(employeeDTO.getEmployeeId())) {
        Employee updateEmployee = this.employeeRepo.findById(employeeDTO.getId())
                .orElseThrow(() -> new EmployeeNotFound("Employee Not Found"));

        updateEmployee.setStatus(employeeDTO.getStatus());
        updateEmployee.setAddress(convertToEntity(employeeDTO.getAddress()));
        updateEmployee.setName(employeeDTO.getName());
        updateEmployee.setGender(employeeDTO.getGender());
        updateEmployee.setPhoneNumber(employeeDTO.getPhoneNumber());

        this.employeeRepo.save(updateEmployee);
    }
}

    @Override
    public EmployeeDTO getEmpById(int id) {
        Employee employee = this.employeeRepo.findById(id)
                .orElseThrow(() -> new EmployeeNotFound("Employee Not Found"));
        return convertToDto(employee);
    }

    @Override
    public List<EmployeeDTO> getAllEmp() {
        List<Employee> employees = this.employeeRepo.findAll();
        return employees.stream().map(this::convertToDto).toList();
    }

    @Override
    public void deleteEmployee(int id) {
        Employee employee = this.employeeRepo.findById(id)
                .orElseThrow(() -> new EmployeeNotFound("Employee Not Found"));
        this.employeeRepo.delete(employee);
    }
}
