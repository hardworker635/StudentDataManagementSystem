package com.codingshuttle.learn.BuildRestAPIs.service.implementations;

import com.codingshuttle.learn.BuildRestAPIs.dto.StudentDto;
import com.codingshuttle.learn.BuildRestAPIs.entity.Student;
import com.codingshuttle.learn.BuildRestAPIs.repository.StudentRepository;
import com.codingshuttle.learn.BuildRestAPIs.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


// this is the default implementation of the student service
@RequiredArgsConstructor // this provides boilerplate code for the constructor dependency injection, all final objects created will undergo dependency injection by default
@Service // for bean creation
public class DefaultStudentService  implements StudentService {

    // dependency injection
    private final StudentRepository studentrepository;

    // dependency injection through constructor
//    public DefaultStudentService(StudentRepository studentrepository){
//        this.studentrepository = studentrepository;
//    }

    @Override
    public List<StudentDto> getAllStudents() {
        // communicate with repository to fetch data from db - through entity
        List<Student> allStudents = studentrepository.findAll();
        // find all is returning a List<T> data type

        // convert entity into data transfer object
        // Using for loop
        List<StudentDto> allStudentDto = new ArrayList<>();
        // You can't create an object of an interface

        // normal for loop
//        for(int i = 0; i < allStudents.size(); i++){
//
//            StudentDto obj = new StudentDto(allStudents.get(i).getStudentId(), allStudents.get(i).getStudentName(), allStudents.get(i).getAge(),allStudents.get(i).getEmail());
//            allStudentDto.add(obj);
//        }

        // for each loop
        for (Student i : allStudents) {

            StudentDto obj = new StudentDto(i.getStudentId(), i.getStudentName(), i.getAge(), i.getEmail());
            allStudentDto.add(obj);
        }
        return  allStudentDto;
        // converts entity to data transfer object





        // Using streams - a better approach
    }

    @Override
    public StudentDto getStudentById(Long sid) {

        // if null handles it well - no students found with the ID
        Optional<Student> reqStudent = studentrepository.findById(sid);
        // null pointer exception - handle

//        ModelMapper modelMapper = new ModelMapper();
        // avoids creation of additional objects
//
//        if(reqStudent.isPresent()){
//            StudentDto stdto = modelMapper.map(reqStudent, StudentDto.class);
//            return stdto;
//        }

        StudentDto std;
        if(reqStudent.isPresent()){
            Student s1  = reqStudent.get();
            std = new StudentDto(s1.getStudentId(),s1.getStudentName(),s1.getAge(), s1.getEmail());
            return std;
        }
        return null; // can I return null?

    }

    @Override
    public boolean createStudentEntry(Student givenStudent) {
        studentrepository.save(givenStudent);
        return true;
    }


}
