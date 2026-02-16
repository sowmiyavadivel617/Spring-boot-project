package com.example.Employee.management.project;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;


@Controller
public class MainController {
    @Autowired
    EmployeeRepository employeeRepository;

    @Autowired
    DepartmentRepository departmentRepository;

    @GetMapping("/")
    public String index() {
        return "index";
    }

    //    add_employee
    @GetMapping("/add_employee")
    public String add_employee(Model model) {
        model.addAttribute("employee", new Employee());
        model.addAttribute("departments", departmentRepository.findAll());
        return "add_employee";
    }

    @PostMapping("/add_employee")
    public String add_employee(@ModelAttribute Employee employee) {
        employeeRepository.save(employee);
        return "redirect:/view_employee";
    }

    @GetMapping("/add_department")
    public String add_department(Model model){
        model.addAttribute("department", new Department());
        model.addAttribute("departments", departmentRepository.findAll());
        return"add_department";
    }

    @PostMapping("/add_department")
    public String add_department (@ModelAttribute Department department){
        departmentRepository.save(department);
        return"redirect:/add_department";
    }
    @GetMapping("/view_employee")
    public String viewEmployee(Model model) {
        model.addAttribute("employees", employeeRepository.findAll());
        model.addAttribute("department", departmentRepository.findAll());
        return "view_employee";
    }
    //    delete_employee
    @GetMapping("/delete_employee/{id}")
    public String delete_employee(@PathVariable long id){
        employeeRepository.deleteById(id);
        departmentRepository.deleteById(id);
        return "redirect:/view_employee";
    }

    //    edit_employee
    @GetMapping("/edit_employee/{id}")
    public String edit_employee(@PathVariable long id, Model model){
        Employee employee=employeeRepository.findById(id).orElse(null);
        model.addAttribute("employee", employee);
        model.addAttribute("departments", departmentRepository.findAll());
        return "edit_employee";
    }

    @PostMapping("/edit_employee")
    public String edit_employee(@ModelAttribute Employee employee){
        employeeRepository.save(employee);
        return "redirect:/view_employee";
    }
    //    delete_department
    @GetMapping("/delete_department/{id}")
    public String delete_department(@PathVariable long id){
        departmentRepository.deleteById(id);
        return "redirect:/add_department";
    }

    //    edit_department
    @GetMapping("/edit_department/{id}")
    public String edit_department(@PathVariable long id, Model model){
        Department department = departmentRepository.findById(id).orElse(null);
        model.addAttribute("department", department);
        return"edit_department";
    }
    @PostMapping("/edit_department")
    public String edit_department(@ModelAttribute Department department){
        departmentRepository.save(department);
        return "redirect:/add_department";
    }

}
//