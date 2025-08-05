package com.example.DockerDbms;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class StudentController {
    @Autowired
    private studentRepo repo;
    

    @GetMapping("/getStudents")
    public List<Student> getStudent(){
        return  List.of(new Student(1,"anas",2),
        new Student(2,"kapil",3),
                new Student(4,"name",3)
        );
    }
}
