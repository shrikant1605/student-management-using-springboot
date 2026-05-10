package com.shrikant.student_management_system.dto;

import lombok.Data;

@Data
public class UserResponseDto {
    private int id;
    private String username;
    private String role;
}
