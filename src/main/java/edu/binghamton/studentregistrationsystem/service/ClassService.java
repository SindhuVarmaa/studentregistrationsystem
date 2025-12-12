package edu.binghamton.studentregistrationsystem.service;

import edu.binghamton.studentregistrationsystem.model.Class;
import edu.binghamton.studentregistrationsystem.util.DbUtil;
import org.springframework.stereotype.Service;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import oracle.jdbc.*;

@Service
public class ClassService {

    public List<Class> getAllClasses() {
        List<Class> classes = new ArrayList<>();
        try {
            Connection connection = DbUtil.getConnection();
            CallableStatement cs = connection.prepareCall(("begin project2.show_classes(:1); end;"));
            cs.registerOutParameter(1, OracleTypes.CURSOR);
            cs.execute();
            ResultSet rs = (ResultSet) cs.getObject(1);
            while (rs.next()) {
                String classId = rs.getString("classid");
                String deptCode = rs.getString("dept_code");
                String courseNum = rs.getString("course#");
                String sectNum = rs.getString("sect#");
                int year = rs.getInt("year");
                String semester = rs.getString("semester");
                int classSize = rs.getInt("class_size");
                String room = rs.getString("room");

                // Create a new Class object with all the retrieved attributes
                Class classObj = new Class(classId, deptCode, courseNum, sectNum, year, semester, classSize, room);
                classes.add(classObj);
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return classes;
    }





}
