package com.codingshuttle.learn.BuildRestAPIs.dto;

import lombok.*;


@Data // lombok dependencies - alternative to manual creation of getters and setters
@AllArgsConstructor // alternative to manual creation of constructor
@NoArgsConstructor // creates a no argument constructor
@Getter
@Setter
public class StudentDto {

    // encapsulation
    // lld for student
    private long studentId;
    private String studentName;
    private int age;
    private String email;


    // create a constructor - public
//    public StudentDto(long id, String name, int age, String email) {
//        this.studentId = id;
//        this.studentName = name;
//        this.age = age;
//        this.email = email;
//    }

    // empty constructor
//    public StudentDto() {
//
//    }
//
//    public long getStudentId() {
//        return studentId;
//    }
//
//    public void setStudentId(long studentId) {
//        this.studentId = studentId;
//    }
//
//    public String getStudentName() {
//        return studentName;
//    }
//
//    public void setStudentName(String studentName) {
//        this.studentName = studentName;
//    }
//
//    public int getAge() {
//        return age;
//    }
//
//    public void setAge(int age) {
//        this.age = age;
//    }
//
//    public String getEmail() {
//        return email;
//    }
//
//    public void setEmail(String email) {
//        this.email = email;
//    }


}
