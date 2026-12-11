
package com.Dec8;

import java.util.HashMap;
import java.util.Scanner;
import java.util.Map;

// Custom Exception
class MedicineNotFoundException extends Exception {
    MedicineNotFoundException(String msg) {
        super(msg);
    }
}

class Medicine {

    int id;
    String name;
    String company;
    String category;
    double price;

    Medicine(int id, String name, String company,
             String category, double price) {

        this.id = id;
        this.name = name;
        this.company = company;
        this.category = category;
        this.price = price;
    }

    void display() {

        System.out.println("Medicine ID: " + id);
        System.out.println("Medicine Name: " + name);
        System.out.println("Company: " + company);
        System.out.println("Category: " + category);
        System.out.println("Price: " + price);
        System.out.println("----------------------");
    }
}

public class MedicalManagementSystem {

    static HashMap<Integer, Medicine> map =
            new HashMap<Integer, Medicine>();

    static Scanner sc = new Scanner(System.in);

    // Add Medicine
    static void addMedicine() {

        System.out.print("Enter Medicine ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (map.containsKey(id)) {
            System.out.println("Duplicate Medicine ID!");
            return;
        }

        System.out.print("Enter Medicine Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Company Name: ");
        String company = sc.nextLine();

        System.out.print("Enter Category: ");
        String category = sc.nextLine();

        System.out.print("Enter Price: ");
        double price = sc.nextDouble();

        if (price <= 0) {
            System.out.println("Invalid Price!");
            return;
        }

        Medicine m = new Medicine(
                id, name, company, category, price);

        map.put(id, m);

        System.out.println("Medicine Added Successfully!");
    }

    // Display Medicine
    static void displayMedicine() {

        if (map.isEmpty()) {
            System.out.println("No Medicine Available!");
            return;
        }

        for (Map.Entry<Integer, Medicine> e :
                map.entrySet()) {

            e.getValue().display();
        }
    }

    // Search Medicine
    static void searchMedicine()
            throws MedicineNotFoundException {

        System.out.print("Enter Medicine ID: ");
        int id = sc.nextInt();

        if (!map.containsKey(id)) {
            throw new MedicineNotFoundException(
                    "Medicine Not Found!");
        }

        map.get(id).display();
    }

    // Update Medicine
    static void updateMedicine()
            throws MedicineNotFoundException {

        System.out.print("Enter Medicine ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (!map.containsKey(id)) {
            throw new MedicineNotFoundException(
                    "Medicine Not Found!");
        }

        Medicine m = map.get(id);

        System.out.print("Enter New Medicine Name: ");
        m.name = sc.nextLine();

        System.out.print("Enter New Company: ");
        m.company = sc.nextLine();

        System.out.print("Enter New Category: ");
        m.category = sc.nextLine();

        System.out.print("Enter New Price: ");
        double price = sc.nextDouble();

        if (price <= 0) {
            System.out.println("Invalid Price!");
            return;
        }

        m.price = price;

        System.out.println("Medicine Updated Successfully!");
    }

    // Delete Medicine
    static void deleteMedicine()
            throws MedicineNotFoundException {

        System.out.print("Enter Medicine ID: ");
        int id = sc.nextInt();

        if (!map.containsKey(id)) {
            throw new MedicineNotFoundException(
                    "Medicine Not Found!");
        }

        map.remove(id);

        System.out.println("Medicine Deleted Successfully!");
    }

    // Search By Category
    static void searchByCategory() {

        sc.nextLine();

        System.out.print("Enter Category: ");
        String category = sc.nextLine();

        boolean found = false;

        for (Medicine m : map.values()) {

            if (m.category.equalsIgnoreCase(category)) {

                m.display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("Category Not Found!");
        }
    }

    // Main Method
    public static void main(String[] args) {

        int choice = 0;

        do {

            try {

                System.out.println("\n===== MEDICAL MANAGEMENT SYSTEM =====");

                System.out.println("1. Add Medicine");
                System.out.println("2. Display Medicine");
                System.out.println("3. Search Medicine");
                System.out.println("4. Update Medicine");
                System.out.println("5. Delete Medicine");
                System.out.println("6. Search By Category");
                System.out.println("7. Exit");

                System.out.print("Enter Choice: ");
                choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        addMedicine();
                        break;

                    case 2:
                        displayMedicine();
                        break;

                    case 3:
                        searchMedicine();
                        break;

                    case 4:
                        updateMedicine();
                        break;

                    case 5:
                        deleteMedicine();
                        break;

                    case 6:
                        searchByCategory();
                        break;

                    case 7:
                        System.out.println("Thank You!");
                        break;

                    default:
                        System.out.println("Invalid Choice!");
                }

            } catch (MedicineNotFoundException e) {

                System.out.println("Error: " + e.getMessage());

            } catch (Exception e) {

                System.out.println("Invalid Input!");
                sc.nextLine();
            }

        } while (choice != 7);

        sc.close();
    }
}
