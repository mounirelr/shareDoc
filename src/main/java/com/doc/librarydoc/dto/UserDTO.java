package com.doc.librarydoc.dto;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserDTO {


    private String firstName;

    private String lastName;

    private String email;

    private String role;
}
