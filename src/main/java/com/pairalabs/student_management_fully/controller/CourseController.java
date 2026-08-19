package com.pairalabs.student_management_fully.controller;

import com.pairalabs.student_management_fully.dto.CourseRequestDto;
import com.pairalabs.student_management_fully.dto.CourseResponceDto;
import com.pairalabs.student_management_fully.service.CourseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/course")
public class CourseController {

    private final CourseService courseService;

    @PostMapping
    public ResponseEntity<CourseResponceDto> saveCourse(
            @Valid @RequestBody CourseRequestDto dto){
        CourseResponceDto responceDto = courseService.saveCourse(dto);

        return  ResponseEntity.ok(responceDto);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CourseResponceDto> getCourseById( @PathVariable Integer id ) {
        CourseResponceDto response = courseService.getCourseById(id);

        return ResponseEntity.ok(response);

    }

    @GetMapping
    public ResponseEntity<List<CourseResponceDto>> getAllCourses() {
        List<CourseResponceDto> response = courseService.getAllCourses();

        return ResponseEntity.ok(response);

    }
    @PutMapping("/{id}")
    public ResponseEntity<CourseResponceDto> updateCourse(
            @PathVariable Integer id, @Valid @RequestBody CourseRequestDto dto ) {

        CourseResponceDto response = courseService.updateCourse(id, dto);

        return ResponseEntity.ok(response);

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCourse( @PathVariable Integer id ) {
        courseService.deleteCourse(id);
        return ResponseEntity.ok( "Course deleted successfully" );

    }

}
