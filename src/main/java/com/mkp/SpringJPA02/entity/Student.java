package com.mkp.SpringJPA02.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int rollNo;
    @Column(name = "Std_Name")
    private String name;
    private String email;
    private String course;

    @OneToOne(mappedBy = "student", cascade = CascadeType.ALL)
    private Laptop laptop;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "teacherId")
    private Teacher teacher;

    @ManyToMany
    @JoinTable(name="student_subject",
    joinColumns = @JoinColumn(name="studentId"),inverseJoinColumns = @JoinColumn(name="subject_id"))
    @JsonIgnoreProperties("student")
    private Set<Subject> subject = new HashSet<>();

    public Student() {
    }

    public Student(String name, String email, String course) {

        this.name = name;
        this.email = email;
        this.course = course;
    }

    public int getRollNo() {
        return rollNo;
    }

    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }
}
