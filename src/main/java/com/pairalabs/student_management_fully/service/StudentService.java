package com.pairalabs.student_management_fully.service;

import com.pairalabs.student_management_fully.dto.CourseResponceDto;
import com.pairalabs.student_management_fully.dto.StudentRequestDto;
import com.pairalabs.student_management_fully.dto.StudentResponceDto;
import com.pairalabs.student_management_fully.entity.Course;
import com.pairalabs.student_management_fully.entity.Student;
import com.pairalabs.student_management_fully.exception.CourseNotFoundException;
import com.pairalabs.student_management_fully.exception.StudentNotFoundException;
import com.pairalabs.student_management_fully.repository.CourseRepo;
import com.pairalabs.student_management_fully.repository.StudentRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepo studentRepo;
    private final CourseRepo courseRepo;
    private final FileStorageService fileStorageService;

    public StudentResponceDto saveStudent(StudentRequestDto dto) throws IOException {

        List<Course> courses = courseRepo.findAllById(dto.getCourseIds());

        if (courses.size() != dto.getCourseIds().size()) {
            throw new CourseNotFoundException("One or more courses not found");
        }
       List<String> imagePaths = new ArrayList<>();

        if (dto.getImages() != null) {
            for (MultipartFile image : dto.getImages()) {
                if (!image.isEmpty()) {
                    String imagePath = fileStorageService.saveImage(image);
                    imagePaths.add(imagePath);
                }
            }
        }



        Student st = new Student().builder()
                .name(dto.getName())
                .email(dto.getEmail())
                .phone(dto.getPhone())
                .courses(courses)
                .imagePaths(imagePaths)
                .build();

        Student savedStudent = studentRepo.save(st);


        List<CourseResponceDto> courseDtos = courses.stream()
                .map(course -> CourseResponceDto.builder()
                        .id(course.getId())
                        .name(course.getName())
                        .build())
                .toList();

        //stream() → processes each course
        //map() → converts each Course into CourseResponceDto
        //builder() → creates the DTO
        //toList() → collects all DTOs into a list.

        return convertToResponseDto(savedStudent);

    }
    public StudentResponceDto getStudentById(Integer id) {
        Student student = studentRepo.findById(id)
                .orElseThrow(() -> new StudentNotFoundException( "Student not found with id: " + id ) );

        return convertToResponseDto(student);
    }

    public List<StudentResponceDto> getAllStudents() {
        return studentRepo.findAll() .stream()
                .map(this::convertToResponseDto)
                .toList();

    }


    public void deleteStudent(Integer id) {
        Student student = studentRepo.findById(id)
                .orElseThrow(() -> new StudentNotFoundException( "Student not found with id: " + id ) );

        studentRepo.delete(student);


    }

    public StudentResponceDto updateStudent( Integer id, StudentRequestDto dto ) throws IOException {
        Student student = studentRepo.findById(id)
                .orElseThrow(() -> new StudentNotFoundException( "Student not found with id: " + id ) );

        student.setName(dto.getName());
        student.setEmail(dto.getEmail());
        student.setPhone(dto.getPhone());

        if (dto.getCourseIds() != null) {

            List<Course> courses = courseRepo.findAllById(dto.getCourseIds());

            if (courses.size() != dto.getCourseIds().size()) {
                throw new CourseNotFoundException( "One or more courses not found" );

            }
            student.setCourses(courses);
        }
        if (dto.getImages() != null) {
            List<String> imagePaths = student.getImagePaths();
            if (imagePaths == null) {
                imagePaths = new ArrayList<>();
            }
            for (MultipartFile image : dto.getImages()) {
                if (!image.isEmpty())
                {
                    String imageName = fileStorageService.saveImage(image);
                    imagePaths.add(imageName);
                }
            }
            student.setImagePaths(imagePaths);
        }

        Student updatedStudent = studentRepo.save(student);
        return convertToResponseDto(updatedStudent);
    }

    private StudentResponceDto convertToResponseDto( Student student) {
        List<CourseResponceDto> courseDtos = student.getCourses()
                .stream() .map(course -> CourseResponceDto.builder()
                        .id(course.getId())
                        .name(course.getName())
                        .build() )
                .toList();
        return StudentResponceDto.builder()
                .id(student.getId())
                .name(student.getName())
                .email(student.getEmail())
                .phone(student.getPhone())
                .imageUrls(student.getImagePaths())
                .courses(courseDtos)
                .build();

    }





}
