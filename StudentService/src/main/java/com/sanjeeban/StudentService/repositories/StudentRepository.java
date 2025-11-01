package com.sanjeeban.StudentService.repositories;

import com.sanjeeban.StudentService.entities.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;


public interface StudentRepository extends JpaRepository<Student,Long> {

    @Query("SELECT T FROM Student T")
    public Optional<List<Student>> getAllStudents();
}
