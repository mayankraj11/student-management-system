package org.com.project.controller;

import org.com.project.model.Student;
import org.com.project.service.StuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/student")
public class StudController {
    @Autowired
    private StuService stuService;
    @PostMapping("/")
    public Student createStudent(@RequestBody Student student) {
        return stuService.createStudent(student);
    }
    @GetMapping("/")
    public List<Student> getStudents() {
        return stuService.getStudents();
    }

    @GetMapping("/{STUDENTID}")
    public Student getStudent(@PathVariable("STUDENTID") Integer STUDENTID)
    {
        return stuService.getStudent(STUDENTID);
    }
@DeleteMapping("/{id}")
    //@PostMapping("/student/delete/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable int id) {
        stuService.deleteStudent(id);
        return ResponseEntity.ok("Student deleted");
    }




}
