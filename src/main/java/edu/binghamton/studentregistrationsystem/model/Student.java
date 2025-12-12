package edu.binghamton.studentregistrationsystem.model;


import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;
import org.springframework.stereotype.Service;

@Getter
@Builder
@ToString
public class Student {
    private String id;
    private String firstName;
    private String lastName;
    private String studentLevel;
    private double gpa;
    private String email;
    private String dob;
}




