package it.aulab.progetto_blog.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;



@Controller
@RequestMapping("/")
public class AuthController {

    @GetMapping("/login")
    public String login(Model viewModel) {

        viewModel.addAttribute("title", "Login");

        return "login"; // Retorna la vista de inicio de sesión
    }

}
