package com.example.demo.codeio;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLOutput;

@RestController
@RequestMapping("/api/sample")
public class StudentController {
    @Autowired
    private Studentservice service;
    @Autowired
    private StudentRepository studentRepository;

    @PostMapping("/fetch")

    public String Word(@RequestBody Student stu ){
        //System.out.println();
        System.out.println("this is initial Stage"+studentRepository.getFullWord("tamilarasan","Srinivasan"));
        return  "Name:"+stu.getName()+"\n"+"Age:"+stu.getAge()+"\n"+"Email:"+stu.getEmail();
    }
}
