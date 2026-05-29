package com.crud.ShanuCrud.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.crud.ShanuCrud.entity.Employee;
@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}