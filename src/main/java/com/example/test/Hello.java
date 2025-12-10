package com.example.test;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class Hello {
    @GetMapping("/abc")
    String abc (){
        return "abc";
    }
    @GetMapping("/icecream")
    String iceCream (Model model){
        model.addAttribute("flavor","초코민또");
        return "icecream";
    }
}
