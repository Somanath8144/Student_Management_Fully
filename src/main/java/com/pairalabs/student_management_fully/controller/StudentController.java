package com.pairalabs.student_management_fully.controller;

import com.pairalabs.student_management_fully.dto.StudentRequestDto;
import com.pairalabs.student_management_fully.dto.StudentResponceDto;
import com.pairalabs.student_management_fully.service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/student")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    @PostMapping
    public ResponseEntity<StudentResponceDto> saveStudent(
            @Valid @ModelAttribute StudentRequestDto dto ) throws IOException {
        StudentResponceDto response = studentService.saveStudent(dto);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<StudentResponceDto> getStudentById(
            @PathVariable Integer id ) {
        StudentResponceDto response = studentService.getStudentById(id);

        return ResponseEntity.ok(response);

    }

    @GetMapping
    public ResponseEntity<List<StudentResponceDto>> getAllStudents() {
        List<StudentResponceDto> response = studentService.getAllStudents();

        return ResponseEntity.ok(response);

    }

    @PutMapping( value = "/{id}", consumes = "multipart/form-data" )
    public ResponseEntity<StudentResponceDto> updateStudent(
            @PathVariable Integer id, @Valid @ModelAttribute StudentRequestDto dto ) throws IOException {
        StudentResponceDto response = studentService.updateStudent(id, dto);

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudent( @PathVariable Integer id ) {
        studentService.deleteStudent(id);
        return ResponseEntity.ok( "Student deleted successfully" );

    }


}




