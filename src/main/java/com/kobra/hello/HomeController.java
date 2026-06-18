package com.kobra.hello;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("mensagem", "Olá, Spring Boot + Thymeleaf!");
        return "index"; // resolve para templates/index.html
    }
}
