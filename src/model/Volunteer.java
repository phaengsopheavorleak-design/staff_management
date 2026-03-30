//package model;
//
//public class Volunteer extends StaffMember {
//    private double salary;
//
//    public Volunteer(int id, String name, String address, double salary) {
//        super(id, name, address);
//        this.salary = 0.0;
//    }
//
//    public double getSalary() { return salary; }
//    public void setSalary(double salary) { this.salary = salary; }
//
//    @Override
//    public double pay() { return salary; } // Pay = Salary for Volunteer
//
//    @Override
//    public String toString() {
//        return String.format("Volunteer | ID: %d | Name: %s | Address: %s | Salary: %.1f | Pay: %.1f",
//                id, name, address, salary, pay());
//    }
//}



package model;

public class Volunteer extends StaffMember {
    private double salary;

    public Volunteer(int id, String name, String address, double salary) {
        super(id, name, address);
        this.salary = salary;
    }

    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }

    @Override
    public double pay() { return salary; }

    @Override
    public String toString() {
        return "";
    }
}