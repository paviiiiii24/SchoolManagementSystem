package com.schoolmanagement.model;

public class Department {
    public int id;
    public String name;
    public String head;

    public Department() {}
    public Department(String name, String head) { this.name = name; this.head = head; }
    public Department(int id, String name, String head) { this.id = id; this.name = name; this.head = head; }

    @Override public String toString() { return id + " | " + name + " | head=" + head; }
}
