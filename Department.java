package com.sda.employee_management.model;

import java.time.LocalDate;
import java.util.List;

public class Department {
    private String name;
    private Employee departmentHead;
    private String description;
    private String dateOfCreation;

    public Department(String name, Employee departmentHead, String description, String dateOfCreation) {
        this.name = name;
        this.departmentHead = departmentHead;
        this.description = description;
        this.dateOfCreation = dateOfCreation;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Employee getDepartmentHead() {
        return departmentHead;
    }

    public void setDepartmentHead(Employee departmentHead) {
        this.departmentHead = departmentHead;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDateOfCreation() {
        return dateOfCreation;
    }

    public void setDateOfCreation(String dateOfCreation) {
        this.dateOfCreation = dateOfCreation;
    }
}
