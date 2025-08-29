package org.com.project.service;

import org.com.project.model.Department;
import org.springframework.stereotype.Service;

@Service
public interface DeptService {
    Department createDepartment(Department department);
    java.util.List<Department> getDepartment();
    Department getDepartment(Integer department);
}
