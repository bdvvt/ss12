package btvn1;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static ArrayList<Staff> staffList = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n===== EDUCAREER MENU =====");
            System.out.println("1. Add Staff");
            System.out.println("2. Show Staff List");
            System.out.println("3. Update Staff");
            System.out.println("4. Delete Staff");
            System.out.println("5. Exit");
            System.out.print("Choose: ");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    addStaff();
                    break;

                case 2:
                    showStaff();
                    break;

                case 3:
                    updateStaff();
                    break;

                case 4:
                    deleteStaff();
                    break;

                case 5:
                    System.out.println("Exit Program.");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 5);
    }
    public static void addStaff() {
    System.out.println("\n1. Lecturer");
    System.out.println("2. Admin Staff");
    System.out.print("Choose type: ");
    int type = Integer.parseInt(sc.nextLine());

    System.out.print("Enter ID: ");
    int id = Integer.parseInt(sc.nextLine());

    System.out.print("Enter Name: ");
    String name = sc.nextLine();

    System.out.print("Enter Base Salary: ");
    double baseSalary = Double.parseDouble(sc.nextLine());
    if (type == 1) {
            System.out.print("Enter Teaching Hours: ");
            int hours = Integer.parseInt(sc.nextLine());

            staffList.add(new Lecturer(id, name, baseSalary, hours)
            );

        } else if (type == 2) {
            System.out.print("Enter Bonus: ");
            double bonus = Double.parseDouble(sc.nextLine());

            staffList.add(new AdminStaff(id, name, baseSalary, bonus)
            );

        } else {
            System.out.println("Invalid type.");
        }
    }
    public static void showStaff() {
        if (staffList.isEmpty()) {
            System.out.println("No staff found.");
            return;
        }
        System.out.println("\n===== STAFF LIST =====");
        for (Staff s : staffList) {

            s.showInfo();
            System.out.println("Calculated Salary: " + s.calculateTotalSalary());
            System.out.println();
        }
    }
    public static void updateStaff() {

        System.out.print("Enter ID to update: ");
        int id = Integer.parseInt(sc.nextLine());

        boolean found = false;

        for (Staff s : staffList) {

            if (s.getId() == id) {

                found = true;

                System.out.print("New Name: ");
                s.setName(sc.nextLine());

                System.out.print("New Base Salary: ");
                s.setBaseSalary(
                        Double.parseDouble(sc.nextLine())
                );

                if (s instanceof Lecturer) {

                    Lecturer lec = (Lecturer) s;

                    System.out.print(
                            "New Teaching Hours: "
                    );

                    lec.setTeachingHours(
                            Integer.parseInt(sc.nextLine())
                    );

                } else if (s instanceof AdminStaff) {

                    AdminStaff ad = (AdminStaff) s;

                    System.out.print("New Bonus: ");

                    ad.setBonus(
                            Double.parseDouble(sc.nextLine())
                    );
                }

                System.out.println("Updated successfully.");
                break;
            }
        }

        if (!found) {
            System.out.println("Staff not found.");
        }
    }

    public static void deleteStaff() {

        System.out.print("Enter ID to delete: ");
        int id = Integer.parseInt(sc.nextLine());

        boolean removed =
                staffList.removeIf(s -> s.getId() == id);

        if (removed) {
            System.out.println("Deleted successfully.");
        } else {
            System.out.println("Staff not found.");
        }
    }

}
