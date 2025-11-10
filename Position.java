package com.sda.employee_management.model;

public class Position {
    private String description;
    private Department department;
    private String positionName;

    public Position(String description, Department department, String positionName) {
        this.description = description;
        this.department = department;
        this.positionName = positionName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    public String getPositionName() {
        return positionName;
    }

    public void setPositionName(String positionName) {
        this.positionName = positionName;
    }
}
