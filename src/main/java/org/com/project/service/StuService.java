package org.com.project.service;

import org.com.project.model.Student;
import java.util.List;

public interface StuService {
    Student createStudent(Student student);
    List<Student> getStudents();
    Student getStudent(Integer STUDENTID);

    void deleteStudent(int id);
}
