package org.example.controller;

import org.example.entity.User;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;

@Controller
public class HomePageController {

    @RequestMapping(method = RequestMethod.GET, value = "/") // HTTP:GET localhost:8080/
    public String getHomePage() {
        return "redirect:/users/"; //localhost:8080/users/
    }
}
