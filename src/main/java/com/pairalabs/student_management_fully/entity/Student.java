package com.pairalabs.student_management_fully.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Integer id ;

     String name;

     String email;

     String phone;


    @ManyToOne
    @JoinColumn(name = "state_id")
    State state;

    @ManyToMany
    @JoinTable(name = "student_courses",
            joinColumns = @JoinColumn(name = "student_id"),
            inverseJoinColumns = @JoinColumn(name = "course_id"))

    List<Course> courses = new ArrayList<>();


    @ElementCollection
    @CollectionTable(name = "student_images",
            joinColumns = @JoinColumn(name = "student_id"))
    @Column(name = "image_path")
    List<String> imagePaths = new ArrayList<>();













}
