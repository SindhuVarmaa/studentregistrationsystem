package edu.binghamton.studentregistrationsystem.model;


import lombok.Builder;
import lombok.Getter;
import lombok.ToString;

@Getter
@Builder
@ToString
public class Class {
    private String classId;
    private String deptCode;
    private String courseNum;
    private String sectNum;
    private int year;
    private String semester;
    private int classSize;
    private String room;

    public Class(String classId, String deptCode, String courseNum, String sectNum, int year, String semester, int classSize, String room) {
        this.classId = classId;
        this.deptCode = deptCode;
        this.courseNum = courseNum;
        this.sectNum = sectNum;
        this.year = year;
        this.semester = semester;
        this.classSize = classSize;
        this.room = room;
    }

    // Getters and setters
}

