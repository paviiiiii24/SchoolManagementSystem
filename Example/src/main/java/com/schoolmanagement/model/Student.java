package com.schoolmanagement.model;

public class Student {
    private int id;
    private String name;
    private int age;
    private Integer departmentId;

    public Student() {}
    public Student(String name, int age, Integer departmentId) { this.name = name; this.age = age; this.departmentId = departmentId; }
    public Student(int id, String name, int age, Integer departmentId) { this.id = id; this.name = name; this.age = age; this.departmentId = departmentId; }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
    public Integer getDepartmentId() { return departmentId; }
    public void setDepartmentId(Integer departmentId) { this.departmentId = departmentId; }

    @Override public String toString() { return id + " | " + name + " | age=" + age + " | dept=" + departmentId; }
}
