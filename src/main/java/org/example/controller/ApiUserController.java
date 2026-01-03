package org.example.controller;

import lombok.AllArgsConstructor;
import org.example.entity.User;
import org.example.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/api/v1/users/*")
@AllArgsConstructor
public class ApiUserController {

   private final UserService userService;

    @GetMapping("/{id}") // localhost:8080/api/v1/users/1
    public String giveMeJson(Model model, @PathVariable Long id){
        User user = userService.findById(id).orElseThrow();

        model.addAttribute("UserId", user.getId());
        model.addAttribute("UserLogin", user.getLogin());
        model.addAttribute("UserPassword", user.getPassword());

        return "jsonMapper";

    }

}
