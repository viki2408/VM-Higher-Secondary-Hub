package org.example.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "vm_report")
public class StudentReport {

    @Id
    private int studentId;
    private String firstname;
    private String lastname;
    //   @Column(name = "studentEmail", nullable = false)
    private String email;
    private String standard;
    private String groupname;

    // Subjects
    private String tamil;
    private String english;
    private String maths;
    private String physics;
    private String chemistry;
    private String biology;
    private String computerScience;
    private String accountancy;
    private String businessStudies;
    private String economics;
    private String botany;
    private String zoology;

    private double attendance;
    private int assignment;
    private String assignAssignment;

    //  Default constructor
    public StudentReport() {
    }

    //  Parameterized constructor
    public StudentReport(

            //  String email,
            String standard,
            String groupname
    ) {

        // this.email = email;
        this.standard = standard;
        this.groupname = groupname;
    }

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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getStandard() {
        return standard;
    }

    public void setStandard(String standard) {
        this.standard = standard;
    }

    public String getGroupname() {
        return groupname;
    }

    public void setGroupname(String groupname) {
        this.groupname = groupname;
    }

    public String getTamil() {
        return tamil;
    }

    public void setTamil(String tamil) {
        this.tamil = tamil;
    }

    public String getEnglish() {
        return english;
    }

    public void setEnglish(String english) {
        this.english = english;
    }

    public String getMaths() {
        return maths;
    }

    public void setMaths(String maths) {
        this.maths = maths;
    }

    public String getPhysics() {
        return physics;
    }

    public void setPhysics(String physics) {
        this.physics = physics;
    }

    public String getChemistry() {
        return chemistry;
    }

    public void setChemistry(String chemistry) {
        this.chemistry = chemistry;
    }

    public String getBiology() {
        return biology;
    }

    public void setBiology(String biology) {
        this.biology = biology;
    }

    public String getComputerScience() {
        return computerScience;
    }

    public void setComputerScience(String computerScience) {
        this.computerScience = computerScience;
    }

    public String getAccountancy() {
        return accountancy;
    }

    public void setAccountancy(String accountancy) {
        this.accountancy = accountancy;
    }

    public String getBusinessStudies() {
        return businessStudies;
    }

    public void setBusinessStudies(String businessStudies) {
        this.businessStudies = businessStudies;
    }

    public String getEconomics() {
        return economics;
    }

    public void setEconomics(String economics) {
        this.economics = economics;
    }

    public String getBotany() {
        return botany;
    }

    public void setBotany(String botany) {
        this.botany = botany;
    }

    public String getZoology() {
        return zoology;
    }

    public void setZoology(String zoology) {
        this.zoology = zoology;
    }

    public double getAttendance() {
        return attendance;
    }

    public void setAttendance(double attendance) {
        this.attendance = attendance;
    }

    public int getAssignment() {
        return assignment;
    }

    public void setAssignment(int assignment) {
        this.assignment = assignment;
    }

    public String getAssignAssignment() {
        return assignAssignment;
    }

    public void setAssignAssignment(String assignAssignment) {
        this.assignAssignment = assignAssignment;
    }
}