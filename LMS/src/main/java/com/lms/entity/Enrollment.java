package com.lms.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "enrollments",
        uniqueConstraints = {@UniqueConstraint(columnNames = {"user_id", "course_id"})})
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Enrollment {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name="user_id")
    @JsonIgnoreProperties({
            "password",
            "enrollments",
            "role"
    })
    private User user;

    @ManyToOne
    @JoinColumn(name="course_id")
    @JsonIgnoreProperties({"enrollments", "subcategory"}) // prevent nested recursion
    private Course course;

    @Enumerated(EnumType.STRING)
    private Status status = Status.PENDING;

    private String reason;

    public enum Status {
        PENDING, APPROVED, REJECTED
    }

}
