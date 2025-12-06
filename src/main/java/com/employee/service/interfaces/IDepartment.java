package com.employee.service.interfaces;

import com.employee.dto.DepartmentDTO;

import java.util.List;

public interface IDepartment {

    void createDepartment(DepartmentDTO departmentDTO) throws RuntimeException;
    void updateDepartment(DepartmentDTO departmentDTO);
    void deleteDepartment(int id);
    DepartmentDTO getById(int id);
    List<DepartmentDTO> getAll();
}
