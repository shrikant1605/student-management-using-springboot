package com.shrikant.student_management_system.dto;

import lombok.Data;

@Data
public class StudentCourseDetails {
    long courseCode;
    String courseName;
    int studentId;
    String studentName;
}
