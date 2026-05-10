package com.shrikant.student_management_system.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class CourseRequestDto {
    @NotBlank
    private String courseName;

    @NotBlank
    @Positive
    private Long courseCode;
    @NotBlank
    private String courseDescription;
    @NotBlank
    private String courseCredit;
    @NotBlank
    int teacherId;

}
