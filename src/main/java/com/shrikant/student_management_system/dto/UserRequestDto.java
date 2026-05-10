package com.shrikant.student_management_system.dto;

import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UserRequestDto {
    private String username;
    @Size(min = 6, max = 20)
    private String password;
}
