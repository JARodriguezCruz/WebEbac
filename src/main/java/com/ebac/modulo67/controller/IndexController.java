package com.ebac.modulo67.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class IndexController {

    /** Redirige la raíz "/" a la página de login. */
    @GetMapping("/")
    public String home() {
        return "redirect:/login";
    }
}
