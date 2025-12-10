package com.example.test;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;

@RestController
public class Bye {

    @GetMapping("/bye")
    String bye() {
        return "bye";
    }

    @GetMapping("/bye1")
    String[] bye1() {
        return new String[]{"bye", "bye1", "bye2", "bye3"};
    }

    // 학생 [이름,나이]
    // "이영철 22","손정우 23", ...
//    @GetMapping("/students")
//    String[] students() {
//        ArrayList<Student> list = new ArrayList<>();
//        list.add(new Student("이영철", 23));
//        list.add(new Student("손정우", 25));
//        list.add(new Student("박신율", 24));
//        return list.stream().map((v) -> v.change()).toArray(String[]::new);
//    }


}

