package com.factor.campusbite;

/** Balance is private and only changes through validated methods. */
public class StudentWallet {
    private final String studentId;
    private double balance;

    public StudentWallet(String studentId, double balance) {
        this.studentId = studentId; this.balance = balance;
    }
    public String getStudentId() { return studentId; }
    public double getBalance() { return balance; }

    public boolean addFunds(double amount) {
        if (Double.isNaN(amount) || Double.isInfinite(amount) || amount <= 0) return false;
        balance += amount;
        return true;
    }
    public boolean deductFunds(double amount) {
        if (amount <= 0 || amount > balance) return false;
        balance -= amount;
        return true;
    }
}
