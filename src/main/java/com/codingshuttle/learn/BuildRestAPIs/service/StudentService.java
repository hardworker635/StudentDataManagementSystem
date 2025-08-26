package com.codingshuttle.learn.BuildRestAPIs.service;
import  java.util.*;

import com.codingshuttle.learn.BuildRestAPIs.dto.StudentDto;
import com.codingshuttle.learn.BuildRestAPIs.entity.Student;

public interface StudentService {

    List<StudentDto> getAllStudents();  // abstract method that can have multiple implementations

    // paymentService -> implemented by razorPay, stripe

    StudentDto getStudentById(Long id);

    boolean createStudentEntry(Student givenStudent);
}
