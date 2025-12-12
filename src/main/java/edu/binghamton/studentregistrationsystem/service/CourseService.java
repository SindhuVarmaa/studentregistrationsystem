package edu.binghamton.studentregistrationsystem.service;

import edu.binghamton.studentregistrationsystem.model.Course;
import edu.binghamton.studentregistrationsystem.util.DbUtil;
import org.springframework.stereotype.Service;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import oracle.jdbc.*;

@Service
public class CourseService {

    public List<Course> getAllCourses() {
        List<Course> courses = new ArrayList<>();
        try {
            Connection connection = DbUtil.getConnection();
            CallableStatement cs = connection.prepareCall("begin project2.show_courses(:1); end;");
            cs.registerOutParameter(1, OracleTypes.CURSOR);
            cs.execute();
            ResultSet rs = (ResultSet) cs.getObject(1);
            while (rs.next()) {
                String deptCode = rs.getString("dept_code");
                int courseNumber = rs.getInt("course#");
                String title = rs.getString("title");

                // Create a new Course object with all the retrieved attributes
                Course course = new Course(deptCode, courseNumber, title);
                courses.add(course);
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return courses;
    }


}
