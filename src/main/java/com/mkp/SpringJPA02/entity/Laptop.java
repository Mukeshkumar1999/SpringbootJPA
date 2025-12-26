package com.mkp.SpringJPA02.entity;

import jakarta.persistence.*;

@Entity
public class Laptop {
    @Id
    private int id;
    private String BrandName;
    private int Price;
    private String modelNo;

    @OneToOne
    @JoinColumn(name = "student_rollNo",unique = true)
    private Student student;


}
