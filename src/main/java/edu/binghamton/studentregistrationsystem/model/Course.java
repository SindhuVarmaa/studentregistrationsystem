package edu.binghamton.studentregistrationsystem.model;

import lombok.Builder;
import lombok.Getter;
import lombok.ToString;

@Getter
@Builder
@ToString
public class Course {
    private String deptCode;
    private int courseNumber;
    private String title;

    public Course(String deptCode, int courseNumber, String title) {
        this.deptCode = deptCode;
        this.courseNumber = courseNumber;
        this.title = title;
    }

    // Getters and setters
}
