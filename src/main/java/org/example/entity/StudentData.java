package org.example.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "VM_StudentData")
public class StudentData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "studentId")
    private int studentId;

    private String firstname;
    private String lastname;

    @Column(name = "dob")
    private LocalDate dob;

    @Column(unique = true)
    private String email;

    private String password;

    private String fathername;
    private String mothername;
    private String parentmail;
    private String phoneno;


    // Default constructor
    public StudentData() {
    }

    // Parameterized constructor
    public StudentData(String firstname, String lastname, LocalDate dob, String email, String password,
                       String fathername, String mothername, String parentmail, String phoneno) {
        super();
        this.firstname = firstname;
        this.lastname = lastname;
        this.dob = dob;
        this.email = email;
        this.password = password;
        this.fathername = fathername;
        this.mothername = mothername;
        this.parentmail = parentmail;
        this.phoneno = phoneno;
    }

    // Getters & Setters
    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getFirstname() {
        return firstname;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public LocalDate getDob() {
        return dob;
    }

    public void setDob(LocalDate dob) {
        this.dob = dob;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getFatherName() {
        return fathername;
    }

    public void setFatherName(String fatherName) {
        this.fathername = fatherName;
    }

    public String getMotherName() {
        return mothername;
    }

    public void setMotherName(String motherName) {
        this.mothername = motherName;
    }


    public String getParentMail() {
        return parentmail;
    }

    public void setParentMail(String parentMail) {
        this.parentmail = parentMail;
    }

    public String getPhoneNo() {
        return phoneno;
    }

    public void setPhoneNo(String phoneno) {
        this.phoneno = phoneno;
    }


}