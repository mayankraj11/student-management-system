package org.com.project.service;

import org.com.project.model.Instructor;
import org.com.project.model.Student;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class UserUtilTest {

    private UserUtil userUtil;

    @BeforeEach
    void setUp() {
        userUtil = new UserUtil();
    }

    @Test
    void testUpperLetter() {
        String input = "hello";
        String result = userUtil.UpperLetter(input);
        assertEquals("HELLO", result);
    }

    @Test
    void testUpperCaseNameForStudent() {
        Student student = new Student();
        student.setFIRSTNAME("john");
        student.setLASTNAME("doe");

        Student updatedStudent = userUtil.upperCaseName(student);

        assertEquals("JOHN", updatedStudent.getFIRSTNAME());
        assertEquals("DOE", updatedStudent.getLASTNAME());
    }

    @Test
    void testUpperCaseNameForInstructor() {
        Instructor instructor = new Instructor();
        instructor.setFIRSTNAME("alice");
        instructor.setLASTNAME("brown");

        userUtil.upperCaseName(instructor);

        assertEquals("ALICE", instructor.getFIRSTNAME());
        assertEquals("BROWN", instructor.getLASTNAME());
    }

    @Test
    void testIsValidHireDate_Today() {
        String today = LocalDate.now().toString();
        assertTrue(userUtil.isValidHireDate(today));
    }

    @Test
    void testIsValidHireDate_PastDate() {
        String pastDate = LocalDate.now().minusDays(10).toString();
        assertTrue(userUtil.isValidHireDate(pastDate));
    }

    @Test
    void testIsValidHireDate_FutureDate() {
        String futureDate = LocalDate.now().plusDays(5).toString();
        assertFalse(userUtil.isValidHireDate(futureDate));
    }
}
