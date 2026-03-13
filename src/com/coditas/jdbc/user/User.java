package com.coditas.jdbc.user;

import com.coditas.jdbc.dbconnection.Buildconnection;
import com.coditas.jdbc.exceptions.DBConnectionFailure;
import com.coditas.jdbc.exceptions.QueryException;
import com.coditas.jdbc.migrationService.StudentBackup;
import com.coditas.jdbc.studentMain.StudentMain;
import java.sql.Connection;
import java.sql.SQLException;

public class User {

    public static void main(String[] args) throws SQLException{

        Connection con = null;
        try {
            con = Buildconnection.startConnection();

            try{
                System.out.println("Starting with record insertion...");
                StudentMain.dataInsertion(con);
            }catch (QueryException e) {
                System.out.println("Query error: " + e.getMessage());
            }

            try{
                System.out.println("Starting with record backup...");
                StudentBackup.startBackup(con);
            }catch (QueryException e) {
                System.out.println("Query error: " + e.getMessage());
            }

        } catch (DBConnectionFailure e) {
            System.out.println("Connection error: " + e.getMessage());

        }catch (SQLException e) {
            System.out.println("SQL error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Unexpected error: "+e.getMessage());
        }finally {
            if (con!=null){
                con.close();
            }
        }
    }
}