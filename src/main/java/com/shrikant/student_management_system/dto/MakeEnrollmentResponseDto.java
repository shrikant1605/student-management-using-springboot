package com.shrikant.student_management_system.dto;

import com.shrikant.student_management_system.model.Enrollment;
import com.shrikant.student_management_system.dto.EnrollmentResponseDto;
import lombok.Data;
import org.springframework.stereotype.Component;

@Component
public class MakeEnrollmentResponseDto {
    public EnrollmentResponseDto MakeRequestDTO(Enrollment enrollment){
        EnrollmentResponseDto dto  = new EnrollmentResponseDto();
        dto.setEnrollment_id(enrollment.getId());
        dto.setStudent_id(enrollment.getStudent().getId());
        dto.setCourse_id(enrollment.getCourse().getId());
        dto.setCourse_name(enrollment.getCourse().getCourseName());
        dto.setEnrolled(enrollment.isEnrolled());
        return dto;
    }
}
