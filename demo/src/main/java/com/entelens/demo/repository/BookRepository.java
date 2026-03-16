package com.entelens.demo.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.entelens.demo.dto.Employee;

public interface BookRepository extends JpaRepository<Employee, Long> {
}
