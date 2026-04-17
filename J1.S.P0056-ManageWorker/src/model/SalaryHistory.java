package model;

import java.text.SimpleDateFormat;
import java.util.Date;

public class SalaryHistory extends Worker {

    private String status;
    private String date;

    public SalaryHistory() {
    }

    public SalaryHistory(Worker worker, String status) {
        this.id = worker.getId();
        this.name = worker.getName();
        this.age = worker.getAge();
        this.salary = worker.getSalary();
        this.status = status.toUpperCase();
        this.date = new SimpleDateFormat("dd/MM/yyyy")
                .format(new Date());
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public double getSalary() {
        return salary;
    }

    public String getStatus() {
        return status;
    }

    public String getDate() {
        return date;
    }

    @Override
    public String toString() {
        return String.format("%-10s%-20s%-10d%-15.0f%-10s%-15s",
                id, name, age, salary, status, date);
    }
}
