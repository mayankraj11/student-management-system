package org.com.project.controller;

import org.com.project.model.Department;
import org.com.project.service.DeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/department")
public class DeptController {
    @Autowired
    private DeptService DeptService;
    @PostMapping("/")
    public Department createDepartment(@RequestBody Department department) {

        return DeptService.createDepartment(department);
    }
    @GetMapping("/")
    public java.util.List<Department> getDepartment() {
        return DeptService.getDepartment();
    }
    @GetMapping("/{departmentid}")
    public Department getDepartment(@PathVariable ("departmentid") Integer departmentid) {
        return DeptService.getDepartment(departmentid);
    }
}
