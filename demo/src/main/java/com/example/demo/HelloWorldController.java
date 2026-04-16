package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value="/tamil/hello",method= RequestMethod.POST)

public class HelloWorldController {
//    @GetMapping("/fetch")
    String getHello(){
        return "hello Innoura";
    }

}
