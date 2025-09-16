package com.doc.librarydoc.dto;

import lombok.*;

import java.util.Date;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class RegisterUserDto {

    private String firstName;
    private String lastName;
    private String email;
    private String password;
    private String role;

}

