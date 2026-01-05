package model;

import java.time.LocalDate;

public class Expense {
    private int id;
    private String desc;
    private double amount;
    private String date;

    public Expense() {}

    public Expense(int id, String desc, double amount) {
        this.id = id;
        this.desc = desc;
        this.amount = amount;
        this.date = LocalDate.now().toString();
    }

    public int getId() {
        return this.id;
    }

    public String getDesc() {
        return this.desc;
    }

    public double getAmount() {
        return this.amount;
    }

    public String getDate() {
        return this.date;
    }

    public void getId(int id) {
        this.id = id;
    }

    public void getDesc(String desc) {
        this.desc = desc;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public void getDate(String date) {
        this.date = date;
    }
}
