package org.com.project.service.Impl;

import org.com.project.model.Student;
import org.com.project.repository.StuRepository;
import org.com.project.service.StuService;
import org.com.project.service.UserUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StuServiceImpl implements StuService {
    @Autowired
    private StuRepository stuRepository;
    @Autowired
private UserUtil util;

    public Student createStudent(Student student) {
      Student student1= util.upperCaseName(student);
        return stuRepository.save(student1);
    }

    @Override
    public List<Student> getStudents() {
        return stuRepository.findAll();
    }

    @Override
    public Student getStudent(Integer STUDENTID)
    {
        return stuRepository.findById(STUDENTID).get();
    }

    @Override
    public void deleteStudent(int id) {
        stuRepository.deleteById(id);
    }

}
