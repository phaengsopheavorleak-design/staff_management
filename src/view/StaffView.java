package view;

import model.HourlySalaryEmployee;
import model.SalariedEmployee;
import model.StaffMember;
import model.Volunteer;
import org.nocrala.tools.texttablefmt.BorderStyle;
import org.nocrala.tools.texttablefmt.CellStyle;
import org.nocrala.tools.texttablefmt.CellStyle.HorizontalAlign;
import org.nocrala.tools.texttablefmt.ShownBorders;
import org.nocrala.tools.texttablefmt.Table;

import java.util.List;

public class StaffView {

    private static final CellStyle CENTER = new CellStyle(HorizontalAlign.center);
    private static final CellStyle LEFT   = new CellStyle(HorizontalAlign.left);


    public void showMainMenu() {
        Table t = new Table(1, BorderStyle.UNICODE_BOX, ShownBorders.SURROUND_HEADER_AND_COLUMNS);
        t.setColumnWidth(0, 35, 45);
        t.addCell(" Welcome to Staff Management System", LEFT);
        t.addCell("   1.Insert Employee",               LEFT);
        t.addCell("   2.Display Employee",              LEFT);
        t.addCell("   3.Update Employee",               LEFT);
        t.addCell("   4.Remove Employee",               LEFT);
        t.addCell("   5.Exit system",                   LEFT);
        System.out.println();
        System.out.println(t.render().trim());
        System.out.println();
    }

    public void showInsertMenu() {
        Table t = new Table(4, BorderStyle.UNICODE_BOX, ShownBorders.SURROUND_HEADER_AND_COLUMNS);
        t.setColumnWidth(0, 16, 20);
        t.setColumnWidth(1, 22, 26);
        t.setColumnWidth(2, 20, 24);
        t.setColumnWidth(3, 10, 14);
        t.addCell("1. Volunteer",          CENTER);
        t.addCell("2. Salaries Employee",  CENTER);
        t.addCell("3.Hourly Employee",     CENTER);
        t.addCell("0. Back",               CENTER);
        System.out.println();
        System.out.println(t.render().trim());
        System.out.println();
    }

    public void showStaffTable(List<StaffMember> list) {
        if (list.isEmpty()) {
            showMessage("No staff records found.");
            return;
        }

        Table t = buildTable();
        addHeader(t);

        for (StaffMember staff : list) {
            if (staff instanceof Volunteer v) {
                addRow(t, "Volunteer",
                        String.valueOf(v.getId()),
                        v.getName(), v.getAddress(),
                        String.format("%.1f", v.getSalary()),
                        "---", "---", "---",
                        String.format("%.1f", v.pay()));

            } else if (staff instanceof SalariedEmployee se) {
                addRow(t, "SalariedEmployee",
                        String.valueOf(se.getId()),
                        se.getName(), se.getAddress(),
                        String.format("%.1f", se.getSalary()),
                        String.format("%.1f", se.getBonus()),
                        "---", "---",
                        String.format("%.1f", se.pay()));

            } else if (staff instanceof HourlySalaryEmployee he) {
                addRow(t, "HourlySalaryEmployee",
                        String.valueOf(he.getId()),
                        he.getName(), he.getAddress(),
                        "---", "---",
                        String.valueOf(he.getHoursWorked()),
                        String.format("%.1f", he.getRate()),
                        String.format("%.1f", he.pay()));
            }
        }



        System.out.println();
        System.out.println(t.render().trim());
        System.out.println();
    }

    public void showMessage(String msg) {
        System.out.println(msg);
    }

    public void showError(String msg) {
        System.out.println("  [ERROR] " + msg);
    }

    public void prompt(String label) {
        System.out.print(label + " : ");
    }

    private Table buildTable() {
        Table t = new Table(9, BorderStyle.UNICODE_BOX, ShownBorders.ALL);
        t.setColumnWidth(0, 20, 22);   // Type
        t.setColumnWidth(1,  5,  8);   // ID
        t.setColumnWidth(2, 12, 18);   // Name
        t.setColumnWidth(3, 10, 14);   // Address
        t.setColumnWidth(4,  9, 12);   // Salary
        t.setColumnWidth(5,  9, 12);   // Bonus
        t.setColumnWidth(6,  7,  9);   // Hours
        t.setColumnWidth(7,  7,  9);   // Rate
        t.setColumnWidth(8,  9, 12);   // Pay
        return t;
    }

    private void addHeader(Table t) {
        t.addCell("Type",    CENTER);
        t.addCell("ID",      CENTER);
        t.addCell("Name",    CENTER);
        t.addCell("Address", CENTER);
        t.addCell("Salary",  CENTER);
        t.addCell("Bonus",   CENTER);
        t.addCell("Hours",   CENTER);
        t.addCell("Rate",    CENTER);
        t.addCell("Pay",     CENTER);
    }

    private void addRow(Table t, String type, String id, String name, String address,
                        String salary, String bonus, String hours, String rate, String pay) {
        t.addCell(type,    CENTER);
        t.addCell(id,      CENTER);
        t.addCell(name,    CENTER);
        t.addCell(address, CENTER);
        t.addCell(salary,  CENTER);
        t.addCell(bonus,   CENTER);
        t.addCell(hours,   CENTER);
        t.addCell(rate,    CENTER);
        t.addCell(pay,     CENTER);
    }
}