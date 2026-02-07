package com.example.demo.Service;
//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

import java.util.List;
import java.util.stream.Collectors;

import com.example.demo.DTO.EmployeeRequestDTO;
import com.example.demo.DTO.EmployeeResponseDTO;
import com.example.demo.Entity.Employee;
import com.example.demo.Repository.EmployeeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {
    @Autowired
    private EmailService emailService;
    @Autowired
    public EmployeeRepo employeeRepo;

    public EmployeeResponseDTO addEmp(EmployeeRequestDTO dto) {
        if (this.employeeRepo.findByEmail(dto.getEmail()).isPresent()) {
            throw new RuntimeException("Email already exist");
        } else {
            Employee e = new Employee();
            e.setName(dto.getName());
            e.setEmail(dto.getEmail());
            e.setDepartment(dto.getDepartment());
            e.setSalary(dto.getSalary());
            Employee saved = (Employee)this.employeeRepo.save(e);
            this.emailService.sendEmail(saved.getEmail(), "Employee Created", "Hello " + saved.getName() + ", your employee profile is created successfully. Your Salary is:"+ saved.getSalary()  );
            return this.mapToResponse(saved);
        }
    }

    public List<EmployeeResponseDTO> getAll() {
        return (List)this.employeeRepo.findAll().stream().map(this::mapToResponse).collect(Collectors.toList());
    }

    public List<EmployeeResponseDTO> searchByName(String name) {
        return (List)this.employeeRepo.findByName(name).stream().map(this::mapToResponse).collect(Collectors.toList());
    }

    public List<EmployeeResponseDTO> searchByDep(String dep) {
        return (List)this.employeeRepo.findByDepartment(dep).stream().map(this::mapToResponse).collect(Collectors.toList());
    }

    public EmployeeResponseDTO searchByEmail(String email) {
        Employee e = (Employee)this.employeeRepo.findByEmail(email).orElseThrow(() -> new RuntimeException("Employee not found"));
        return this.mapToResponse(e);
    }

    public EmployeeResponseDTO update(EmployeeRequestDTO dto, long Id) {
        Employee existing = (Employee)this.employeeRepo.findById(Id).orElseThrow(() -> new RuntimeException("Employee not found with id: " + Id));
        existing.setName(dto.getName());
        existing.setEmail(dto.getEmail());
        existing.setDepartment(dto.getDepartment());
        existing.setSalary(dto.getSalary());
        Employee updated = (Employee)this.employeeRepo.save(existing);
        return this.mapToResponse(updated);
    }

    public void delete(long id) {
        this.employeeRepo.deleteById(id);
    }

    private EmployeeResponseDTO mapToResponse(Employee e) {
        EmployeeResponseDTO dto = new EmployeeResponseDTO();
        dto.setId(e.getId());
        dto.setName(e.getName());
        dto.setEmail(e.getEmail());
        dto.setDepartment(e.getDepartment());
        dto.setSalary(e.getSalary());
        return dto;
    }
}

