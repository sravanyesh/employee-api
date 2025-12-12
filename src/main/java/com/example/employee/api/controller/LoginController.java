package com.example.employee.api.controller;

import com.example.employee.api.config.MyUserDetailsService;
import com.example.employee.api.dto.JwtResponse;
import com.example.employee.api.dto.LoginDto;
import com.example.employee.api.service.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LoginController {
    @Autowired
    MyUserDetailsService userDetailsService;
    @Autowired
    AuthenticationManager authenticationManager;
    @Autowired
    JwtService jwtService;
    @PostMapping("/auth/login")
    public ResponseEntity<Object> login(@RequestBody LoginDto dto){
        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(dto.getUsername(),dto.getPassword()));
        if(authentication.isAuthenticated()){
            UserDetails userDetails = userDetailsService.loadUserByUsername(dto.getUsername());
            String jwt = jwtService.generateToken(userDetails);
            return ResponseEntity.ok(new JwtResponse(jwt,200));
        }
        throw new BadCredentialsException("In valid details");
    }

}
