package com.doc.librarydoc.mapper;

import com.doc.librarydoc.dto.RegisterUserDto;
import com.doc.librarydoc.dto.UserDTO;
import com.doc.librarydoc.entities.User;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-09-27T21:06:22+0100",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 23.0.2 (Oracle Corporation)"
)
@Component
public class UserMapperImpl implements UserMapper {

    @Override
    public User toUser(RegisterUserDto registerUserDto) {
        if ( registerUserDto == null ) {
            return null;
        }

        User user = new User();

        user.setFirstName( registerUserDto.getFirstName() );
        user.setLastName( registerUserDto.getLastName() );
        user.setEmail( registerUserDto.getEmail() );
        user.setPassword( registerUserDto.getPassword() );
        user.setRole( registerUserDto.getRole() );

        return user;
    }

    @Override
    public UserDTO toUserDTO(User user) {
        if ( user == null ) {
            return null;
        }

        UserDTO userDTO = new UserDTO();

        userDTO.setFirstName( user.getFirstName() );
        userDTO.setLastName( user.getLastName() );
        userDTO.setEmail( user.getEmail() );
        userDTO.setRole( user.getRole() );

        return userDTO;
    }
}
