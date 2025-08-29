package org.com.project.service;

import org.com.project.model.Instructor;
import org.springframework.stereotype.Service;

@Service
public interface InstaService {

    Instructor createInstructor(Instructor instructor);
    java.util.List<Instructor> getInstructors();
    Instructor getInstructor(Integer INSTID);

      void deleteInstructor(int id) ;


}
