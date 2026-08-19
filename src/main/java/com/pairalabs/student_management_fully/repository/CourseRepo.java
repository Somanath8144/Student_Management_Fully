package com.pairalabs.student_management_fully.repository;

import com.pairalabs.student_management_fully.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepo extends JpaRepository<Course , Integer> {


}
