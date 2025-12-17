package org.example;

import org.example.Admin.Admin;
import org.example.Students.Students;
import org.example.Teacher.Teacher;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        // ANSI colors
        String CYAN   = "\u001B[96m";
        String RESET  = "\u001B[0m";
        String BLUE   = "\u001B[34m";
        String WHITE  = "\u001B[37m";
        String BLINK  = "\u001B[5m";
        String YELLOW = "\u001B[33m";
        String RED    = "\u001B[31m";

        // Start Hibernate once
        SessionFactory sf = new Configuration().configure().buildSessionFactory();
        sf.close();

        Scanner sc = new Scanner(System.in);
        String choice = "y";

        while (choice.equalsIgnoreCase("y")) {

            System.out.println(CYAN + "----------VM Higher Secondary Hub----------" + RESET);
            System.out.println(CYAN + BLINK + "------------------WELCOME!-----------------" + RESET);

            System.out.println(BLUE   + "1-Admin Login"   + RESET);
            System.out.println(WHITE  + "2-Teacher Login" + RESET);
            System.out.println(YELLOW + "3-Students Login"+ RESET);

            int option;
            while (true) {
                System.out.print("Enter option (1-3): ");
                if (sc.hasNextInt()) {
                    option = sc.nextInt();
                    if (option >= 1 && option <= 3) break;
                } else {
                    sc.next(); // clear invalid input
                }
                System.out.println(RED + "Invalid option! Please choose again." + RESET);
            }

            switch (option) {
                case 1:
                    Admin.AdminMenu();
                    break;
                case 2:
                    Teacher.teacherLogin();
                    break;
                case 3:
                    Students.studentLogin();
                    break;
            }

            System.out.println();
            System.out.print("Do you want to continue? (y/n): ");
            choice = sc.next();
            System.out.println();
        }

        System.out.println(RED + "Thank you for using VM Higher Secondary Hub!" + RESET);
        sc.close();
    }
}
