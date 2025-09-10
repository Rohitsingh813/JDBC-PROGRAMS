package com.companyapp;

import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CompanyOperations ops = new CompanyOperations();

        while (true) {
            System.out.println("\n--- Company Menu ---");
            System.out.println("1. Add company");
            System.out.println("2. Modify company");
            System.out.println("3. Remove company");
            System.out.println("4. Show all companies");
            System.out.println("5. Search company by id");
            System.out.println("6. Exit");
            System.out.print("Choice: ");

            int ch;
            try {
                ch = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid choice.");
                continue;
            }

            switch (ch) {
                case 1 -> {
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Address: ");
                    String address = sc.nextLine();
                    System.out.print("Branch: ");
                    String branch = sc.nextLine();
                    ops.addCompany(name, address, branch);
                }
                case 2 -> {
                    System.out.print("Company id: ");
                    int id = Integer.parseInt(sc.nextLine());
                    System.out.print("New name: ");
                    String n = sc.nextLine();
                    System.out.print("New address: ");
                    String a = sc.nextLine();
                    System.out.print("New branch: ");
                    String b = sc.nextLine();
                    ops.modifyCompany(id, n, a, b);
                }
                case 3 -> {
                    System.out.print("Company id: ");
                    int id = Integer.parseInt(sc.nextLine());
                    ops.removeCompany(id);
                }
                case 4 -> ops.showCompanies();
                case 5 -> {
                    System.out.print("Company id: ");
                    int id = Integer.parseInt(sc.nextLine());
                    ops.searchCompany(id);
                }
                case 6 -> {
                    System.out.println("👋 Bye.");
                    sc.close();
                    return;
                }
                default -> System.out.println("Invalid choice.");
            }
        }
    }
}
