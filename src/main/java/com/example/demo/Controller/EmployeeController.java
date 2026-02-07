package com.example.demo.Controller;

import java.util.List;

import com.example.demo.DTO.EmployeeRequestDTO;
import com.example.demo.DTO.EmployeeResponseDTO;
import com.example.demo.Service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping({"/employees"})
public class EmployeeController {
    @Autowired
    public EmployeeService employeeService;

    @PostMapping
    public EmployeeResponseDTO addEmployee(@RequestBody EmployeeRequestDTO e) {
        return this.employeeService.addEmp(e);
    }

    @PutMapping({"/{id}"})
    public EmployeeResponseDTO updateEmployee(@RequestBody EmployeeRequestDTO e, @PathVariable Long id) {
        return this.employeeService.update(e, id);
    }

    @DeleteMapping({"/{id}"})
    public void deleteByID(@PathVariable Long id) {
        this.employeeService.delete(id);
    }

    @GetMapping
    public List<EmployeeResponseDTO> getAll() {
        return this.employeeService.getAll();
    }

    @GetMapping({"/name/{name}"})
    public List<EmployeeResponseDTO> getByName(@PathVariable String name) {
        return this.employeeService.searchByName(name);
    }

    @GetMapping({"/department/{dep}"})
    public List<EmployeeResponseDTO> getByDep(@PathVariable String dep) {
        return this.employeeService.searchByDep(dep);
    }

    @GetMapping({"/email/{email}"})
    public EmployeeResponseDTO getByEmail(@PathVariable String email) {
        return this.employeeService.searchByEmail(email);
    }
}

