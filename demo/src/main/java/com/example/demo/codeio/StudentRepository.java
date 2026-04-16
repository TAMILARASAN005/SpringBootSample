package com.example.demo.codeio;

import org.springframework.stereotype.Component;

@Component
public class StudentRepository {
    public String getFullWord(String firstName,String lastName){
        return "My Full Name is "+firstName+" "+lastName;
    }
}
