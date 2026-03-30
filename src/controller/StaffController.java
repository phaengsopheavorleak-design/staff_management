//package controller;
//
//import model.HourlySalaryEmployee;
//import model.SalariedEmployee;
//import model.Volunteer;
//import model.StaffMember;
//import view.StaffView;
//
//import java.util.ArrayList;
//import java.util.List;
//import java.util.Scanner;
//
//public class StaffController {
//
//
//    private final List<StaffMember> staffList = new ArrayList<>();
//    private int nextId = 1;
//
//
//    private final StaffView view;
//    private final Scanner scanner;
//
//    public StaffController(StaffView view, Scanner scanner) {
//        this.view = view;
//        this.scanner = scanner;
//    }
//    public boolean insert(StaffMember staff) {
//        staffList.add(staff);
//        nextId++;
//        return true;
//    }
//    public int getNextId() {
//        return nextId;
//    }
//
//    public List<StaffMember> getAll() {
//        return staffList;
//    }
//
//    public StaffMember findById(int id) {
//        for (StaffMember s : staffList) {
//            if (s.getId() == id) return s;
//        }
//        return null;
//    }
//
//    public boolean update(int id, String newName, String newAddress) {
//        StaffMember s = findById(id);
//        if (s == null) return false;
//        s.setName(newName);
//        s.setAddress(newAddress);
//        return true;
//    }
//
//    public boolean remove(int id) {
//        return staffList.removeIf(s -> s.getId() == id);
//    }
//    public void run() {
//        int choice;
//        do {
//            view.showMainMenu();
//            System.out.print("==> Enter option: ");
//            choice = readInt();
//
//            switch (choice) {
//                case 1 -> insertEmployee();
//                case 2 -> displayAll();
//                case 3 -> updateEmployee();
//                case 4 -> removeEmployee();
//                case 5 -> System.out.println("Goodbye!");
//                default -> view.showError("Invalid option. Please choose 1-5.");
//            }
//        } while (choice != 5);
//    }
//
//    private void insertEmployee() {
//        System.out.println("=========* Insert Employee *=========");
//        System.out.println("Choose Type:");
//        view.showInsertMenu();
//        System.out.print("Enter Type Number : ");
//        int type = readInt();
//        scanner.nextLine();   // consume newline
//
//        if (type == 0) return;
//
//        int id = getNextId();
//
//        switch (type) {
//            case 1 -> {  // Volunteer
//                System.out.println("Volunteer");
//                System.out.println("ID : " + id);
//                System.out.print("Name : ");
//                String name = scanner.nextLine().trim();
//                System.out.print("Address : ");
//                String address = scanner.nextLine().trim();
//                System.out.print("Salary : ");
//                double salary = readDouble();
//                scanner.nextLine();
//
//                Volunteer v = new Volunteer(id, name, address,salary);
//                v.setSalary(salary);
//
//                System.out.println("Payment: " + String.format("%.1f", v.pay()));
//                insert(v);
//                view.showMessage("Insert Volunteer Employee is successfully.");
//            }
//            case 2 -> {  // Salaried Employee
//                System.out.println("SalariedEmployees");
//                System.out.println("ID: " + id);
//                System.out.print("Name : ");
//                String name = scanner.nextLine().trim();
//                System.out.print("Address : ");
//                String address = scanner.nextLine().trim();
//                System.out.print("Salary : ");
//                double salary = readDouble();
//                System.out.print("Bonus : ");
//                double bonus = readDouble();
//                scanner.nextLine();
//
//                SalariedEmployee se = new SalariedEmployee(id, name, address, salary, bonus);
//                System.out.println("Payment: " + String.format("%.1f", se.pay()));
//                insert(se);
//                view.showMessage("Insert Salaried Employee Successfully");
//            }
//            case 3 -> {  // Hourly Employee
//                System.out.println("HourlySalaryEmployee");
//                System.out.println("ID: " + id);
//                System.out.print("Name : ");
//                String name = scanner.nextLine().trim();
//                System.out.print("Address : ");
//                String address = scanner.nextLine().trim();
//                System.out.print("Hour : ");
//                int hours = readInt();
//                System.out.print("Rate : ");
//                double rate = readDouble();
//                scanner.nextLine();
//
//                HourlySalaryEmployee he = new HourlySalaryEmployee(id, name, address, hours, rate);
//                System.out.println("Payment: " + String.format("%.1f", he.pay()));
//                insert(he);
//                view.showMessage("Insert Hourly Employee is successfully.");
//            }
//            default -> view.showError("Invalid type!");
//        }
//    }
//
//    private void displayAll() {
//        view.showStaffTable(getAll());
//    }
//
//    private void updateEmployee() {
//        System.out.print("Enter ID to update : ");
//        int id = readInt();
//        scanner.nextLine();
//
//        if (findById(id) == null) {
//            view.showError("No employee found with ID " + id);
//            return;
//        }
//
//        System.out.print("Enter new Name    : ");
//        String name = scanner.nextLine().trim();
//        System.out.print("Enter new Address : ");
//        String address = scanner.nextLine().trim();
//
//        if (update(id, name, address)) {
//            view.showMessage("Update Successfully!");
//        } else {
//            view.showError("Update failed.");
//        }
//    }
//    private void removeEmployee() {
//        System.out.print("Enter ID to remove : ");
//        int id = readInt();
//
//        if (remove(id)) {
//            view.showMessage("Remove Successfully!");
//        } else {
//            view.showError("No employee found with ID " + id);
//        }
//    }
//
//    private int readInt() {
//        while (!scanner.hasNextInt()) {
//            view.showError("Please enter a valid integer.");
//            scanner.next();
//        }
//        return scanner.nextInt();
//    }
//    private double readDouble() {
//        while (!scanner.hasNextDouble()) {
//            view.showError("Please enter a valid number.");
//            scanner.next();
//        }
//        return scanner.nextDouble();
//    }
//}


package controller;

import model.*;
import view.StaffView;
import java.util.List;
import java.util.Scanner;

public class StaffController {

    private final StaffDAO dao = new StaffDAOImp(); // ← pulls from DB every time
    private final StaffView view;
    private final Scanner scanner;

    public StaffController(StaffView view, Scanner scanner) {
        this.view = view;
        this.scanner = scanner;
    }

    public void run() {
        int choice;
        do {
            view.showMainMenu();
            System.out.print("==> Enter option: ");
            choice = readInt();
            switch (choice) {
                case 1 -> insertEmployee();
                case 2 -> displayAll();
                case 3 -> updateEmployee();
                case 4 -> removeEmployee();
                case 5 -> System.out.println("Goodbye!");
                default -> view.showError("Invalid option. Please choose 1-5.");
            }
        } while (choice != 5);
    }

    private void insertEmployee() {
        System.out.println("=========* Insert Employee *=========");
        view.showInsertMenu();
        System.out.print("Enter Type Number: ");
        int type = readInt();
        scanner.nextLine();

        if (type == 0) return;

        int id = dao.nextId();

        switch (type) {
            case 1 -> {
                System.out.println("ID: " + id);
                System.out.print("Name: ");    String name = scanner.nextLine().trim();
                System.out.print("Address: "); String address = scanner.nextLine().trim();
                System.out.print("Salary: ");  double salary = readDouble(); scanner.nextLine();

                Volunteer v = new Volunteer(id, name, address, salary);
                dao.insert(v);
                view.showMessage("Volunteer inserted successfully.");
            }
            case 2 -> {
                System.out.println("ID: " + id);
                System.out.print("Name: ");    String name = scanner.nextLine().trim();
                System.out.print("Address: "); String address = scanner.nextLine().trim();
                System.out.print("Salary: ");  double salary = readDouble();
                System.out.print("Bonus: ");   double bonus = readDouble(); scanner.nextLine();

                SalariedEmployee se = new SalariedEmployee(id, name, address, salary, bonus);
                dao.insert(se);
                view.showMessage("Salaried Employee inserted successfully.");
            }
            case 3 -> {
                System.out.println("ID: " + id);
                System.out.print("Name: ");    String name = scanner.nextLine().trim();
                System.out.print("Address: "); String address = scanner.nextLine().trim();
                System.out.print("Hours: ");   int hours = readInt();
                System.out.print("Rate: ");    double rate = readDouble(); scanner.nextLine();

                HourlySalaryEmployee he = new HourlySalaryEmployee(id, name, address, hours, rate);
                dao.insert(he);
                view.showMessage("Hourly Employee inserted successfully.");
            }
            default -> view.showError("Invalid type!");
        }
    }

    private void displayAll() {
        view.showStaffTable(dao.getAll()); // ← loads directly from DB
    }

    private void updateEmployee() {
        System.out.print("Enter ID to update: ");
        int id = readInt(); scanner.nextLine();

        StaffMember existing = dao.getById(id);
        if (existing == null) {
            view.showError("No employee found with ID " + id);
            return;
        }

        System.out.print("New Name: ");    String name = scanner.nextLine().trim();
        System.out.print("New Address: "); String address = scanner.nextLine().trim();

        existing.setName(name);
        existing.setAddress(address);
        dao.update(existing);
        view.showMessage("Updated successfully!");
    }

    private void removeEmployee() {
        System.out.print("Enter ID to remove: ");
        int id = readInt();
        dao.delete(id);
    }

    private int readInt() {
        while (!scanner.hasNextInt()) {
            view.showError("Please enter a valid integer.");
            scanner.next();
        }
        return scanner.nextInt();
    }

    private double readDouble() {
        while (!scanner.hasNextDouble()) {
            view.showError("Please enter a valid number.");
            scanner.next();
        }
        return scanner.nextDouble();
    }
}