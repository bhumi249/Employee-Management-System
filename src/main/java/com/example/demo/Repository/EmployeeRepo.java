package com.example.demo.Repository;

import java.util.List;
import java.util.Optional;

import com.example.demo.Entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepo extends JpaRepository<Employee, Long> {
    Optional<Employee> findByEmail(String email);

    List<Employee> findByName(String name);

    List<Employee> findByDepartment(String department);
}