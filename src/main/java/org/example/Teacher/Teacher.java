package org.example.Teacher;
import com.lowagie.text.Document;
import com.lowagie.text.Font;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfWriter;
import jakarta.mail.Multipart;
import jakarta.mail.Transport;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeBodyPart;
import jakarta.mail.internet.MimeMessage;
import jakarta.mail.internet.MimeMultipart;

import org.example.entity.StudentData;
import org.example.entity.StudentReport;
import org.example.entity.TeacherData;
import org.example.util.SessionProvider;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.io.File;
import java.io.FileOutputStream;
import java.util.List;
import java.util.Properties;
import java.util.Scanner;

public class Teacher {


    public static void teacherLogin() {
        SessionFactory sf = null;
        Session s = null;
        Transaction tx = null;

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        Session session = SessionProvider.sessionConnect().openSession();

        Query<TeacherData> query = session.createQuery(
                "FROM TeacherData WHERE email = :email AND password = :password",
                TeacherData.class
        );

        query.setParameter("email", email);
        query.setParameter("password", password);

        TeacherData teacher = query.uniqueResult();

        if (teacher != null) {
            System.out.println(" Teacher Login Successful");
            System.out.println("Welcome " + teacher.getFirstname());

        String choice = "y";
        Scanner sc1 = new Scanner(System.in);
        System.out.println("*********************");

        while (choice.equalsIgnoreCase("y")) {


            System.out.println("STUDENT REPORT GENERATOR");
            System.out.println("1. Enter Student report");
            System.out.println("2. Generate students report with pdf");
            System.out.println("3. update Student marks");
            System.out.println("4. Assign task ");
            System.out.println("5. select your option");
            try {
                int option = sc.nextInt();
                switch (option) {

                    case 1:
                        sf = SessionProvider.sessionConnect();
                        s = sf.openSession();
                        tx = s.beginTransaction();

                        try {

                            StudentReport St = new StudentReport();


                            System.out.print("Enter Student ID: ");
                            int studentId = sc.nextInt();

                            StudentData student = s.get(StudentData.class, studentId);

                            if (student == null) {
                                System.out.println("Student not found!");
                                return;
                            }

                            St.setStudentId(student.getStudentId());
                            St.setEmail(student.getEmail());
                            // 🔹 Standard selection
                            String standard = "";
                            int stdOption;

                            do {
                                System.out.println("Select Standard:");
                                System.out.println("1. 11th");
                                System.out.println("2. 12th");

                                while (!sc.hasNextInt()) {
                                    System.out.println("Invalid input! Enter 1 or 2 only:");
                                    sc.next();
                                }
                                stdOption = sc.nextInt();

                            } while (stdOption != 1 && stdOption != 2);

                            standard = (stdOption == 1) ? "11th" : "12th";
                            St.setStandard(standard);

                            // 🔹 Common subjects
                            System.out.println("Tamil marks (0 to 70):");
                            while (!sc.hasNextInt()) {
                                System.out.println("Invalid input! Enter numbers only:");
                                sc.next();
                            }

                            int tamil;
                            while (true) {
                                tamil = sc.nextInt();
                                if (tamil >= 0 && tamil <= 70) {
                                    break;
                                } else {
                                    System.out.println(" Tamil marks must be between 0 and 70:");
                                }
                            }
                            St.setTamil(String.valueOf(tamil));


                            System.out.println("English marks (0 to 70):");
                            while (!sc.hasNextInt()) {
                                System.out.println("Invalid input! Enter numbers only:");
                                sc.next();
                            }

                            int english;
                            while (true) {
                                english = sc.nextInt();
                                if (english >= 0 && english <= 70) {
                                    break;
                                } else {
                                    System.out.println(" English marks must be between 0 and 70:");
                                }
                            }
                            St.setEnglish(String.valueOf(english));


//                            // 🔹 Group selection
//                            System.out.println("STUDENT REPORT GENERATOR");
//                            System.out.println("1. Maths Biology");
//                            System.out.println("2. Computer Science");
//                            System.out.println("3. Pure Science");
//                            System.out.println("4. Commerce");

                            int groupoption;

                            while (true) {
                                System.out.println("STUDENT REPORT GENERATOR");
                                System.out.println("1. Maths Biology");
                                System.out.println("2. Computer Science");
                                System.out.println("3. Pure Science");
                                System.out.println("4. Commerce");
                                System.out.print("Enter your group option (1-4): ");

                                if (sc.hasNextInt()) {
                                    groupoption = sc.nextInt();

                                    if (groupoption >= 1 && groupoption <= 4) {

                                        int marks;

                                        switch (groupoption) {

                                            case 1:
                                                St.setGroupname("Maths Biology");

                                                System.out.println("Maths marks (0–70):");
                                                do { marks = sc.nextInt(); } while (marks < 0 || marks > 70);
                                                St.setMaths(String.valueOf(marks));

                                                System.out.println("Biology marks (0–70):");
                                                do { marks = sc.nextInt(); } while (marks < 0 || marks > 70);
                                                St.setBiology(String.valueOf(marks));

                                                System.out.println("Physics marks (0–70):");
                                                do { marks = sc.nextInt(); } while (marks < 0 || marks > 70);
                                                St.setPhysics(String.valueOf(marks));

                                                System.out.println("Chemistry marks (0–70):");
                                                do { marks = sc.nextInt(); } while (marks < 0 || marks > 70);
                                                St.setChemistry(String.valueOf(marks));
                                                break;

                                            case 2:
                                                St.setGroupname("Computer Science");

                                                System.out.println("Maths marks (0–70):");
                                                do { marks = sc.nextInt(); } while (marks < 0 || marks > 70);
                                                St.setMaths(String.valueOf(marks));

                                                System.out.println("Computer Science marks (0–70):");
                                                do { marks = sc.nextInt(); } while (marks < 0 || marks > 70);
                                                St.setComputerScience(String.valueOf(marks));

                                                System.out.println("Physics marks (0–70):");
                                                do { marks = sc.nextInt(); } while (marks < 0 || marks > 70);
                                                St.setPhysics(String.valueOf(marks));

                                                System.out.println("Chemistry marks (0–70):");
                                                do { marks = sc.nextInt(); } while (marks < 0 || marks > 70);
                                                St.setChemistry(String.valueOf(marks));
                                                break;

                                            case 3:
                                                St.setGroupname("Pure Science");

                                                System.out.println("Botany marks (0–70):");
                                                do { marks = sc.nextInt(); } while (marks < 0 || marks > 70);
                                                St.setBotany(String.valueOf(marks));

                                                System.out.println("Zoology marks (0–70):");
                                                do { marks = sc.nextInt(); } while (marks < 0 || marks > 70);
                                                St.setZoology(String.valueOf(marks));

                                                System.out.println("Physics marks (0–70):");
                                                do { marks = sc.nextInt(); } while (marks < 0 || marks > 70);
                                                St.setPhysics(String.valueOf(marks));

                                                System.out.println("Chemistry marks (0–70):");
                                                do { marks = sc.nextInt(); } while (marks < 0 || marks > 70);
                                                St.setChemistry(String.valueOf(marks));
                                                break;

                                            case 4:
                                                St.setGroupname("Commerce");

                                                System.out.println("Accountancy marks (0–70):");
                                                do { marks = sc.nextInt(); } while (marks < 0 || marks > 70);
                                                St.setAccountancy(String.valueOf(marks));

                                                System.out.println("Business Studies marks (0–70):");
                                                do { marks = sc.nextInt(); } while (marks < 0 || marks > 70);
                                                St.setBusinessStudies(String.valueOf(marks));

                                                System.out.println("Economics marks (0–70):");
                                                do { marks = sc.nextInt(); } while (marks < 0 || marks > 70);
                                                St.setEconomics(String.valueOf(marks));
                                                break;

                                            default:
                                                System.out.println("Invalid group option");
                                                break;
                                        }

                                        break; // ✅ exits while(true) after valid group processing

                                    } else {
                                        System.out.println("Invalid option! Please enter a number between 1 and 4.");
                                    }

                                } else {
                                    System.out.println("Invalid input! Please enter a number.");
                                    sc.next(); // Consume invalid input
                                }
                            }

// 🔹 Attendance
                            System.out.println("Enter Attendance percentage (0–100):");
                            while (!sc.hasNextDouble()) {
                                System.out.println("Invalid input! Enter numbers only:");
                                sc.next();
                            }

                            double attendance;
                            while (true) {
                                attendance = sc.nextDouble();
                                if (attendance >= 0 && attendance <= 100) {
                                    break;
                                } else {
                                    System.out.println(" Attendance must be between 0 and 100:");
                                }
                            }

                            St.setAttendance(attendance);

                            // 🔹 Assignment marks
                            System.out.println("Enter Assignment marks (0–100):");
                            while (!sc.hasNextInt()) {
                                System.out.println("Invalid input! Enter numbers only:");
                                sc.next();
                            }

                            int assignment;
                            while (true) {
                                assignment = sc.nextInt();
                                if (assignment >= 0 && assignment <= 100) {
                                    break;
                                } else {
                                    System.out.println(" Assignment marks must be between 0 and 100:");
                                }
                            }

                            St.setAssignment(assignment);

                            s.save(St);
                            tx.commit();

                            System.out.println(" Student report created successfully!");

                        } catch (Exception ex) {
                            if (tx != null) tx.rollback();
                            System.out.println(" Error creating report!");
                        } finally {
                            s.close();
                            sf.close();
                        }
                        break;
                    case 2:

                        sf = SessionProvider.sessionConnect();
                        s = sf.openSession();

                        List<StudentReport> students1 =
                                s.createQuery("from StudentReport", StudentReport.class).list();

                        if (students1.isEmpty()) {
                            System.out.println("No student records found!");
                            break;
                        }

                        try {
                            // ================= PDF GENERATION =================
                            Document document = new Document();
                            PdfWriter.getInstance(document,
                                    new FileOutputStream("Student_Report.pdf"));
                            document.open();

                            Font titleFont = new Font(Font.HELVETICA, 18, Font.BOLD);
                            Font headerFont = new Font(Font.HELVETICA, 12, Font.BOLD);
                            Font normalFont = new Font(Font.HELVETICA, 11);

                            document.add(new Paragraph("STUDENT REPORT", titleFont));
                            document.add(new Paragraph(" "));
                            document.add(new Paragraph("===================================="));

                            for (StudentReport st : students1) {

                                document.add(new Paragraph("Student ID : " + st.getStudentId(), headerFont));
                                document.add(new Paragraph(
                                        "Name       : " + st.getFirstname() + " " + st.getLastname(),
                                        normalFont));
                                document.add(new Paragraph("Email      : " + st.getEmail(), normalFont));
                                document.add(new Paragraph("Standard   : " + st.getStandard(), normalFont));
                                document.add(new Paragraph("Group      : " + st.getGroupname(), normalFont));
                                document.add(new Paragraph(" "));

                                document.add(new Paragraph("MARKS", headerFont));
                                document.add(new Paragraph("Tamil   : " + st.getTamil()));
                                document.add(new Paragraph("English : " + st.getEnglish())); // ✅ fixed

                                switch (st.getGroupname()) {

                                    case "Maths Biology":
                                        document.add(new Paragraph("Maths     : " + st.getMaths()));
                                        document.add(new Paragraph("Biology  : " + st.getBiology()));
                                        document.add(new Paragraph("Physics  : " + st.getPhysics()));
                                        document.add(new Paragraph("Chemistry: " + st.getChemistry()));
                                        break;

                                    case "Computer Science":
                                        document.add(new Paragraph("Maths     : " + st.getMaths()));
                                        document.add(new Paragraph("Physics  : " + st.getPhysics()));
                                        document.add(new Paragraph("Chemistry: " + st.getChemistry()));
                                        break;

                                    case "Pure Science":
                                        document.add(new Paragraph("Botany   : " + st.getBotany()));
                                        document.add(new Paragraph("Zoology  : " + st.getZoology()));
                                        document.add(new Paragraph("Physics  : " + st.getPhysics()));
                                        document.add(new Paragraph("Chemistry: " + st.getChemistry()));
                                        break;

                                    case "Commerce":
                                        document.add(new Paragraph("Accountancy     : " + st.getMaths()));
                                        document.add(new Paragraph("BusinessStudies : " + st.getBusinessStudies()));
                                        document.add(new Paragraph("Economics       : " + st.getEconomics()));
                                        break;
                                }

                                document.add(new Paragraph("------------------------------------"));
                            }

                            document.close();
                            System.out.println("PDF generated successfully");

                            // ================= EMAIL SENDING =================
                            String senderEmail = "vigneshvenketesh24@gmail.com";
                            String senderPassword = "sittbsdhhgucnzet";
                            String recipientEmail = "vigneshvikivenketesh@gmail.com";

                            Properties props = new Properties();
                            props.put("mail.smtp.host", "smtp.gmail.com");
                            props.put("mail.smtp.port", "587");
                            props.put("mail.smtp.auth", "true");
                            props.put("mail.smtp.starttls.enable", "true");


                            jakarta.mail.Session emailSession =
                                    jakarta.mail.Session.getInstance(props,
                                            new jakarta.mail.Authenticator() {
                                                @Override
                                                protected jakarta.mail.PasswordAuthentication
                                                getPasswordAuthentication() {
                                                    return new jakarta.mail.PasswordAuthentication(
                                                            senderEmail, senderPassword);
                                                }
                                            });

                            MimeMessage message = new MimeMessage(emailSession);
                            message.setFrom(new InternetAddress(senderEmail));
                            message.setRecipients(
                                    jakarta.mail.Message.RecipientType.TO,
                                    InternetAddress.parse(recipientEmail)
                            );

                            MimeBodyPart textPart = new MimeBodyPart();
                            textPart.setText(
                                    "Hello,\n\nPlease find attached the student report PDF.\n\nRegards");

                            MimeBodyPart filePart = new MimeBodyPart();
                            filePart.attachFile(new File("Student_Report.pdf"));

                            Multipart multipart = new MimeMultipart();
                            multipart.addBodyPart(textPart);
                            multipart.addBodyPart(filePart);

                            message.setContent(multipart);
                            Transport.send(message);

                            System.out.println("Email sent successfully!");

                        } catch (Exception e) {
                            e.printStackTrace();
                        }

                        s.close();
                        sf.close();
                        break;


                    case 3:
                        tx = session.beginTransaction();

                        try {
                            System.out.println("Enter Student ID to update report:");
                            while (!sc.hasNextInt()) {
                                System.out.println("Invalid input! Enter numeric Student ID:");
                                sc.next();
                            }
                            int studentId = sc.nextInt();

                            StudentReport report = session.createQuery(
                                    "FROM StudentReport WHERE studentId = :sid",
                                    StudentReport.class
                            ).setParameter("sid", studentId).uniqueResult();

                            if (report == null) {
                                System.out.println("Student report not found!");
                                break;
                            }

                            System.out.println("Select detail to update:");
                            System.out.println("1. Standard");
                            System.out.println("2. Group");
                            System.out.println("3. Subject Marks");
                            System.out.println("4. Attendance");
                            System.out.println("5. Assignment Marks");
                            System.out.print("Enter option (1-5): ");

                            while (!sc.hasNextInt()) {
                                System.out.println("Invalid option! Enter 1–5:");
                                sc.next();
                            }
                            int opt = sc.nextInt();

                            while (opt < 1 || opt > 5) {
                                System.out.println("Choose between 1–5 only:");
                                opt = sc.nextInt();
                            }

                            int marks;

                            switch (opt) {

                                case 1: // Standard
                                    int stdOpt;
                                    do {
                                        System.out.println("Select Standard:");
                                        System.out.println("1. 11th");
                                        System.out.println("2. 12th");
                                        while (!sc.hasNextInt()) {
                                            System.out.println("Invalid input! Enter 1 or 2:");
                                            sc.next();
                                        }
                                        stdOpt = sc.nextInt();
                                    } while (stdOpt != 1 && stdOpt != 2);

                                    report.setStandard(stdOpt == 1 ? "11th" : "12th");
                                    break;

                                case 2: // Group
                                    System.out.println("Select Group:");
                                    System.out.println("1. Maths Biology");
                                    System.out.println("2. Computer Science");
                                    System.out.println("3. Pure Science");
                                    System.out.println("4. Commerce");

                                    int grp;
                                    do {
                                        while (!sc.hasNextInt()) {
                                            System.out.println("Invalid input! Enter 1–4:");
                                            sc.next();
                                        }
                                        grp = sc.nextInt();
                                    } while (grp < 1 || grp > 4);

                                    switch (grp) {
                                        case 1:
                                            report.setGroupname("Maths Biology");
                                            break;

                                        case 2:
                                            report.setGroupname("Computer Science");
                                            break;

                                        case 3:
                                            report.setGroupname("Pure Science");
                                            break;

                                        case 4:
                                            report.setGroupname("Commerce");
                                            break;

                                        default:
                                            System.out.println("Invalid group option");
                                    }

                                    break;

                                case 3: // Subject Marks
                                    System.out.println("Enter updated marks (0–70):");
                                    do {
                                        while (!sc.hasNextInt()) {
                                            System.out.println("Invalid input! Numbers only:");
                                            sc.next();
                                        }
                                        marks = sc.nextInt();
                                    } while (marks < 0 || marks > 70);

                                    System.out.println("Which subject?");
                                    System.out.println("1. Tamil");
                                    System.out.println("2. English");
                                    System.out.println("3. Maths");
                                    System.out.println("4. Physics");
                                    System.out.println("5. Chemistry");

                                    int sub = sc.nextInt();

                                    switch (sub) {
                                        case 1:
                                            report.setTamil(String.valueOf(marks));
                                            break;

                                        case 2:
                                            report.setEnglish(String.valueOf(marks));
                                            break;

                                        case 3:
                                            report.setMaths(String.valueOf(marks));
                                            break;

                                        case 4:
                                            report.setPhysics(String.valueOf(marks));
                                            break;

                                        case 5:
                                            report.setChemistry(String.valueOf(marks));
                                            break;

                                        default:
                                            System.out.println("Invalid subject!");
                                            break;
                                    }


                                case 4: // Attendance
                                    double att;
                                    do {
                                        System.out.println("Enter Attendance (0–100):");
                                        while (!sc.hasNextDouble()) {
                                            System.out.println("Invalid input! Numbers only:");
                                            sc.next();
                                        }
                                        att = sc.nextDouble();
                                    } while (att < 0 || att > 100);

                                    report.setAttendance(att);
                                    break;

                                case 5: // Assignment
                                    int assign;
                                    do {
                                        System.out.println("Enter Assignment marks (0–100):");
                                        while (!sc.hasNextInt()) {
                                            System.out.println("Invalid input! Numbers only:");
                                            sc.next();
                                        }
                                        assign = sc.nextInt();
                                    } while (assign < 0 || assign > 100);

                                    report.setAssignment(assign);
                                    break;
                            }

                            session.update(report);
                            tx.commit();
                            System.out.println(" Student report updated successfully!");

                        } catch (Exception e) {
                            if (tx != null) tx.rollback();
                            System.out.println(" Error updating student report!");
                        }
                        break;





                    case 4:
                        Session s4 = null;
                        Transaction tx4 = null;

                        try {
                            s4 = SessionProvider.sessionConnect().openSession();
                            tx4 = s4.beginTransaction();

                            System.out.print("Enter Standard (11 or 12): ");
                            String standard = sc.next();

                            while (!(standard.equals("11") || standard.equals("12"))) {
                                System.out.println("Invalid standard! Enter 11 or 12 only:");
                                standard = sc.next();
                            }

                            System.out.print("Enter Assignment Topic: ");
                            String assignment = sc.next();

                            Query query1 = s4.createQuery(
                                    "UPDATE StudentReport SET assignAssignment = :assign WHERE standard = :std"
                            );
                            query1.setParameter("assign", assignment);
                            query1.setParameter("std", standard);

                            int updated = query1.executeUpdate();
                            tx4.commit();

                            if (updated > 0) {
                                System.out.println("Assignment assigned successfully to all " + standard + "th standard students");
                            } else {
                                System.out.println("No students found for this standard");
                            }

                        } catch (Exception e) {
                            if (tx4 != null) tx4.rollback();
                            e.printStackTrace();
                        } finally {
                            if (s4 != null) s4.close();
                        }
                        break;

                }
            } catch (Exception e) {
                System.out.println("please enter options 1-6");
            }
            System.out.println();
            System.out.println("do you want to continue or exit");
            System.out.println("press y or enter any key to exit");
            choice = sc.next();
        }
        System.out.println("end operation");
        } else {
            System.out.println(" Invalid Email or Password");
        }
    }

}


