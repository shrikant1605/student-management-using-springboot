package com.shrikant.student_management_system.repo;
import java.util.Optional;
import com.shrikant.student_management_system.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepo extends JpaRepository<Course, Integer> {
    boolean existsByCourseCode(Long courseCode);

    Optional<Course> findByCourseCode(Long courseCode);

    Optional<Course> findByCourseName(String courseName);
}
