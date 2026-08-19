package com.pairalabs.student_management_fully.repository;

import com.pairalabs.student_management_fully.entity.Country;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CountryRepo extends JpaRepository<Country , Integer> {


}
