package com.lms.controller;

import com.lms.dto.EnrollmentRequestDto;
import com.lms.dto.EnrollmentUpdateRequestDto;
import com.lms.dto.SuccessResponse;
import com.lms.entity.Course;
import com.lms.entity.Enrollment;
import com.lms.entity.User;
import com.lms.service.EnrollmentService;
import com.sun.net.httpserver.Authenticator;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/enrollment")
@EnableMethodSecurity
@RequiredArgsConstructor
@CrossOrigin(origins = {"http://localhost:5173", "http://lms-frontend", "http://lms-frontend:80"})
public class EnrollmentController {
    private final EnrollmentService enrollmentService;

    @PostMapping("/enroll")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<SuccessResponse<Enrollment>> enrollUserToCourse(@Valid @RequestBody EnrollmentRequestDto dto) {
        Enrollment enrollment=enrollmentService.enrollUserToCourse(dto.getUserId(),dto.getCourseId());
        return new ResponseEntity<>(new SuccessResponse<Enrollment>(HttpStatus.OK.value(),"User enrolled to the course successfully!... from success response",enrollment), HttpStatus.OK);
    }

    @PutMapping("/updateEnrollmentStatus")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<SuccessResponse<Enrollment>> updateEnrollmentStatus(@RequestBody EnrollmentUpdateRequestDto dto) {

        Enrollment enrollment=enrollmentService.updateEnrollmentStatus(dto.getEnrollmentId(), dto.getAction(), dto.getReason());

        String message = "approve".equalsIgnoreCase(dto.getAction()) ? "Enrollment Approved" : "Enrollment Rejected";
        return new ResponseEntity<>(
                new SuccessResponse<>(HttpStatus.OK.value(), message,enrollment),
                HttpStatus.OK
        );
    }

    @GetMapping("/isEnrolled")
    public ResponseEntity<SuccessResponse<Boolean>> isUserAlreadyEnrolled(@RequestParam Long userId, @RequestParam int courseId) {
        boolean isEnrolled=enrollmentService.isUserAlreadyEnrolled(userId, courseId);
        return new ResponseEntity<>(new SuccessResponse<Boolean>(HttpStatus.OK.value(),"Checked successfully!...from success response",isEnrolled),HttpStatus.OK);
    }

    @GetMapping("/course/{courseId}/users")
    public ResponseEntity<SuccessResponse<List<User>>> getEnrolledUsers(@PathVariable int courseId){
        List<Enrollment> enrollments = enrollmentService.getEnrolledUsers(courseId);

        // Filter only approved enrollments and map to users
        List<User> users = enrollments.stream()
                .filter(e -> e.getStatus() == Enrollment.Status.APPROVED)
                .map(Enrollment::getUser)
                .toList();
        return new ResponseEntity<>(new SuccessResponse<>(HttpStatus.OK.value(), "Fetched successFully!... from success response",users),HttpStatus.OK);
    }

    @GetMapping("/user/{userId}/courses")
    public ResponseEntity<SuccessResponse<List<Enrollment>>> getEnrolledCourses(@PathVariable Long userId){
        List<Enrollment> enrollments=enrollmentService.getEnrolledCourses(userId);
        return new ResponseEntity<>(new SuccessResponse<>(HttpStatus.OK.value(), "Fetched successfully!...from success response",enrollments),HttpStatus.OK);
    }

    @GetMapping("/allPending")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<SuccessResponse<List<Enrollment>>> getAllPendingEnrollments() {
        List<Enrollment> pendingEnrollments = enrollmentService.getAllPendingEnrollments();
        return new ResponseEntity<>(
                new SuccessResponse<>(HttpStatus.OK.value(), "Fetched pending enrollments successfully!", pendingEnrollments),
                HttpStatus.OK
        );
    }

    @GetMapping("/user/{userId}/pending")
    public ResponseEntity<SuccessResponse<List<Enrollment>>> getPendingEnrollmentsByUser(@PathVariable Long userId){
        List<Enrollment> list=enrollmentService.getPendingEnrollments(userId);
        return new ResponseEntity<>(new SuccessResponse<>(HttpStatus.OK.value(),"User pending enrollments fetched successfully!...,from success response",list),HttpStatus.OK);
    }

    @GetMapping("/user/{userId}/approved-courses")
    public ResponseEntity<SuccessResponse<List<Enrollment>>> getApprovedCourses(@PathVariable Long userId){
        List<Enrollment> enrollments = enrollmentService.getApprovedEnrollments(userId);
        return new ResponseEntity<>(
                new SuccessResponse<>(HttpStatus.OK.value(), "Fetched approved courses successfully", enrollments),
                HttpStatus.OK
        );
    }

    @DeleteMapping("/deleteById/{enrollmentId}")
    public ResponseEntity<SuccessResponse<String>> deleteEnrollment(@PathVariable Long enrollmentId){
        enrollmentService.deleteEnrollment(enrollmentId);
        return new ResponseEntity<>(new SuccessResponse<>(HttpStatus.OK.value(), "Enrollment deleted successfully!.. from success response","Enrollment deleted with id: "+enrollmentId),HttpStatus.OK);
    }
}
