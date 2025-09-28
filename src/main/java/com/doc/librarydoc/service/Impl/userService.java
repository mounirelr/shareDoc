package com.doc.librarydoc.service.Impl;

import com.doc.librarydoc.dto.LoginDto;
import com.doc.librarydoc.dto.RegisterUserDto;
import com.doc.librarydoc.dto.UserDTO;
import com.doc.librarydoc.entities.User;
import com.doc.librarydoc.mapper.UserMapper;
import com.doc.librarydoc.repository.userRepository;
import com.doc.librarydoc.security.JwtService;
import com.doc.librarydoc.service.IUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class userService implements IUserService {
    private  final userRepository userRepository;
    private final  UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final UserDetailsService userDetailsService;
    private  final AuthenticationManager authenticationManager;

@Autowired
    public userService(userRepository userRepository, UserMapper userMapper, PasswordEncoder passwordEncoder,
                       JwtService jwtService, UserDetailsService userDetailsService,AuthenticationManager authenticationManager) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.userDetailsService = userDetailsService;
        this.authenticationManager = authenticationManager;
    }
    @Override
    public User registerUser(RegisterUserDto registerUserDto) {
        if(registerUserDto.getFirstName().trim().isEmpty() || registerUserDto.getLastName().trim().isEmpty()
        || registerUserDto.getEmail().trim().isEmpty() || registerUserDto.getPassword().trim().isEmpty()){
         throw  new IllegalArgumentException("All fields are required");
        }

        if(userRepository.existsByEmail(registerUserDto.getEmail())){
            throw  new IllegalArgumentException("Email already exists");
        }
    User user = userMapper.toUser(registerUserDto);
        System.out.println(user);
        user.setPassword(passwordEncoder.encode(registerUserDto.getPassword()));
        return userRepository.save(user);
    }

    public String login(LoginDto loginDto) {
        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(loginDto.getEmail(), loginDto.getPassword())
            );


            UserDetails userDetails = (UserDetails) authentication.getPrincipal();
            return jwtService.generateToken(userDetails);

        } catch (BadCredentialsException e) {
            throw new UsernameNotFoundException("Username or password is incorrect");
        }
    }


    public UserDTO getUserById(Long id){
    User user = userRepository.findById(id).orElse(null);
    if(user == null){
        throw  new IllegalArgumentException("User not found");
    }
    return userMapper.toUserDTO(user);
    }

    public User getConnectedUser(){
    Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
    UserDetails userDetails = (UserDetails) authentication.getPrincipal();

    User user = userRepository.findByEmail(userDetails.getUsername()).orElse(null);
    return user;

    }


}
