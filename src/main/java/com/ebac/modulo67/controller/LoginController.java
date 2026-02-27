package com.ebac.modulo67.controller;

import com.ebac.modulo67.service.LoginService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LoginController {

    private final LoginService loginService;

    public LoginController(LoginService loginService) {
        this.loginService = loginService;
    }

    @GetMapping("/login")
    public String loginForm() {
        return "login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password,
                        Model model) {

        boolean valido = loginService.validarLogin(username, password);

        if (!valido) {
            model.addAttribute("error", "Usuario o contraseña incorrectos");
            return "login";
        }

        return "redirect:/usuarios";
    }
}
