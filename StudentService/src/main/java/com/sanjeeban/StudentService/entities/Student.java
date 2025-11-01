package com.sanjeeban.StudentService.entities;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(
        name = "t_student",
        schema = "sms_student",
        uniqueConstraints = {
                @UniqueConstraint(name = "unique_reg_no", columnNames = {"reg_no"})
        }
)
public class Student {

    @Id
    @Column(name = "reg_no", nullable = false, length = 20)
    private String regNo;

    @Column(name = "student_name", nullable = false, length = 150)
    private String studentName;

    @Column(name = "class", nullable = false, length = 20)
    private String className;

    @Column(name = "section", nullable = false, length = 5)
    private String section;

    @Column(name = "date_of_birth", nullable = false)
    private LocalDate dateOfBirth;

    @Column(name = "roll_no", nullable = false)
    private int rollNo;

    public Student() {
    }

    public Student(String regNo, String studentName, String className, String section, LocalDate dateOfBirth, int rollNo) {
        this.regNo = regNo;
        this.studentName = studentName;
        this.className = className;
        this.section = section;
        this.dateOfBirth = dateOfBirth;
        this.rollNo = rollNo;
    }

    public String getRegNo() {
        return regNo;
    }

    public void setRegNo(String regNo) {
        this.regNo = regNo;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getClassName() {
        return className;
    }

    public void setClassName(String className) {
        this.className = className;
    }

    public String getSection() {
        return section;
    }

    public void setSection(String section) {
        this.section = section;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public int getRollNo() {
        return rollNo;
    }

    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }
}

