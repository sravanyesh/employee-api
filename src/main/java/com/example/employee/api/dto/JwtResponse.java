package com.example.employee.api.dto;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Getter@Setter@RequiredArgsConstructor@AllArgsConstructor
public class JwtResponse {
    String authToken;
    int status;
}
