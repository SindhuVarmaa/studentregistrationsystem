package edu.binghamton.studentregistrationsystem.service;

import edu.binghamton.studentregistrationsystem.model.Student;
import edu.binghamton.studentregistrationsystem.util.DbUtil;
import org.springframework.stereotype.Service;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import oracle.jdbc.*;

@Service
public class StudentService {

    public List<Student> getAllStudents(){
        List<Student> students = new ArrayList<>();
        try{
            Connection connection = DbUtil.getConnection();
            CallableStatement cs = connection.prepareCall("begin project2.show_students(:1); end; ");
            cs.registerOutParameter(1, OracleTypes.CURSOR);
            cs.execute();
            ResultSet rs = (ResultSet)cs.getObject(1);
            while (rs.next()) {
                String id  = rs.getString(1);
                String firstName = rs.getString(2).trim();
                String lastName = rs.getString(3).trim();
                String level =  rs.getString(4).trim();
                Double gpa = rs.getDouble(5);
                String email =rs.getString(6).trim();
                String dob = rs.getString(7).trim();

                Student student = Student.builder()
                        .id(id)
                        .firstName(firstName)
                        .lastName(lastName)
                        .studentLevel(level)
                        .gpa(gpa)
                        .email(email)
                        .dob(dob)
                        .build();
                students.add(student);
                System.out.println(student);
            }
            return students;
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
        return students;
    }

    public void addStudent(Student student){
        try{
            Connection connection = DbUtil.getConnection();


        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }

}


