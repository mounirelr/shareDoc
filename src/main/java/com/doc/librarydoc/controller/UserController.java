package com.doc.librarydoc.controller;

import com.doc.librarydoc.dto.LoginDto;
import com.doc.librarydoc.dto.RegisterUserDto;
import com.doc.librarydoc.dto.UserDTO;
import com.doc.librarydoc.entities.User;
import com.doc.librarydoc.service.IUserService;

import io.swagger.v3.oas.annotations.Operation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/user")
public class UserController {
    private final IUserService userService;
@Autowired
    public UserController(IUserService userService) {
        this.userService = userService;
    }
    @Operation(method = "POST", description = "Register User and return  user")
    @PostMapping(value = "/register")
    public ResponseEntity<User> registerUser(@RequestBody RegisterUserDto registerUserDto) {

        return new ResponseEntity<>(userService.registerUser(registerUserDto),HttpStatus.OK);

    }
    @Operation(method = "POST", description = "Authenticate user and return JWT")
    @PostMapping(value = "/login",produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity< Map<String, String>> login(@RequestBody LoginDto loginDto)  throws UsernameNotFoundException {

        String token = userService.login(loginDto);
        Map<String, String> response = new HashMap<>();
        response.put("token", token);
        return new ResponseEntity<>(response, HttpStatus.OK);



    }
    @Operation(method = "GET" , description = "get profil user")
    @GetMapping(value = "/{id}")
    public ResponseEntity<?> getUserById(@PathVariable Long id) throws UsernameNotFoundException {

    try {
        return new ResponseEntity<>(userService.getUserById(id),HttpStatus.OK);
    } catch (Exception e) {
       return  ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(e.getMessage());
    }
    }
}
