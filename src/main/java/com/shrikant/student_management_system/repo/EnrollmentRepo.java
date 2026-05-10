package com.shrikant.student_management_system.repo;

import com.shrikant.student_management_system.dto.EnrollmentResponseDto;
import com.shrikant.student_management_system.model.Course;
import com.shrikant.student_management_system.model.Enrollment;
import com.shrikant.student_management_system.model.User;
import org.springframework.data.jpa.repository.JpaRepository;


import java.util.List;

public interface EnrollmentRepo extends JpaRepository<Enrollment, Integer> {
    boolean existsByStudentAndCourse(User student, Course course);

    Enrollment findByStudentAndCourse(User user, Course course);

    List<Enrollment> findByStudent(User user);
}
