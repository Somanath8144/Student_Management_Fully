package com.pairalabs.student_management_fully.dto;

import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@Builder
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class StudentResponceDto {

    Integer id ;

    String name;

    String email;

    String phone;

    List<String> imageUrls;

    List<CourseResponceDto> courses;


}
