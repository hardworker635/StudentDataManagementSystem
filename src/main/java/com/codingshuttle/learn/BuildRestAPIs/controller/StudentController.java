package com.codingshuttle.learn.BuildRestAPIs.controller;

import com.codingshuttle.learn.BuildRestAPIs.dto.StudentDto;
import com.codingshuttle.learn.BuildRestAPIs.entity.Student;
import com.codingshuttle.learn.BuildRestAPIs.repository.StudentRepository;
import com.codingshuttle.learn.BuildRestAPIs.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController // bean creation and http request handling via @RestController annotation
public class StudentController {

    // return a dummy value
    @GetMapping("/student")
    public StudentDto getStudent(){
        StudentDto obj = new  StudentDto(21951589,"Nikhil", 19, "nikhil123@gmail.com");
        return obj;
    }

    // communication directly with Repository
    //@Autowired // I can either use field dependency injection or constructor dependency injection for bean creation
//    private final StudentRepository studentrepo;
//
//    // constructor dependency injection such that controller class is dependent on studentrepository class to go and fetch the data (dbms operation)
//    public StudentController(StudentRepository studentrepo){
//        this.studentrepo = studentrepo;
//    }
//
//    // get all Students
//    @GetMapping("/getAll")
//    public List<Student>  getAllStudents(){
//        return studentrepo.findAll();// equivalent to select * from student entity;
//    }

    // actually controller directly works with dto and never with repository

    // Communicate with the Service
    // Interface implementation of object = and bean gets created of that class automatically

    private final StudentService studentserv;

    // The controller is depending on StudentService - for the dto
    // dependency injection via constructor - bean creation
    public StudentController(StudentService studentserv){
        this.studentserv = studentserv;
    }

    @GetMapping("/students")
    public List<StudentDto> getAllStudents(){
        return studentserv.getAllStudents();
    }
    // @PathVariable("sid") Long othervar
    @GetMapping("/students/id/{sid}") // sid is a path variable
    public StudentDto getStudentById(@PathVariable Long sid){
        // return a dto object of the sid
        return studentserv.getStudentById(sid);
    }

    // RequestBody converts the json into a java object
    @PostMapping("/students/create") // post body
    public boolean createStudentEntry(@RequestBody Student givenStudent){
        return studentserv.createStudentEntry(givenStudent);
    }

}
