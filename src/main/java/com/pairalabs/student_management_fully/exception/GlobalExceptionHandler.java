package com.pairalabs.student_management_fully.exception;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(CourseNotFoundException.class)
    public ResponseEntity<ErrorResponce> handleCourse(
            CourseNotFoundException exception,
            HttpServletRequest request){

        ErrorResponce error = new ErrorResponce(
                LocalDateTime.now(),
                exception.getMessage(),
                request.getRequestURI(),
                HttpStatus.NOT_FOUND.value());

        return new ResponseEntity<>(error ,HttpStatus.NOT_FOUND );

    }

    @ExceptionHandler(StudentNotFoundException.class)
    public ResponseEntity<ErrorResponce> handleStudent(
            StudentNotFoundException exception,
            HttpServletRequest request){
        ErrorResponce error = new ErrorResponce(
                LocalDateTime.now(),
                exception.getMessage(),
                request.getRequestURI(),
                HttpStatus.NOT_FOUND.value());

        return  new ResponseEntity<>(error, HttpStatus.NOT_FOUND);

    }
}
