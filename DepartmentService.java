package com.sda.employee_management.service;

import com.sda.employee_management.model.Department;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class DepartmentService {
private static List<Department> departments = new ArrayList<>();
    public  void save(Department department){
        departments.add(department);

    }
    public  void update(Department department){
        Department departmentToDelete = null;
    for (Department d : departments){
        if (department.getName().equals(d.getName())){
            departmentToDelete = d;
        }
    }
    departments.remove(departmentToDelete);
    }
    public Department findByName(String name){
    for (Department d: departments){
    if (d.getName().equals(name)){
        return d;
    }
}
    return null;
    }
    public  void delete(String name){
    Department department = null;
    for (Department d: departments){
    if (d.equals(name)){
        department = d;
    }
}
    departments.remove(department);
    }
    public List<Department> findAll(){
    return departments;
    }


}
