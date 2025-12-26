package com.mkp.SpringJPA02.entity;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Teacher {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int teacherId;
    private String tName;
    private String tSub;

    @OneToMany(mappedBy = "teacher", cascade = CascadeType.ALL)
    private List<Student> student = new ArrayList<>();

}
