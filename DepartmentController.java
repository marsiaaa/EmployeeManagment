package com.sda.employee_management.cotroller;

import com.sda.employee_management.model.Department;
import com.sda.employee_management.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/department")
public class DepartmentController {
    @Autowired
    private DepartmentService departmentService;
    @PostMapping
    public void save(@RequestBody Department department){
        departmentService.save(department);
    }
    @GetMapping("{name}")
    public Department findByName(@PathVariable("name") String name){
        return departmentService.findByName(name);
    }


}
