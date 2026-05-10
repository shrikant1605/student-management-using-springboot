package com.shrikant.student_management_system.dto;

import com.shrikant.student_management_system.model.Enrollment;
import lombok.Data;

@Data
public class EnrollmentResponseDto {
    int enrollment_id;
    int student_id;
    int course_id;
    String course_name;
    boolean isEnrolled;


}
