package com.employee.service;

import com.employee.dto.DepartmentDTO;
import com.employee.entity.Department;
import com.employee.exception.DepartmentNotFound;
import com.employee.repository.DepartmentRepo;
import com.employee.service.interfaces.IDepartment;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentService implements IDepartment {

    private final DepartmentRepo departmentRepo;

    public DepartmentService(DepartmentRepo departmentRepo) {
        this.departmentRepo = departmentRepo;
    }

    private DepartmentDTO converToDTO(Department department) {
        return DepartmentDTO.builder()
                .id(department.getId())
                .name(department.getName())
                .code(department.getCode())
                .description(department.getDescription())
                .build();
    }

    @Override
    public void createDepartment(DepartmentDTO departmentDTO) throws RuntimeException {
        if (departmentDTO == null) {
            throw new RuntimeException("Department Is NULL");
        }
        if (departmentRepo.existsByCode(departmentDTO.getCode())) {
            throw new RuntimeException("Department Code Already is there");
        }
        Department department = Department.builder()
                .name(departmentDTO.getName())
                .code(departmentDTO.getCode())
                .description(departmentDTO.getDescription())
                .build();
        this.departmentRepo.save(department);
    }

    @Override
    public void updateDepartment(DepartmentDTO departmentDTO) {
        Department department = this.departmentRepo.findById(departmentDTO.getId())
                .orElseThrow(() -> new DepartmentNotFound("department Not Found exception"));
        if(department != null) {
            department.setCode(departmentDTO.getCode());
            department.setDescription(departmentDTO.getDescription());
            department.setName(departmentDTO.getName());
            this.departmentRepo.save(department);
        }
    }

    @Override
    public void deleteDepartment(int id) {
        Department department = this.departmentRepo.findById(id)
                .orElseThrow(() -> new DepartmentNotFound("department Not Found exception"));
        this.departmentRepo.delete(department);
    }

    @Override
    public DepartmentDTO getById(int id) {
        Department department = this.departmentRepo.findById(id)
                .orElseThrow(() -> new DepartmentNotFound("department Not Found exception"));
        return converToDTO(department);
    }

    @Override
    public List<DepartmentDTO> getAll() {
        List<Department> departments = this.departmentRepo.findAll();
        return departments.stream().map(this::converToDTO).toList();
    }
}
