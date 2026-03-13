package com.coditas.jdbc.exceptions;

public class DBConnectionFailure extends Exception {
    public DBConnectionFailure(String message){
        super(message);
    }
}
