package com.sanjeeban.StudentService.controllers;


import com.sanjeeban.StudentService.entities.Student;
import com.sanjeeban.StudentService.services.StudentCreationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentCreationController {

    private final StudentCreationService studentCreationService;

    @Autowired
    public StudentCreationController(StudentCreationService studentCreationService) {
        this.studentCreationService = studentCreationService;
    }


    @GetMapping(path = "/showStudents", produces = "application/json")
    public List<Student> showAllAdmins() {
        List<Student> response = new ArrayList<>();
        try{
            response = studentCreationService.getAllStudentsInfo();
        }catch (Exception e){
            e.printStackTrace();
        }

        return response;
    }

    @GetMapping(path="/helloStudent")
    public String helloStudent(){
        return "Hello I am a Student";
    }




}
