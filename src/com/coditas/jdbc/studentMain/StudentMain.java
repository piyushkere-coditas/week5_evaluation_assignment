package com.coditas.jdbc.studentMain;

import com.coditas.jdbc.exceptions.DBConnectionFailure;
import com.coditas.jdbc.exceptions.QueryException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Savepoint;

public class StudentMain {
    public static void dataInsertion(Connection con) throws SQLException, QueryException, DBConnectionFailure {

        if (con==null){
            throw new DBConnectionFailure("Database connection failure");
        }

        Savepoint sp = null;
        try(PreparedStatement ps = con.prepareStatement("insert into student_source value (?,?,?)")){
            con.setAutoCommit(false);


            for (int i = 1; i <= 2500; i++) {
                ps.setInt(1, i);
                ps.setString(2, "Student-" + i);
                ps.setInt(3, 5);
                ps.addBatch();
            }
            ps.executeBatch();
            System.out.println("Batch 1 insertion completed");
            sp = con.setSavepoint();

            for (int i = 2501; i <= 5000; i++) {
                ps.setInt(1, i);
                ps.setString(2, "Student-" + i);
                ps.setInt(3, 7);
                ps.addBatch();
            }
            ps.executeBatch();
            System.out.println("Batch 2 insertion completed");
            sp = con.setSavepoint();

            for (int i = 5001; i <= 7500; i++) {
                ps.setInt(1, i);
                ps.setString(2, "Student-" + i);
                ps.setInt(3, 8);
                ps.addBatch();
            }
            ps.executeBatch();
            System.out.println("Batch 3 insertion completed");
            sp = con.setSavepoint();

            for (int i = 7501; i <= 10000; i++) {
                ps.setInt(1, i);
                ps.setString(2, "Student-" + i);
                ps.setInt(3, 9);
                ps.addBatch();
            }
            ps.executeBatch();
            System.out.println("Batch 4 insertion completed");
            System.out.println("Records insertion completed...");

        }catch (SQLException e) {
            try {
                con.rollback(sp);
            } catch (SQLException e1) {
                throw new QueryException("Rollback failed");
            }
            throw new QueryException("Insertion failed, "+e.getMessage());
            }finally {
                con.commit();
            }

    }
}
