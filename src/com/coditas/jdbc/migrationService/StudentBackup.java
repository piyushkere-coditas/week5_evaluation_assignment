package com.coditas.jdbc.migrationService;

import com.coditas.jdbc.exceptions.DBConnectionFailure;
import com.coditas.jdbc.exceptions.QueryException;
import java.sql.*;

public class StudentBackup {

    public static void startBackup(Connection con) throws DBConnectionFailure, SQLException, QueryException {

        if (con==null){
            throw new DBConnectionFailure("Database connection failure");
        }

        try (PreparedStatement ps1 = con.prepareStatement("select * from student_source");
             PreparedStatement ps2 = con.prepareStatement("insert into student_duplicate values(?,?,?)");
             ){

            ResultSet rs = ps1.executeQuery();
//            Boolean backup = false;

            boolean backup = false;

            con.setAutoCommit(false);
                while (rs.next()) {
                    int id = rs.getInt("rollNo");
                    String name = rs.getString("name");
                    int classNo = rs.getInt("class");

                    ps2.setInt(1, id);
                    ps2.setString(2, name);
                    ps2.setInt(3, classNo);
                    ps2.addBatch();
                    backup = true;
                }
            ps2.executeBatch();
            con.commit();

            if (!backup){
                System.out.println("No records found");
            }

            System.out.println("Backup completed");

        }
        catch (SQLException e) {
            throw new SQLException("Backup operation failed, "+ e.getMessage());

        }
    }
}