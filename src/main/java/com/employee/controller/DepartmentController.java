package com.employee.controller;

import com.employee.dto.DepartmentDTO;
import com.employee.service.interfaces.IDepartment;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/department")
public class DepartmentController {

    private final IDepartment departmentService;

    public DepartmentController(IDepartment departmentService) {
        this.departmentService = departmentService;
    }

    @PostMapping("/create")
    public ResponseEntity<Void> create(@RequestBody DepartmentDTO departmentDTO) {
        this.departmentService.createDepartment(departmentDTO);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PutMapping("/update")
    public ResponseEntity<Void> update(@RequestBody DepartmentDTO departmentDTO) {
        this.departmentService.updateDepartment(departmentDTO);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable(name = "id") int deptId) {
        this.departmentService.deleteDepartment(deptId);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<DepartmentDTO> getById(@PathVariable(name = "id") int deptId) {
        DepartmentDTO departmentDTO = this.departmentService.getById(deptId);
        return ResponseEntity.status(HttpStatus.OK).body(departmentDTO);
    }

    @GetMapping("/all")
    public ResponseEntity<List<DepartmentDTO>> getAll() {
        List<DepartmentDTO> departmentDTOS = this.departmentService.getAll();
        return ResponseEntity.status(HttpStatus.OK).body(departmentDTOS);
    }
}
