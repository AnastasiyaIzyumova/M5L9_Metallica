package org.example;

import org.example.entity.User;
import org.example.service.UserService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import org.springframework.web.servlet.config.annotation.EnableWebMvc;

import java.util.List;
import java.util.Map;

@SpringBootApplication
@EnableWebMvc
public class AppMVC {
    public static void main(String[] args) {

        ConfigurableApplicationContext context = SpringApplication.run(AppMVC.class, args);

//        Map<String, String> env = System.getenv();
//        for (String envName : env.keySet()){
//            System.out.format("%s=%s%n",
//                    envName,
//                    env.get(envName));
//        }

        UserService userService = context.getBean(UserService.class);
        List<User> all = userService.findAll();
        for (User user : all) {
            System.out.println(user);
        }

    }
}
