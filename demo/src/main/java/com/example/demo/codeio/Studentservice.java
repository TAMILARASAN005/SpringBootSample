package com.example.demo.codeio;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class Studentservice {
    @Autowired
    private StudentRepository repo;
     public String getWord(String name1,String name2){
        return repo.getFullWord(name1,name2);
     }
}
