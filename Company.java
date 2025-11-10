package com.sda.employee_management.model;

import java.util.List;

public class Company {
    private List<Employee> employees;
    private List<Department> departments;

    public Company(List<Employee> employees, List<Department> departments) {
        this.employees = employees;
        this.departments = departments;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
    }

    public List<Department> getDepartments() {
        return departments;
    }

    public void setDepartments(List<Department> departments) {
        this.departments = departments;
    }
}
