package com.shrikant.student_management_system.service;

import com.shrikant.student_management_system.dto.EnrollmentRequestDTO;
import com.shrikant.student_management_system.dto.EnrollmentResponseDto;
import com.shrikant.student_management_system.exception.ResourceNotFoundException;
import com.shrikant.student_management_system.model.Course;
import com.shrikant.student_management_system.model.Enrollment;
import com.shrikant.student_management_system.model.User;
import com.shrikant.student_management_system.repo.CourseRepo;
import com.shrikant.student_management_system.repo.EnrollmentRepo;
import com.shrikant.student_management_system.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.shrikant.student_management_system.dto.MakeEnrollmentResponseDto;

import java.util.ArrayList;
import java.util.List;
import org.springframework.security.core.context.SecurityContextHolder;

@Service
public class EnrollmentService {
    @Autowired
    MakeEnrollmentResponseDto makeEnrollmentResponseDto;
    @Autowired
    UserRepo repo;

    @Autowired
    CourseRepo courseRepo;

    @Autowired
    EnrollmentRepo enrollmentRepo;

    public String enrollCourse(EnrollmentRequestDTO enrollment) {
        User user = repo.findById(enrollment.getSid()).orElseThrow(()->new ResourceNotFoundException("Student Not Found"));
        String currentUsername = SecurityContextHolder.getContext().getAuthentication().getName();
        if(!user.getUsername().equals(currentUsername) && !currentUsername.equals("admin")) {
            return "Unauthorized to perform this action";
        }
        Course course = courseRepo.findById(enrollment.getCid()).orElseThrow(()->new ResourceNotFoundException("Course Not found"));

        if(enrollmentRepo.existsByStudentAndCourse(user, course)) {
            Enrollment newEnrollment = enrollmentRepo.findByStudentAndCourse(user, course);
            if (newEnrollment.isEnrolled()) {
                return "Already Enrolled";
            } else {
                newEnrollment.setEnrolled(true);
                enrollmentRepo.save(newEnrollment);
                return "Enrolled";
            }
        }

        Enrollment newEnrollment = new Enrollment();
        newEnrollment.setStudent(user);
        newEnrollment.setCourse(course);
        newEnrollment.setEnrolled(true);
        enrollmentRepo.save(newEnrollment);
        return "Course added successfully";
    }

    public String removeCourse(EnrollmentRequestDTO enrollment) {
        User user = repo.findById(enrollment.getSid()).orElseThrow(()->new ResourceNotFoundException("Student Not Found"));
        String currentUsername = SecurityContextHolder.getContext().getAuthentication().getName();
        if(!user.getUsername().equals(currentUsername) && !currentUsername.equals("admin")) {
            return "Unauthorized to perform this action";
        }
        Course course = courseRepo.findById(enrollment.getCid()).orElseThrow(()->new ResourceNotFoundException("Course Not found"));

        if(enrollmentRepo.existsByStudentAndCourse(user, course)) {
            Enrollment newEnrollment = enrollmentRepo.findByStudentAndCourse(user, course);
            newEnrollment.setEnrolled(false);
            enrollmentRepo.save(newEnrollment);
            return "Course removed successfully";
        }
        return "No Enrollement Found";
    }


    public List<EnrollmentResponseDto> getAllActiveCourses(int sid) {
        User user =  repo.findById(sid).orElseThrow(()->new RuntimeException("Student Not Found"));
        String currentUsername = SecurityContextHolder.getContext().getAuthentication().getName();
        if(!user.getUsername().equals(currentUsername) && !currentUsername.equals("admin")) {
            throw new RuntimeException("Unauthorized to perform this action");
        }
        List<Enrollment> allEnrollments = enrollmentRepo.findByStudent(user);
        List<EnrollmentResponseDto> dtos = new ArrayList<>();
        for(Enrollment enrollment:allEnrollments) {
            if(enrollment.isEnrolled()) {
//                EnrollmentResponseDto dto = new EnrollmentResponseDto();
//                dto.setEnrollment_id(enrollment.getId());
//                dto.setStudent_id(enrollment.getStudent().getId());
//                dto.setCourse_id(enrollment.getCourse().getId());
//                dto.setCourse_name(enrollment.getCourse().getCourseName());
//                dtos.add(dto);
                dtos.add(makeEnrollmentResponseDto.MakeRequestDTO(enrollment));
            }
        }
        return dtos;

    }

    public List<EnrollmentResponseDto> getAllEnrolledCourses(int sid) {
        User user =  repo.findById(sid).orElseThrow(()->new RuntimeException("Student Not Found"));
        String currentUsername = SecurityContextHolder.getContext().getAuthentication().getName();
        if(!user.getUsername().equals(currentUsername) && !currentUsername.equals("admin")) {
            throw new RuntimeException("Unauthorized to perform this action");
        }
        List<Enrollment> allEnrollments = enrollmentRepo.findByStudent(user);
        List<EnrollmentResponseDto> dtos = new ArrayList<>();
        for(Enrollment enrollment:allEnrollments) {
//            EnrollmentResponseDto dto = new EnrollmentResponseDto();
//            dto.setEnrollment_id(enrollment.getId());
//            dto.setStudent_id(enrollment.getStudent().getId());
//            dto.setCourse_id(enrollment.getCourse().getId());
//            dto.setCourse_name(enrollment.getCourse().getCourseName());
//            dtos.add(dto);
            dtos.add(makeEnrollmentResponseDto.MakeRequestDTO(enrollment));
        }
        return dtos;

    }
}

