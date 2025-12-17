package org.example.Admin;

import java.util.Scanner;

public class Admin {

    private static final String ADMIN_PASSWORD = "admin123";
    public static void AdminMenu() {
        String BLUE    = "\u001B[34m";
        String RESET = "\u001B[0m";
        System.out.println(BLUE+"-------Admin Profile-------"+RESET);



            Scanner sc = new Scanner(System.in);

            System.out.print("Enter Admin Password: ");
            String pass = sc.nextLine();

            if (!pass.equals(ADMIN_PASSWORD)) {
                System.out.println(" Wrong password!");
                return;
            }

            System.out.println(" Admin Login Successful");
            System.out.println("1.Teacher details");
            System.out.println("2.Student details");

            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                AdminTeacher.addTeacher(sc);
            } else if (choice == 2) {
                AdminStudent.addStudent(sc);
            }
    }
}
