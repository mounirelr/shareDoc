package com.doc.librarydoc.mapper;

import com.doc.librarydoc.dto.RegisterUserDto;

import com.doc.librarydoc.dto.UserDTO;
import com.doc.librarydoc.entities.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {


    User toUser(RegisterUserDto registerUserDto);

    UserDTO toUserDTO(User user);



}
