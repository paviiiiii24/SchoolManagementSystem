package com.schoolmanagement.model;

public class Staff {
    private int id;
    private String name;
    private Integer departmentId;
    private Integer courseId;
    private String role;

    public Staff() {}
    public Staff(String name, Integer departmentId, Integer courseId, String role) {
        this.name = name; this.departmentId = departmentId; this.courseId = courseId; this.role = role;
    }
    public Staff(int id, String name, Integer departmentId, Integer courseId, String role) {
        this.id = id; this.name = name; this.departmentId = departmentId; this.courseId = courseId; this.role = role;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Integer getDepartmentId() { return departmentId; }
    public void setDepartmentId(Integer departmentId) { this.departmentId = departmentId; }
    public Integer getCourseId() { return courseId; }
    public void setCourseId(Integer courseId) { this.courseId = courseId; }
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    @Override public String toString() { return id + " | " + name + " | dept=" + departmentId + " | course=" + courseId + " | role=" + role; }
}
