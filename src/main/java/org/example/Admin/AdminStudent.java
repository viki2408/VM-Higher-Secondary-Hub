package org.example.Admin;

import org.example.entity.StudentData;
import org.example.entity.StudentReport;
import org.example.util.MailUtil;
import org.example.util.SessionProvider;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class AdminStudent {
    String BLUE    = "\u001B[34m";
    String RESET = "\u001B[0m";
    public static void addStudent(Scanner sc) {
        SessionFactory sf = null;
        Session s = null;

        String choice = "y";

        while (choice.equalsIgnoreCase("y")) {

            System.out.println("\n=========== STUDENT MANAGEMENT ===========");
            System.out.println("1. Add New Student");
            System.out.println("2. update existing  Student");
            System.out.println("3. Delete Student  Data");
            System.out.println("4. Exit");
            System.out.print("Select your option: ");

            if (!sc.hasNextInt()) {
                System.out.println("Enter number only!");
                sc.next();
                continue;
            }

            int option = sc.nextInt();

            switch (option) {

                case 1:
                    addNewStudent(sc);
                    break;

                case 4:
                    System.out.println("Exiting Student Module");
                    return;
                case 2:
                    Session session = SessionProvider.sessionConnect().openSession();
                    Transaction tx = session.beginTransaction();

                    System.out.println("Enter student ID to update:");
                    while (!sc.hasNextInt()) {
                        System.out.println("Invalid input! Student ID must be a number:");
                        sc.next();
                    }
                    int studentId = sc.nextInt();

                    StudentData st = session.get(StudentData.class, studentId);

                    if (st == null) {
                        System.out.println("Student ID not found!");
                    } else {

                        System.out.println("Select detail to update:");
                        System.out.println("1. First Name");
                        System.out.println("2. Last Name");
                        System.out.println("3. Email");
                        System.out.println("4. DOB");
                        System.out.println("5. Father Name");
                        System.out.println("6. Mother Name");
                        System.out.println("7. Parent Phone");
                        System.out.println("8. Parent Email");
                        System.out.print("Enter your option (1-8): ");

                        while (!sc.hasNextInt()) {
                            System.out.println("Invalid option! Enter 1–8:");
                            sc.next();
                        }
                        int opt = sc.nextInt();

                        while (opt < 1 || opt > 8) {
                            System.out.println("Please select between 1–8 only:");
                            while (!sc.hasNextInt()) {
                                System.out.println("Invalid input! Enter 1–8:");
                                sc.next();
                            }
                            opt = sc.nextInt();
                        }

                        switch (opt) {

                            case 1:
                                System.out.println("Enter new first name:");
                                String fname = sc.next();
                                while (!fname.matches("[a-zA-Z]+")) {
                                    System.out.println("Invalid name! Enter letters only:");
                                    fname = sc.next();
                                }
                                st.setFirstname(fname);
                                break;

                            case 2:
                                System.out.println("Enter new last name:");
                                String lname = sc.next();
                                while (!lname.matches("[a-zA-Z]+")) {
                                    System.out.println("Invalid name! Enter letters only:");
                                    lname = sc.next();
                                }
                                st.setLastname(lname);
                                break;

                            case 3:
                                System.out.println("Enter new email:");
                                String mail = sc.next();
                                while (!(mail.contains("@") && mail.contains("."))) {
                                    System.out.println("Invalid email! Enter valid email:");
                                    mail = sc.next();
                                }
                                st.setEmail(mail);
                                break;

                            case 4:
                                LocalDate dob;
                                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
                                System.out.print("Enter new DOB (yyyy-MM-dd): ");
                                while (true) {
                                    try {
                                        dob = LocalDate.parse(sc.next(), formatter);
                                        break;
                                    } catch (DateTimeParseException e) {
                                        System.out.print("Invalid format. Re-enter: ");
                                    }
                                }
                                st.setDob(dob);
                                break;

                            case 5:
                                System.out.println("Enter new father name:");
                                String father = sc.next();
                                while (!father.matches("[a-zA-Z]+")) {
                                    System.out.println("Invalid name! Enter letters only:");
                                    father = sc.next();
                                }
                                st.setFatherName(father);
                                break;

                            case 6:
                                System.out.println("Enter new mother name:");
                                String mother = sc.next();
                                while (!mother.matches("[a-zA-Z]+")) {
                                    System.out.println("Invalid name! Enter letters only:");
                                    mother = sc.next();
                                }
                                st.setMotherName(mother);
                                break;

                            case 7:
                                System.out.println("Enter new parent phone number:");
                                String phone = sc.next();
                                while (!phone.matches("\\d{10}")) {
                                    System.out.println("Invalid phone! Enter 10 digits:");
                                    phone = sc.next();
                                }
                                st.setPhoneNo(phone);
                                break;

                            case 8:
                                System.out.println("Enter new parent email:");
                                String parentMail = sc.next();
                                while (!(parentMail.contains("@") && parentMail.contains("."))) {
                                    System.out.println("Invalid email! Enter valid email:");
                                    parentMail = sc.next();
                                }
                                st.setParentMail(parentMail);
                                break;
                        }

                        session.update(st);
                        tx.commit();
                        System.out.println("Student details updated successfully!");
                    }

                    session.close();
                    break;
                case 3:
                    sf = SessionProvider.sessionConnect();
                    s = sf.openSession();
                    tx = s.beginTransaction();
                    System.out.println("enter Student Id to delete");


                    while (!sc.hasNextInt()) {
                        System.out.println("Invalid input! Student ID must contain numbers only:");
                        sc.next();
                    }
                    studentId = sc.nextInt();
                    StudentData std = s.get(StudentData.class, studentId);
                    StudentReport std1=s.get(StudentReport.class,studentId);
                    if (std == null) {
                        System.out.println("Student ID not found!");
                    } else {
                        s.delete(std);
                        s.delete(std1);
                        tx.commit();
                        System.out.println("Student deleted successfully!");
                    }

                    s.close();
                    sf.close();
                    break;
                default:
                    System.out.println("Invalid option!");
            }

            System.out.print("\nContinue? (y/n): ");
            choice = sc.next();
        }
    }

    private static void addNewStudent(Scanner sc) {

        Transaction tx = null;

        try (Session session = SessionProvider.sessionConnect().openSession()) {

            tx = session.beginTransaction();

            System.out.print("First Name: ");
            String firstname = sc.next();

            System.out.print("Last Name: ");
            String lastname = sc.next();

            System.out.print("Student Email: ");
            String email = sc.next();

            // Password
            String password;
            System.out.print("Password: ");
            while (true) {
                password = sc.next();
                if (password.matches("^(?=.*[A-Za-z])(?=.*\\d)(?=.*[@#$%&*!]).{8,}$")) {
                    break;
                }
                System.out.print("Weak password. Try again: ");
            }

            // DOB
            LocalDate dob;
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            System.out.print("DOB (yyyy-MM-dd): ");
            while (true) {
                try {
                    dob = LocalDate.parse(sc.next(), formatter);
                    break;
                } catch (DateTimeParseException e) {
                    System.out.print("Invalid format. Re-enter: ");
                }
            }

            // Parent details
            System.out.print("Father Name: ");
            String father = sc.next();

            System.out.print("Mother Name: ");
            String mother = sc.next();



            System.out.print("Parent Phone Number: ");
            String phone = sc.next();
            System.out.print("Parent Email: ");
            String parentMail = sc.next();

            StudentData student = new StudentData(
                    firstname, lastname, dob, email, password,
                    father, mother, parentMail, phone);

            session.save(student);
            tx.commit();

            // Mail to student
            MailUtil.sendMail(
                    email,
                    "Student Login Credentials",
                    "Hello " + firstname +
                            "\nYour account has been created." +
                            "\nEmail: " + email +
                            "\nPassword: " + password +
                            "Use this details for your logins",
                    "Thanks for Joining our center");

            // Mail to parent
            MailUtil.sendMail(
                     parentMail,
                    "Student Admission Confirmation",
                    "Your child " + firstname + " has been successfully registered.",
                    "Thanks for Joining our center"
            );

            System.out.println("Student added & emails sent successfully!");

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            System.out.println("Error adding student");
            e.printStackTrace();
        }
    }
}