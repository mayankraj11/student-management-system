package org.com.project.repository;

import org.com.project.model.Instructor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InsRepository extends JpaRepository<Instructor, Integer> {
    // Define custom query methods if needed
}
