package com.pairalabs.student_management_fully.exception;

public class StudentNotFoundException extends RuntimeException{
    public  StudentNotFoundException(String msg){
        super(msg);
    }
}
