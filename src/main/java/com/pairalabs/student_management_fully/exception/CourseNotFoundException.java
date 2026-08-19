package com.pairalabs.student_management_fully.exception;

public class CourseNotFoundException extends RuntimeException{

    public CourseNotFoundException(String msg){
        super(msg);
    }
}
