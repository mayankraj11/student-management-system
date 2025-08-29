package org.com.project.repository;

import org.com.project.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StuRepository extends JpaRepository<Student, Integer> {
    // Define custom query methods if needed
}

