package com.lms.repository;

import com.lms.entity.Course;
import com.lms.entity.Enrollment;
import com.lms.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EnrollmentRepository extends JpaRepository<Enrollment,Long> {
    Optional<Enrollment> findByUserAndCourse (User user, Course course);
    List<Enrollment> findByUser(User user);
    List<Enrollment> findByStatus(Enrollment.Status status);
    List<Enrollment> findUsersByCourse(Course course);
}
