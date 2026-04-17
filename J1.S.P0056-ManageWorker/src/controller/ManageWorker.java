package controller;

import model.Worker;
import model.SalaryHistory;
import utils.ValidateWorker;
import java.util.ArrayList;

public class ManageWorker {

    private final ValidateWorker check = new ValidateWorker();
    private final ArrayList<Worker> workers = new ArrayList<>();
    private final ArrayList<SalaryHistory> histories = new ArrayList<>();

    // ================= ADD WORKER =================
    public boolean addWorker(Worker worker) throws Exception {
        if (worker == null) {
            throw new Exception("Data does not exist");
        }

        if (check.checkDuplicateId(workers, worker.getId())) {
            throw new Exception("Worker code [" + worker.getId() + "] is duplicate");
        }

        workers.add(worker);
        System.out.println("Add worker successful!");
        return true;
    }

    // ================= INCREASE / DECREASE SALARY =================
    public boolean updateSalary(String status, double amount, String id) throws Exception {
        if (workers.isEmpty()) {
            throw new Exception("Worker list is empty");
        }
        Worker w = getWorkerById(id);
        if (w == null) {
            throw new Exception("Worker code does not exist");
        }
        if (status.equalsIgnoreCase("UP")) {
            w.setSalary(w.getSalary() + amount);
        } else if (status.equalsIgnoreCase("DOWN")) {
            if (w.getSalary() - amount < 0) {
                throw new Exception("Salary cannot be negative");
            }
            w.setSalary(w.getSalary() - amount);
        }

        histories.add(new SalaryHistory(w, status));

        System.out.println("Salary updated successfully!");
        return true;
    }

    // ================= DISPLAY SALARY HISTORY =================
    public void displaySalaryHistory() {
        if (histories.isEmpty()) {
            System.out.println("No history found.");
            return;
        }

        System.out.printf("%-10s%-20s%-10s%-15s%-10s%-15s\n",
                "Code", "Name", "Age", "Salary", "Status", "Date");

        for (SalaryHistory h : histories) {
            System.out.println(h);
        }
    }

    public void displayWorkers(ArrayList<Worker> list) {
        if (list.isEmpty()) {
            System.out.println("Worker list is empty.");
            return;
        }

        System.out.printf("%-10s%-20s%-10s%-15s%-20s\n",
                "Code", "Name", "Age", "Salary", "Location");

        for (Worker w : list) {
            System.out.printf("%-10s%-20s%-10d%-15.2f%-20s\n",
                    w.getId(),
                    w.getName(),
                    w.getAge(),
                    w.getSalary(),
                    w.getLocation());
        }
    }

    // ================= GET WORKER =================
    public Worker getWorkerById(String id) {
        for (Worker w : workers) {
            if (w.getId().equalsIgnoreCase(id)) {
                return w;
            }
        }
        return null;
    }

    public ArrayList<Worker> getAll() {
        return workers;
    }

    public boolean isWorkerExist(String id) {
        return getWorkerById(id) != null;
    }
}