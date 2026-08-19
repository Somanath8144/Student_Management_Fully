package com.pairalabs.student_management_fully.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@Builder
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class StudentRequestDto {

    @NotBlank
    String name;

    @NotNull
    @Email
    String email;

    @NotBlank
    String phone;

    List <MultipartFile> images;

    List<Integer> courseIds;



}
