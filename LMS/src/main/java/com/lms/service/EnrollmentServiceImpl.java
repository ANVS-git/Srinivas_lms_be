package com.lms.service;

import com.lms.entity.Course;
import com.lms.entity.Enrollment;
import com.lms.entity.User;
import com.lms.exceptions.CourseNotFoundException;
import com.lms.exceptions.EnrollmentNotFoundException;
import com.lms.exceptions.UserAlreadyEnrolledException;
import com.lms.exceptions.UserNotFoundException;
import com.lms.repository.CourseRepository;
import com.lms.repository.EnrollmentRepository;
import com.lms.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class EnrollmentServiceImpl implements EnrollmentService{
    private final UserRepository userRepository;
    private final CourseRepository courseRepository;
    private final EnrollmentRepository enrollmentRepository;
    private final NotificationService notificationService;

    @Override
    public Enrollment enrollUserToCourse(Long userId, int courseId) {
        Optional<User> userOptional=userRepository.findById(userId);
        Optional<Course> courseOptional=courseRepository.findById(courseId);
        if(userOptional.isEmpty()){
            throw new UserNotFoundException();
        }
        if(courseOptional.isEmpty()){
            throw new CourseNotFoundException();
        }

        Course course=courseOptional.get();
        User user=userOptional.get();

        if(enrollmentRepository.findByUserAndCourse(user,course).isPresent()){
            throw new UserAlreadyEnrolledException();
        }

        Enrollment enrollment=new Enrollment();
        enrollment.setCourse(course);
        enrollment.setUser(user);
        enrollment.setStatus(Enrollment.Status.PENDING);
        return enrollmentRepository.save(enrollment);
    }

    @Override
    public Enrollment updateEnrollmentStatus(Long enrollmentId, String action, String reason) {

        Optional<Enrollment> optional = enrollmentRepository.findById(enrollmentId);
        if (optional.isEmpty()) {
            throw new EnrollmentNotFoundException();
        }

        Enrollment enrollment = optional.get();

        if ("approve".equalsIgnoreCase(action)) {
            // APPROVE the enrollment
            enrollment.setStatus(Enrollment.Status.APPROVED);
            enrollment.setReason(null);
            enrollmentRepository.save(enrollment);

            // Send notification
            String message = "Your enrollment for the course " + enrollment.getCourse().getTitle() + " has been approved.";
            notificationService.sendNotification(enrollment.getUser().getId(), message);

            return enrollment;

        } else if ("reject".equalsIgnoreCase(action)) {
            // REJECT → Delete enrollment
            if (reason == null || reason.isBlank()) {
                reason = "No reason provided";
            }

            String message = "Your enrollment for the course " + enrollment.getCourse().getTitle() +
                    " has been rejected. Reason: " + reason;

            // Send notification BEFORE deletion
            notificationService.sendNotification(enrollment.getUser().getId(), message);

            // Delete enrollment from DB
            enrollmentRepository.delete(enrollment);

            return enrollment; // returning the deleted enrollment info if needed
        } else {
            throw new IllegalArgumentException("Action must be either 'approve' or 'reject'");
        }
    }

    @Override
    public boolean isUserAlreadyEnrolled(Long userId, int courseId) {
        Optional<User> userOptional=userRepository.findById(userId);
        Optional<Course> courseOptional=courseRepository.findById(courseId);
        if(userOptional.isEmpty() || courseOptional.isEmpty()){
            return false;
        }

        return enrollmentRepository.findByUserAndCourse(userOptional.get(),courseOptional.get()).isPresent();
    }

    @Override
    public List<Enrollment> getEnrolledUsers(int courseId) {
        Optional<Course> courseOptional=courseRepository.findById(courseId);
        if(courseOptional.isEmpty()){
            throw new CourseNotFoundException();
        }
        Course course=courseOptional.get();
        return enrollmentRepository.findUsersByCourse(course);
    }

    @Override
    public List<Enrollment> getEnrolledCourses(Long userId) {
        Optional<User> userOptional=userRepository.findById(userId);
        if(userOptional.isEmpty()){
            throw new UserNotFoundException();
        }
        User user=userOptional.get();
        return enrollmentRepository.findByUser(user);
    }

    @Override
    public List<Enrollment> getAllPendingEnrollments() {
        return enrollmentRepository.findByStatus(Enrollment.Status.PENDING);
    }

    @Override
    public List<Enrollment> getPendingEnrollments(Long userId) {
        return getEnrolledCourses(userId).stream()
                .filter(e->"PENDING".equalsIgnoreCase(String.valueOf(e.getStatus())))
                .toList();
    }

    @Override
    public List<Enrollment> getApprovedEnrollments(Long userId) {
        return getEnrolledCourses(userId)
                .stream()
                .filter(e -> "APPROVED".equalsIgnoreCase(String.valueOf(e.getStatus())))
                .toList();
    }

    @Override
    public void deleteEnrollment(Long enrollmentId) {
        Optional<Enrollment> optional=enrollmentRepository.findById(enrollmentId);
        if(optional.isEmpty()){
            throw new EnrollmentNotFoundException();
        }
        enrollmentRepository.deleteById(enrollmentId);
    }
}
