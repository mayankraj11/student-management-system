package org.com.project.service;

import org.com.project.model.Instructor;
import org.com.project.model.Student;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class UserUtil {
    public String UpperLetter(String str){
        System.out.println("UserUtil class is created");
        return new StringBuilder(str).toString().toUpperCase();
    }
    public Student upperCaseName(Student student){
        String actualFirstName=student.getFIRSTNAME() ;
        String actualLastName=student.getLASTNAME();
        String UFirstName= UpperLetter(actualFirstName);
        String ULastName= UpperLetter(actualLastName);
        student.setFIRSTNAME(UFirstName);
        student.setLASTNAME(ULastName);
        return student;
    }
    public void upperCaseName(Instructor instructor){
        String actualFirstName=instructor.getFIRSTNAME();
        String actualLastName=instructor.getLASTNAME();
        String UFirstName= UpperLetter(actualFirstName);
        String ULastName= UpperLetter(actualLastName);
        instructor.setFIRSTNAME(UFirstName);
        instructor.setLASTNAME(ULastName);

    }
    public boolean isValidHireDate(String hireDate){
        //convert string into local-date
        ;
        LocalDate date = LocalDate.parse(hireDate);
        //today date
        LocalDate today = LocalDate.now();
        //comapare both date
        if (date.isAfter(today)) {
            return false;
        }
     return  true;
    }
}
