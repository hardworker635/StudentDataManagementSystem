package com.codingshuttle.learn.BuildRestAPIs.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.codingshuttle.learn.BuildRestAPIs.entity.Student;
import org.springframework.stereotype.Repository;

// JpaRepository Interface provides all the methods for creation, insert, delete, select statements
// these methods are implemented by spring
// JpaRepository<Entity,Datatype of primary  key>
// @Id - primary key

@Repository // this is responsible for bean creation
public interface StudentRepository extends JpaRepository<Student, Long> {
}
