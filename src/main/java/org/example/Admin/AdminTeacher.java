package org.example.Admin;
import org.example.entity.TeacherData;
import org.example.util.MailUtil;
import org.example.util.SessionProvider;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class AdminTeacher {

    public static void addTeacher(Scanner sc) {

        SessionFactory sf = null;
        Session s = null;
        Transaction tx = null;
        String firstname, lastname, email, password;

        LocalDate dob;
        double salary;
        int TeacherId;
        String choice = "y";
        Scanner sc1 = new Scanner(System.in);
        System.out.println("*********************");

        while (choice.equalsIgnoreCase("y")) {

          //  System.out.println("*********************");
            System.out.println("=========== STAFF MANAGEMENT ===========");
            System.out.println("1. Assign new Teacher");
            System.out.println("2. get teachers data");
            System.out.println("3. get all teachers data");
            System.out.println("4. update Teachers data");
            System.out.println("5. delete teachers data");
            System.out.println(" press any key to exit");
            try {
                int option = sc1.nextInt();
                switch (option) {


                    case 1:
                        sf = SessionProvider.sessionConnect();
                        s = sf.openSession();
                        tx = s.beginTransaction();

                        try {

                            System.out.println("Teachers  ID:");
                            while (!sc.hasNextInt()) {
                                System.out.println("Invalid input! Enter numbers only:");
                                sc.next();
                            }
                            TeacherId = sc.nextInt();

                            System.out.println("Enter Teacher first name:");
                            while (!(firstname = sc.next()).matches("[a-zA-Z]+")) {
                                System.out.println("Invalid name! Enter letters only:");
                            }

                            // lastname
                            System.out.println("Teacher's last name:");
                            while (!(lastname = sc.next()).matches("[a-zA-Z]+")) {
                                System.out.println("Invalid last name! Enter letters only:");
                            }

                            // email
                            System.out.println("Teacher's email:");
                            while (!(email = sc.next()).contains("@")) {
                                System.out.println("Invalid email! Try again:");
                            }

                            // salary
                            System.out.println("enter Teacher's salary:");
                            while (!sc.hasNextDouble()) {
                                System.out.println("Invalid salary! Enter numbers only:");
                                sc.next();
                            }

                            salary = sc.nextDouble();
                            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
                            System.out.println("Enter Password (min 8 chars, must include letter, number & special char):");

                            while (true) {
                                password = sc.next();

                                if (password.length() < 8) {
                                    System.out.println("❌ Password must be at least 8 characters long:");
                                    continue;
                                }
                                if (!password.matches(".*[A-Za-z].*")) {
                                    System.out.println("❌ Password must contain at least one letter:");
                                    continue;
                                }
                                if (!password.matches(".*[0-9].*")) {
                                    System.out.println("❌ Password must contain at least one number:");
                                    continue;
                                }
                                if (!password.matches(".*[@#$%&*!].*")) {
                                    System.out.println("❌ Password must contain at least one special character (@#$%&*!):");
                                    continue;
                                }
                                break;
                            }

                            System.out.println("Enter Date of Birth (yyyy-MM-dd):");
                            while (true) {
                                String dobInput = sc.next();
                                try {
                                    dob = LocalDate.parse(dobInput, formatter);
                                    break; // valid date → exit loop
                                } catch (DateTimeParseException e) {
                                    System.out.println("❌ Invalid date format! Please enter as yyyy-MM-dd:");
                                }
                            }

                           // password = firstname + dob;



                            TeacherData e = new TeacherData(TeacherId, firstname, lastname, email, dob, salary,password);
                            s.save(e);
                            tx.commit();
                            System.out.println("Teacher data created successfully!");

                            MailUtil.sendMail(
                                    email,
                                    "Teacher Login Credentials",
                                    "Hello  " + firstname +
                                            "Welcome to VM Higher Secondary Hub,this is to inform you that you have been selected for teaching" +
                                            "\nyour registered email: " + email +
                                            "\nYour Password: " + password +
                                            "use this mail and password to access student management",
                                    "Thanks for Joining our center");

                            System.out.println(" Teacher added & password sent to email");

                        } catch (Exception ex) {
                            if (tx != null) tx.rollback();
                            System.out.println("Error creating employee!");
                        } finally {
                            s.close();
                            sf.close();
                        }

                        break;
                    case 2:
                        sf = SessionProvider.sessionConnect();
                        s = sf.openSession();

                        try {
                            System.out.print("Enter Teacher ID to view details: ");
                            int id = sc.nextInt();

                            TeacherData teacher = s.get(TeacherData.class, id);

                            if (teacher != null) {
                                System.out.println("------ Teacher Details ------");
                                System.out.println("ID       : " + teacher.getTeacherId());
                                System.out.println("Name     : " + teacher.getFirstname() + " " + teacher.getLastname());
                                System.out.println("Email    : " + teacher.getEmail());
                                System.out.println("DOB      : " + teacher.getDob());
                                System.out.println("Salary   : " + teacher.getSalary());
                            } else {
                                System.out.println("❌ Teacher not found!");
                            }

                        } catch (Exception e) {
                            System.out.println("Error fetching teacher details");
                        } finally {
                            s.close();
                            sf.close();
                        }
                        break;
                    case 3:
                        sf = SessionProvider.sessionConnect();
                        s = sf.openSession();

                        try {
                            List<TeacherData> teachers =
                                    s.createQuery("from TeacherData", TeacherData.class).list();

                            if (teachers.isEmpty()) {
                                System.out.println("No teachers found!");
                            } else {
                                System.out.println("------ All Teachers ------");
                                for (TeacherData t : teachers) {
                                    System.out.println(
                                            t.getTeacherId() + " | " +
                                                    t.getFirstname() + " " + t.getLastname() +
                                                    " | " + t.getEmail()
                                    );
                                }
                            }

                        } catch (Exception e) {
                            System.out.println("Error fetching teachers list");
                        } finally {
                            s.close();
                            sf.close();
                        }
                        break;

                    case 4:
                        sf = SessionProvider.sessionConnect();
                        s = sf.openSession();
                        tx = s.beginTransaction();

                        try {
                            System.out.print("Enter Teacher ID to update: ");
                            while (!sc.hasNextInt()) {
                                System.out.println("Invalid input! Enter numbers only:");
                                sc.next();
                            }
                            int id = sc.nextInt();

                            TeacherData teacher = s.get(TeacherData.class, id);

                            if (teacher == null) {
                                System.out.println(" Teacher not found!");
                                break;
                            }

                            System.out.println("------ Update Menu ------");
                            System.out.println("1. First Name");
                            System.out.println("2. Last Name");
                            System.out.println("3. Email");
                            System.out.println("4. Salary");
                            System.out.println("5. Password");
                            System.out.println("6. Date of Birth");
                            System.out.print("Select field to update: ");

                            int updateChoice = sc.nextInt();

                            switch (updateChoice) {

                                case 1:
                                    System.out.println("Enter new first name:");
                                    while (!(firstname = sc.next()).matches("[a-zA-Z]+")) {
                                        System.out.println("Invalid name! Enter letters only:");
                                    }
                                    teacher.setFirstname(firstname);
                                    break;

                                case 2:
                                    System.out.println("Enter new last name:");
                                    while (!(lastname = sc.next()).matches("[a-zA-Z]+")) {
                                        System.out.println("Invalid last name! Enter letters only:");
                                    }
                                    teacher.setLastname(lastname);
                                    break;

                                case 3:
                                    System.out.println("Enter new email:");
                                    while (!(email = sc.next()).contains("@")) {
                                        System.out.println("Invalid email! Try again:");
                                    }
                                    teacher.setEmail(email);
                                    break;

                                case 4:
                                    System.out.println("Enter new salary:");
                                    while (!sc.hasNextDouble()) {
                                        System.out.println("Invalid salary! Enter numbers only:");
                                        sc.next();
                                    }
                                    salary = sc.nextDouble();
                                    teacher.setSalary(salary);
                                    break;

                                case 5:
                                    System.out.println("Enter new Password:");
                                    while (true) {
                                        password = sc.next();
                                        if (password.length() < 8 ||
                                                !password.matches(".*[A-Za-z].*") ||
                                                !password.matches(".*[0-9].*") ||
                                                !password.matches(".*[@#$%&*!].*")) {
                                            System.out.println(" Weak password! Try again:");
                                            continue;
                                        }
                                        break;
                                    }
                                    teacher.setPassword(password);
                                    break;

                                case 6:
                                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
                                    System.out.println("Enter new DOB (yyyy-MM-dd):");
                                    while (true) {
                                        try {
                                            dob = LocalDate.parse(sc.next(), formatter);
                                            break;
                                        } catch (DateTimeParseException e) {
                                            System.out.println(" Invalid date format!");
                                        }
                                    }
                                    teacher.setDob(dob);
                                    break;

                                default:
                                    System.out.println(" Invalid option!");
                                    break;
                            }

                            s.update(teacher);
                            tx.commit();

                            System.out.println(" Teacher field updated successfully!");

                        } catch (Exception e) {
                            if (tx != null) tx.rollback();
                            System.out.println(" Error updating teacher!");
                        } finally {
                            s.close();
                            sf.close();
                        }
                        break;


                    case 5:
                        sf = SessionProvider.sessionConnect();
                        s = sf.openSession();
                        tx = s.beginTransaction();

                        try {
                            System.out.print("Enter Teacher ID to delete: ");
                            int id = sc.nextInt();

                            TeacherData teacher = s.get(TeacherData.class, id);

                            if (teacher == null) {
                                System.out.println("Teacher not found!");
                                break;
                            }

                            s.delete(teacher);
                            tx.commit();

                            System.out.println(" Teacher deleted successfully!");

                        } catch (Exception e) {
                            if (tx != null) tx.rollback();
                            System.out.println("Error deleting teacher");
                        } finally {
                            s.close();
                            sf.close();
                        }
                        break;

                }
            }

            catch (Exception e){
                System.out.println("please enter options 1-5");
            }
            System.out.println();
            System.out.println("do you want to continue or exit");
            System.out.println("press y or enter any key to exit");
            choice= sc.next();
        }
        System.out.println("end operation");
        }



    }




