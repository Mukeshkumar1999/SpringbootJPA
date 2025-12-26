package com.mkp.SpringJPA02.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
public class Subject {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int subId;
    private String sunName;


    @ManyToMany(mappedBy = "subject")
    @JsonIgnoreProperties("subject")
    private Set<Student> student = new HashSet<>();
}
