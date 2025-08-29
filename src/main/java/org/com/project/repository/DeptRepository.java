package org.com.project.repository;

import org.com.project.model.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DeptRepository extends JpaRepository<Department,Integer> {
}
