package com.pairalabs.student_management_fully.service;

import com.pairalabs.student_management_fully.dto.CourseRequestDto;
import com.pairalabs.student_management_fully.dto.CourseResponceDto;
import com.pairalabs.student_management_fully.entity.Course;
import com.pairalabs.student_management_fully.exception.CourseNotFoundException;
import com.pairalabs.student_management_fully.repository.CourseRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CourseService {

    private  final CourseRepo courseRepo;

    public CourseResponceDto saveCourse(CourseRequestDto dto){
        Course course = Course.builder()
                .name(dto.getName())
                .build();

        Course savedCourse = courseRepo.save(course);

        return CourseResponceDto.builder()
                .id(savedCourse.getId())
                .name(savedCourse.getName())
                .build();
    }

    public CourseResponceDto getCourseById(Integer id) {
        Course course = courseRepo.findById(id)
                .orElseThrow(() -> new CourseNotFoundException( "Course not found with id: " + id ) );

        return CourseResponceDto.builder()
                .id(course.getId())
                .name(course.getName())
                .build();

    }
    public List<CourseResponceDto> getAllCourses() {
        return courseRepo.findAll() .stream()
                .map(course -> CourseResponceDto.builder()
                        .id(course.getId())
                        .name(course.getName())
                        .build())
                .toList();

    }

    public CourseResponceDto updateCourse( Integer id, CourseRequestDto dto) {
        Course course = courseRepo.findById(id)
                .orElseThrow(() -> new CourseNotFoundException( "Course not found with id: " + id ) );

        course.setName(dto.getName());
        Course updatedCourse = courseRepo.save(course);

        return CourseResponceDto.builder()
                .id(updatedCourse.getId())
                .name(updatedCourse.getName())
                .build();
    }

    public void deleteCourse(Integer id) {
        Course course = courseRepo.findById(id)
                .orElseThrow(() -> new CourseNotFoundException( "Course not found with id: " + id ) );

        courseRepo.delete(course);

    }


}
