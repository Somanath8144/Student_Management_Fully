package com.pairalabs.student_management_fully.repository;

import com.pairalabs.student_management_fully.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepo extends JpaRepository<Student, Integer> {


}
