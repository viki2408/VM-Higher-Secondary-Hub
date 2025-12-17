package org.example.Students;

import org.example.entity.StudentData;
import org.example.entity.StudentReport;
import org.example.util.GenerateStudentReport;
import org.example.util.Mail;
import org.example.util.MailUtil;
import org.example.util.SessionProvider;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.Scanner;

public class Students {

    public static void studentLogin() {
        SessionFactory sf=null;
        Session s=null;
        Transaction tx=null;
        int studentID;
        String choice="y";
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        Session session = SessionProvider.sessionConnect().openSession();

        Query<StudentData> query = session.createQuery(
                "FROM StudentData WHERE email = :email AND password = :password",
                StudentData.class
        );

        query.setParameter("email", email);
        query.setParameter("password", password);

        StudentData student = query.uniqueResult();

        if (student != null) {
            System.out.println(" Student Login Successful");
            System.out.println("Welcome " + student.getFirstname());
            System.out.println("Student ID: " + student.getStudentId());




        while (choice.equalsIgnoreCase("y")) {




            System.out.println("1. get Student report");

        session.close();
        try {
            int option = sc.nextInt();
            switch (option) {
                case 1:
                    sf = SessionProvider.sessionConnect();
                    s = sf.openSession();


                    System.out.println("enter Student ID to search");


                    while (!sc.hasNextInt()) {
                        System.out.println("Invalid input! Student ID must be a number:");
                        sc.next();
                    }
                    studentID = sc.nextInt();
                    StudentReport St1 = s.get(StudentReport.class, studentID);
                    StudentData   St2=s.get(StudentData.class,studentID);
                    if (St1 == null) {
                        System.out.println("Student not found!");
                    } else {
                        System.out.println("STUDENT REPORT");
                        System.out.println("STUDENT DETAILS");
                        System.out.println("Name     : " + St2.getFirstname());
                        System.out.println("Last Name: " + St2.getLastname());
                        System.out.println("Email    : " + St2.getEmail());
                        System.out.println("Standard : " + St1.getStandard());
                        System.out.println("Group Name: " + St1.getGroupname());
                        System.out.println("STUDENT MARKS");
                        System.out.println("Tamil    : " + St1.getTamil());
                        System.out.println("English  : " + St1.getEnglish());

                        String grp = St1.getGroupname();

                        switch (grp) {

                            case "Maths Biology":
                                System.out.println("Maths     : " + St1.getMaths());
                                System.out.println("Biology   : " + St1.getBiology());
                                System.out.println("Physics   : " + St1.getPhysics());
                                System.out.println("Chemistry : " + St1.getChemistry());
                                break;

                            case "Computer Science":
                                System.out.println("Maths     : " + St1.getMaths());
                                System.out.println("Physics   : " + St1.getPhysics());
                                System.out.println("Chemistry : " + St1.getChemistry());
                                break;

                            case "Pure Science":
                                System.out.println("Botany   : " + St1.getBotany());
                                System.out.println("Zoology  : " + St1.getZoology());
                                System.out.println("Physics  : " + St1.getPhysics());
                                System.out.println("Chemistry: " + St1.getChemistry());
                                break;

                            case "Commerce":
                                System.out.println("Accountancy       : " + St1.getMaths());
                                System.out.println("Business Studies  : " + St1.getBusinessStudies());
                                System.out.println("Economics         : " + St1.getEconomics());
                                break;

                            default:
                                System.out.println("No marks available for this group");
                        }


                    }
                    System.out.println("Assignment marks   : " + St1.getAssignment());
                    System.out.println("Attendance         : " + St1.getAttendance());
                    System.out.println("ASSIGNED TASK");
                    System.out.println("Assigned Task      : " + St1.getAssignAssignment());
                    String pdfPath = GenerateStudentReport.generateStudentReportPdf(St1, St2);

                    if (pdfPath != null) {
                        Mail.sendReportMail(St2.getParentMail(), pdfPath);
                    }
                    s.close();
                    break;



            }
        }
        catch (Exception e){
            System.out.println("please enter options 1-6");
        }
        System.out.println();
        System.out.println("do you want to continue or exit");
        System.out.println("press y or enter any key to exit");
        choice= sc.next();
    }
        System.out.println("end operation");
        } else {
            System.out.println(" Invalid Email or Password");
        }
    }

}
