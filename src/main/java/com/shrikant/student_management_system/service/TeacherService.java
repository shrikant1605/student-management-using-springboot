package com.shrikant.student_management_system.service;

import com.shrikant.student_management_system.dto.CourseRequestDto;
import com.shrikant.student_management_system.dto.CourseResponseDto;
import com.shrikant.student_management_system.dto.StudentCourseDetails;
import com.shrikant.student_management_system.exception.ResourceNotFoundException;
import com.shrikant.student_management_system.model.Course;
import com.shrikant.student_management_system.model.User;
import com.shrikant.student_management_system.repo.CourseRepo;
import com.shrikant.student_management_system.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class TeacherService {
    @Autowired
    CourseRepo repo;
    @Autowired
    UserRepo userRepo;

    public String addCourse(CourseRequestDto coursedto){
        if(repo.existsByCourseCode(coursedto.getCourseCode()))
            return "Course already Exists";

        User teacher = userRepo.findById(coursedto.getTeacherId()).orElseThrow(()->new ResourceNotFoundException("Teacher Not Found"));
        if(!"TEACHER".equals(teacher.getRole()))
                return "Only Teacher Can Add Course";
        Course course = new Course();
        course.setCourseCode(coursedto.getCourseCode());
        course.setCourseName(coursedto.getCourseName());
        course.setCourseCredit(coursedto.getCourseCredit());
        course.setCourseDescription(coursedto.getCourseDescription());
        course.setTeacher(teacher);
        repo.save(course);
        return "Course Added";
    }

    public String updateCourse(CourseRequestDto coursedto) {
        Course course = repo.findByCourseCode(coursedto.getCourseCode()).orElseThrow(()->new ResourceNotFoundException("No course Found"));
        course.setCourseCode(coursedto.getCourseCode());
        course.setCourseName(coursedto.getCourseName());
        course.setCourseCredit(coursedto.getCourseCredit());
        course.setCourseDescription(coursedto.getCourseDescription());
        repo.save(course);
        return "Course Updated Successfully";
    }

    public String deleteCourse(int id) {
        Course course = repo.findById(id).orElseThrow(()->new ResourceNotFoundException("No course Found"));
        repo.delete(course);
        return "Deleted Course Successfully";
    }

    public CourseResponseDto findCourseByCode(Long courseCode){
        Course course = repo.findByCourseCode(courseCode).orElseThrow(()->new ResourceNotFoundException("No course Found"));
        CourseResponseDto dto = new CourseResponseDto();
        dto.setCourseCode(course.getCourseCode());
        dto.setCourseName(course.getCourseName());
        dto.setCourseCredit(course.getCourseCredit());
        dto.setCourseDescription(course.getCourseDescription());
        dto.setTeacherId(course.getTeacher().getId());
        return dto;
    }

    public CourseResponseDto findCourseByName(String courseName){
        Course course = repo.findByCourseName(courseName).orElseThrow(()->new ResourceNotFoundException("No course Found"));
        CourseResponseDto dto = new CourseResponseDto();
        dto.setCourseCode(course.getCourseCode());
        dto.setCourseName(course.getCourseName());
        dto.setCourseCredit(course.getCourseCredit());
        dto.setCourseDescription(course.getCourseDescription());
        dto.setTeacherId(course.getTeacher().getId());
        return dto;
    }

    public List<StudentCourseDetails> getEnrolledInfo(long courseCode){
        Course course = repo.findByCourseCode(courseCode).orElseThrow(()->new ResourceNotFoundException("No course Found"));
        List<StudentCourseDetails> studentCourseDetails = new ArrayList<>();
        for(int i=0;i<course.getEnrollments().size();i++) {
            if(course.getEnrollments().get(i).isEnrolled()){
            StudentCourseDetails dto = new StudentCourseDetails();
            dto.setCourseCode(course.getCourseCode());
            dto.setCourseName(course.getCourseName());
            dto.setStudentId(course.getEnrollments().get(i).getStudent().getId());
            studentCourseDetails.add(dto);
            }
        }
        return studentCourseDetails;
    }

}
