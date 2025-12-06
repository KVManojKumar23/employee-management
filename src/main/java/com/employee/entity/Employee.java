package com.employee.entity;

import com.employee.entity.enums.Gender;
import com.employee.entity.enums.Status;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "EMPLOYEE_INFO")
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    private String designation;
    @Column(name = "employee_Id", unique = true, nullable = false)
    private String employeeId;
    private boolean active;
    private Status status;
    private Gender gender;
    @Column(name = "Phone_Num")
    private String phoneNumber;
    @ManyToOne(targetEntity = Department.class)
    @JoinColumn(name = "Department_Id", nullable = false)
    private Department department;
    @ManyToOne(targetEntity = Address.class, cascade = CascadeType.ALL)
    @JoinColumn(name = "Address_Id", nullable = false)
    private Address address;
}
