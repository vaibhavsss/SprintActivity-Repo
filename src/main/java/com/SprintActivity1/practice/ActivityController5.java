package com.SprintActivity1.practice;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ActivityController5 {
    @GetMapping("/task5")
    public String sprintActivity5(){
        return "Hey!! this is Vaibhav.";
    }
}
