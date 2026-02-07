package com.example.demo.Controller;

import java.util.List;

import com.example.demo.DTO.EmployeeRequestDTO;
import com.example.demo.DTO.EmployeeResponseDTO;
import com.example.demo.Service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class EmployeeViewController {
    @Autowired
    private EmployeeService employeeService;

    @GetMapping({"/employees/view"})
    public String showEmployees(Model model) {
        List<EmployeeResponseDTO> employees = this.employeeService.getAll();
        model.addAttribute("employees", employees);
        return "employees";
    }

    @GetMapping({"/employees/add"})
    public String addForm() {
        return "add-employee";
    }

    @PostMapping({"/employees/save"})
    public String saveEmployee(@RequestParam String name, @RequestParam String email, @RequestParam String department, @RequestParam Double salary) {
        EmployeeRequestDTO dto = new EmployeeRequestDTO();
        dto.setName(name);
        dto.setEmail(email);
        dto.setDepartment(department);
        dto.setSalary(salary);
        this.employeeService.addEmp(dto);
        return "redirect:/employees/view";
    }

    @GetMapping({"/employees/edit/{id}"})
    public String editForm(@PathVariable Long id, Model model) {
        EmployeeResponseDTO emp = (EmployeeResponseDTO)this.employeeService.getAll().stream().filter((e) -> e.getId().equals(id)).findFirst().orElseThrow(() -> new RuntimeException("Employee not found"));
        model.addAttribute("emp", emp);
        return "edit-employee";
    }

    @PostMapping({"/employees/update"})
    public String updateEmployee(@RequestParam Long id, @RequestParam String name, @RequestParam String email, @RequestParam String department, @RequestParam Double salary) {
        EmployeeRequestDTO dto = new EmployeeRequestDTO();
        dto.setName(name);
        dto.setEmail(email);
        dto.setDepartment(department);
        dto.setSalary(salary);
        this.employeeService.update(dto, id);
        return "redirect:/employees/view";
    }

    @GetMapping({"/employees/delete/{id}"})
    public String deleteEmployee(@PathVariable Long id) {
        this.employeeService.delete(id);
        return "redirect:/employees/view";
    }

    @GetMapping({"/employees/search"})
    public String searchEmployee(@RequestParam String keyword, @RequestParam String type, Model model) {
        List<EmployeeResponseDTO> employees;
        if (type.equals("name")) {
            employees = this.employeeService.searchByName(keyword);
        } else if (type.equals("email")) {
            employees = List.of(this.employeeService.searchByEmail(keyword));
        } else {
            employees = this.employeeService.searchByDep(keyword);
        }

        model.addAttribute("employees", employees);
        return "employees";
    }
}
