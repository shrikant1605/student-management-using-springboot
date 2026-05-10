package com.shrikant.student_management_system.dto;

import lombok.Data;

@Data
public class CourseResponseDto {
    private int id;
    private String courseName;
    private Long courseCode;
    private String courseDescription;
    private String courseCredit;
    private int teacherId;
}
