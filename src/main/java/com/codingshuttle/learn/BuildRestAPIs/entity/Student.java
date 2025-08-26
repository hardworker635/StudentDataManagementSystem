package com.codingshuttle.learn.BuildRestAPIs.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

@Setter // to access the private fields - public getters and methods to map object with relation
@Getter
@Entity // maps to Jakarta
public class Student {

    @Id // Indication that this field is a primary key and generates the value
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long studentId;

    private String studentName;
    private int age;
    private String email;

    // a table called Student is created with 4 columns studentId, studentName, age and email
}
