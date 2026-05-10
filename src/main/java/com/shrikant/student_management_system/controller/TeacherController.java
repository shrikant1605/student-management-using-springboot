package com.shrikant.student_management_system.controller;

import com.shrikant.student_management_system.dto.CourseRequestDto;
import com.shrikant.student_management_system.dto.CourseResponseDto;
import com.shrikant.student_management_system.dto.StudentCourseDetails;
import com.shrikant.student_management_system.model.Course;
import com.shrikant.student_management_system.repo.CourseRepo;
import com.shrikant.student_management_system.service.TeacherService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/teacher")
public class TeacherController {
    @Autowired
    TeacherService service;

    @PostMapping("/addCourse")
    public String addCourse(@Valid @RequestBody CourseRequestDto course) {
        return service.addCourse(course);
    }

    @PutMapping("/updateCourse")
    public String updateCourse(@Valid @RequestBody CourseRequestDto course) {
        return service.updateCourse(course);
    }

    @DeleteMapping("/deleteCourse/{id}")
    public String deleteCourse(@Valid @PathVariable int id) {
        return service.deleteCourse(id);
    }

    @GetMapping("/findCourseByCourseCode/{courseCode}")
    public CourseResponseDto findCourseByCourseCode(@Valid @PathVariable long courseCode) {
        return service.findCourseByCode(courseCode);
    }

    @GetMapping("/findCourseByName/{name}")
    public CourseResponseDto findCourseByName(@Valid @PathVariable String name) {
        return service.findCourseByName(name);
    }

    @GetMapping("/AllStudentsEnrollToCourse/{courseCode}")
    public List<StudentCourseDetails> getEnrolledInfo(@Valid @PathVariable long courseCode) {
        return service.getEnrolledInfo(courseCode);
    }


}
