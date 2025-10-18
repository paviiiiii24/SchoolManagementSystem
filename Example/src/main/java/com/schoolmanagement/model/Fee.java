package com.schoolmanagement.model;

import java.sql.Date;

public class Fee {
    public int id;
    public int studentId;
    private double amount;
    private String status;
    private Date dueDate;

    public Fee() {}
    public Fee(int studentId, double amount, String status, Date dueDate) { this.studentId = studentId; this.amount = amount; this.status = status; this.dueDate = dueDate; }

    public int getId() { return id; }
    public int getStudentId() { return studentId; }
    public double getAmount() { return amount; }
    public String getStatus() { return status; }
    public Date getDueDate() { return dueDate; }

    @Override public String toString() { return id + " | studentId=" + studentId + " | amount=" + amount + " | " + status + " | due=" + dueDate; }
}
