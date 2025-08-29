package org.com.project.service.Impl;

import org.com.project.model.Department;

import org.com.project.repository.DeptRepository;
import org.com.project.service.DeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DeptServiceImpl implements DeptService {
    @Autowired
    private DeptRepository DeptRepository;
    public Department createDepartment(Department department) {
        //System.out.println("Creating instructor 2: " + instructor);
        return DeptRepository.save(department);
    }
    public List<Department> getDepartment() {
        // System.out.println("Retrieving all instructors");
        return DeptRepository.findAll();
    }
    public Department getDepartment(Integer departmentid) {
        // System.out.println("Retrieving instructor by id: ");
        return DeptRepository.findById( departmentid).get();
    }
}
