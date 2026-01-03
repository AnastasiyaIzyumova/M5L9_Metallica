package org.example.controller;

import lombok.AllArgsConstructor;
import org.example.entity.User;
import org.example.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Controller
@RequestMapping("/users") // localhost:8080/users
@AllArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/") // HTTP:GET localhost:8080/users/
    public ModelAndView showAllUsers(ModelAndView modelAndView) {

        System.out.println("Я ПОПАЛ В НУЖНЫЙ МЕТОД");

        List<User> userList = userService.findAll();

       // userService.findById(100L).get();

        modelAndView.addObject("users", userList);
        modelAndView.setViewName("userpage");

        return modelAndView;
    }

    @GetMapping("/{id}") // -> GET localhost:8080/users/4
    public ModelAndView showOneUserAndUsers(ModelAndView modelAndView, @PathVariable Long id){

        Optional<User> optionalUserById = userService.findById(id);
        User user = optionalUserById.get(); // !!! СПЕЦИАЛЬНО В ЭТОЙ ТОЧКЕ

        if (optionalUserById.isPresent()){
            modelAndView.addObject("user", user);
            modelAndView.addObject("users", userService.findAll());
        }

        modelAndView.setViewName("userpage");
        return modelAndView;
    }

//    @PostMapping("/{id}") // -> POST localhost:8080/users/1
//    public ModelAndView updateOrDelete(ModelAndView modelAndView, User user, @RequestParam(required = false) String deleteUser){
//
//        // ДОПИСАТЬ РЕАЛИЗАЦИЮ
//        modelAndView.setViewName("userpage");

//        // UPDATE
//        else {
//            userService.update(user);
//            return modelAndView; // ???
//        }
//    }
}
