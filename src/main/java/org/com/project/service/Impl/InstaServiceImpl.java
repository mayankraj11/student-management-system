package org.com.project.service.Impl;

import org.com.project.model.Instructor;
import org.com.project.repository.InsRepository;
import org.com.project.service.InstaService;
import org.com.project.service.UserUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class InstaServiceImpl implements InstaService {
    @Autowired
    private InsRepository insRepository;
    @Autowired
    private UserUtil util;
    public Instructor createInstructor(Instructor instructor) {
        util.upperCaseName(instructor);
        boolean result=util.isValidHireDate(instructor.getHireDate());
        if(result) {
            return insRepository.save(instructor);
        }
        return null;
    }
    public List<Instructor> getInstructors() {
       // System.out.println("Retrieving all instructors");
        return insRepository.findAll();
    }
    public Instructor getInstructor(Integer INSTID) {
       // System.out.println("Retrieving instructor by id: ");
        return insRepository.findById( INSTID).get();
    }
    public void deleteInstructor(int INSTID) {
        insRepository.deleteById(INSTID);
    }
}
