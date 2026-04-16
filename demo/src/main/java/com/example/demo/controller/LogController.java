package com.example.demo.controller;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/find")
public class LogController {
    private static  final Logger log= LoggerFactory.getLogger(LogController.class);
    public String hello(){
log.info("this executed successfully");
return "welcome tamilarasan";
    }
}
