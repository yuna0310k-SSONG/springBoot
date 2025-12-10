package com.example.test;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;

@RestController
public class School {
    ArrayList<Student>list = new ArrayList<>();

    @GetMapping("/students")
    String [] getStudents(){
        return list.stream().map((v)->v.change()).toArray(String[]::new);
    }

    @PostMapping("/students")
    String postStudents(@RequestBody Student student) {
        list.add(student);
        return "생성되었습니다";
    }

}

