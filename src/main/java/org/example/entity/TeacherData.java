package org.example.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDate;

    @Entity
    @Table(name = "VM_TEACHER")
    public class TeacherData {

        @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
        @Column(name = "TeacherId")
        private int TeacherId;

        private String firstname;
        private String lastname;
        @Column(name = "dob")
        private LocalDate dob;
        @Column(unique = true)
        private String email;

        private double salary;
        private String password;

        // 🔹 Default constructor (required by Hibernate)
        public TeacherData() {
        }

        // 🔹 Parameterized constructor
        public TeacherData(int TeacherId,String firstname, String lastname, String email,LocalDate dob,double salary,String password) {
            this.TeacherId = TeacherId;
            this.firstname = firstname;
            this.lastname = lastname;
            this.dob = dob;
            this.email = email;
            this.salary=salary;
            this.password=password;



        }

        // 🔹 Getters & Setters

        public int getTeacherId() {
            return TeacherId;
        }

        public void setTeacherId(int TeacherId) {
            this.TeacherId = TeacherId;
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

        public double getSalary() {
            return salary;
        }

        public void setSalary(double salary) {
            this.salary = salary;
        }
        public String getPassword() {
            return password;
        }

        public void setPassword(String password) {
            this.password = password;
        }

    }


