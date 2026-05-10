package com.shrikant.student_management_system.controller;

import com.shrikant.student_management_system.dto.EnrollmentRequestDTO;
import com.shrikant.student_management_system.dto.EnrollmentResponseDto;
import com.shrikant.student_management_system.model.Course;
import com.shrikant.student_management_system.model.User;
import com.shrikant.student_management_system.repo.UserRepo;
import com.shrikant.student_management_system.service.EnrollmentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class EnrollmentController {
    @Autowired
    EnrollmentService service;
    @PostMapping("/students/enrollCourse")
    public String enrollCourse(@Valid @RequestBody EnrollmentRequestDTO enrollment) {
        return service.enrollCourse(enrollment);
    }

    @DeleteMapping("/removeCourse")
    public String removeCourse(@Valid @RequestBody EnrollmentRequestDTO enrollment) {
        return service.removeCourse(enrollment);
    }

    @GetMapping("/AllActiveCourses/{sid}")
    public List<EnrollmentResponseDto> getAllActiveCourses(@Valid @PathVariable int sid) {
        return service.getAllActiveCourses(sid);
    }

}
