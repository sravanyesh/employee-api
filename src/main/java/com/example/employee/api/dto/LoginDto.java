package com.example.employee.api.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Getter@Setter@AllArgsConstructor@RequiredArgsConstructor
public class LoginDto {
    String username;
    String password;
}
