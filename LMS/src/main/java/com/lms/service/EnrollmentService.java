package com.lms.service;

import com.lms.entity.Course;
import com.lms.entity.Enrollment;
import com.lms.entity.User;

import java.util.List;

public interface EnrollmentService {
    Enrollment enrollUserToCourse(Long userId, int courseId);
    Enrollment updateEnrollmentStatus(Long enrollmentId, String action, String reason);
    boolean isUserAlreadyEnrolled(Long userId, int courseId);
    List<Enrollment> getEnrolledUsers(int courseId);
    List<Enrollment> getEnrolledCourses(Long userId);
    List<Enrollment> getAllPendingEnrollments();
    List<Enrollment> getPendingEnrollments(Long userId);
    List<Enrollment> getApprovedEnrollments(Long userId);
    void deleteEnrollment(Long EnrollmentId);


}
