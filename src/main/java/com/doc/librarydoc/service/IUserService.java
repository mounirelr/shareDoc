package com.doc.librarydoc.service;

import com.doc.librarydoc.dto.LoginDto;
import com.doc.librarydoc.dto.RegisterUserDto;
import com.doc.librarydoc.dto.UserDTO;
import com.doc.librarydoc.entities.User;


public interface IUserService {

    User registerUser(RegisterUserDto registerUserDto);
    public String login(LoginDto loginDto);
    public UserDTO getUserById(Long id);
    public User getConnectedUser();
}
