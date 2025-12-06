package com.employee.service.interfaces;

import com.employee.dto.EmployeeDTO;

import java.util.List;

public interface IEmployee {
    void createEmployee(EmployeeDTO employeeDTO);
    void updateEmployee(EmployeeDTO employeeDTO);
    EmployeeDTO getEmpById(int id);
    List<EmployeeDTO> getAllEmp();
    void deleteEmployee(int id);
}
