package com.example.test;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;

@RestController
public class Cafe {
    ArrayList<Coffee> list = new ArrayList<>();

    @GetMapping("/coffees")
    String[] getCoffees() {
        return list.stream().map((v) -> v.change()).toArray(String[]::new);
    }

    @PostMapping("/coffee")
    String postCoffee(@RequestBody Coffee coffee) {
        list.add(coffee);
        return "생성되었습니다";
    }

}
