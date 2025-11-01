package com.sanjeeban.StudentService.services;


import com.sanjeeban.StudentService.entities.Student;
import com.sanjeeban.StudentService.repositories.StudentRepository;
import org.springframework.stereotype.Service;


import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class StudentCreationService {

    private StudentRepository studentRepository;

    public StudentCreationService(StudentRepository studentRepository){
        this.studentRepository = studentRepository;
    }

    public List<Student> getAllStudentsInfo() {
        List<Student> response = new ArrayList<>();
        try{
            Optional<List<Student>> studentList = studentRepository.getAllStudents();
            if(studentList.isPresent()){
                for(Student student : studentList.get()){
                    response.add(student);
                }
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return response;
    }
}
