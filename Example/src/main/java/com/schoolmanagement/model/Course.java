package com.schoolmanagement.model;

public class Course {
    public int id;
    public String name;
    public int credits;
    public Integer departmentId;

    public Course() {}
    public Course(String name, int credits, Integer departmentId) { this.name = name; this.credits = credits; this.departmentId = departmentId; }
    public Course(int id, String name, int credits, Integer departmentId) { this.id = id; this.name = name; this.credits = credits; this.departmentId = departmentId; }

    @Override public String toString() { return id + " | " + name + " | credits=" + credits + " | dept=" + departmentId; }
}
