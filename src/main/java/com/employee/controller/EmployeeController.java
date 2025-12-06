package com.employee.controller;

import com.employee.dto.EmployeeDTO;
import com.employee.service.interfaces.IEmployee;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

    private final IEmployee employeeService;

    public EmployeeController(IEmployee employeeService) {
        this.employeeService = employeeService;
    }

    @PostMapping("/create")
    public ResponseEntity<Void> create(@RequestBody EmployeeDTO employeeDTO) {
        this.employeeService.createEmployee(employeeDTO);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PutMapping("/update")
    public ResponseEntity<Void> update(@RequestBody EmployeeDTO employeeDTO) {
        this.employeeService.updateEmployee(employeeDTO);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable(name = "id") int empId){
        this.employeeService.deleteEmployee(empId);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmployeeDTO> getById(@PathVariable(name = "id") int empId) {
        EmployeeDTO employeeDTO = this.employeeService.getEmpById(empId);
        return ResponseEntity.status(HttpStatus.OK).body(employeeDTO);
    }

    @GetMapping("/all")
    public ResponseEntity<List<EmployeeDTO>> getAll() {
        List<EmployeeDTO> employeeList = this.employeeService.getAllEmp();
        return ResponseEntity.status(HttpStatus.OK).body(employeeList);
    }

}
