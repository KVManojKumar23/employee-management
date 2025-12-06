package com.employee.repository;

import com.employee.entity.Department;
import com.employee.entity.enums.Code;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DepartmentRepo extends JpaRepository<Department, Integer> {
    boolean existsByName(String name);
    boolean existsByCode(Code code);
}
