package edu.binghamton.studentregistrationsystem.util;


import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import oracle.jdbc.pool.OracleDataSource;

import java.sql.Connection;


@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class DbUtil {
    private static Connection connection;

    public static Connection getConnection(){
        if(connection==null){
            try{
                OracleDataSource ds = new oracle.jdbc.pool.OracleDataSource();
                ds.setURL("jdbc:oracle:thin:@castor.cc.binghamton.edu:1521:ACAD111");
                connection = ds.getConnection("pvalisetti", "Valisetti1980");
            } catch (Exception e) {System.out.println ("\n*** other Exception caught ***\n" + e.getMessage());}
        }
        return connection;
    }

}
