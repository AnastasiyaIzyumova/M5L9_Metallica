package org.example.controller;

import lombok.AllArgsConstructor;
import org.example.entity.SampleDto;
import org.example.entity.User;
import org.example.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.List;

@RestController
@RequestMapping("/rest/v1/users")
@AllArgsConstructor
public class RestUserController {

    private final UserService userService;

    @GetMapping("/") // localhost:8080/rest/v1/users/
    public ResponseEntity<List<?>> giveMeJson() {

        List<User> all = userService.findAll();

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(all);
    }

    @GetMapping("/{id}") // localhost:8080/rest/v1/users/1
    public ResponseEntity<User> giveMeJson(@PathVariable Long id) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(userService.findById(id).orElseThrow());
    }
}
