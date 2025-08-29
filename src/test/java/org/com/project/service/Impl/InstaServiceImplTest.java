package org.com.project.service.Impl;


import org.com.project.model.Instructor;
import org.com.project.repository.InsRepository;
import org.com.project.service.UserUtil;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class InstaServiceImplTest {

    @Mock
    private InsRepository insRepository;

    @Mock
    private UserUtil util;

    @InjectMocks
    private InstaServiceImpl instaService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testCreateInstructor_WithValidHireDate() {
        Instructor instructor = new Instructor();
        instructor.setFIRSTNAME("john");
        instructor.setLASTNAME("doe");
        instructor.setHireDate("2024-05-01");

        // Mock UserUtil
        doNothing().when(util).upperCaseName(instructor);
        when(util.isValidHireDate(instructor.getHireDate())).thenReturn(true);

        // Mock repository
        when(insRepository.save(instructor)).thenReturn(instructor);

        Instructor result = instaService.createInstructor(instructor);

        assertNotNull(result);
        verify(util, times(1)).upperCaseName(instructor);
        verify(util, times(1)).isValidHireDate("2024-05-01");
        verify(insRepository, times(1)).save(instructor);
    }

    @Test
    void testCreateInstructor_WithInvalidHireDate() {
        Instructor instructor = new Instructor();
        instructor.setFIRSTNAME("john");
        instructor.setLASTNAME("doe");
        instructor.setHireDate("2099-01-01");

        doNothing().when(util).upperCaseName(instructor);
        when(util.isValidHireDate(instructor.getHireDate())).thenReturn(false);

        Instructor result = instaService.createInstructor(instructor);

        assertNull(result);
        verify(insRepository, never()).save(any());
    }

    @Test
    void testGetInstructors() {
        Instructor i1 = new Instructor();
        i1.setFIRSTNAME("John");
        i1.setLASTNAME("Doe");

        Instructor i2 = new Instructor();
        i2.setFIRSTNAME("Jane");
        i2.setLASTNAME("Smith");

        when(insRepository.findAll()).thenReturn(Arrays.asList(i1, i2));

        List<Instructor> instructors = instaService.getInstructors();

        assertEquals(2, instructors.size());
        verify(insRepository, times(1)).findAll();
    }

    @Test
    void testGetInstructor() {
        Instructor instructor = new Instructor();
        instructor.setFIRSTNAME("Alice");

        when(insRepository.findById(1)).thenReturn(Optional.of(instructor));

        Instructor result = instaService.getInstructor(1);

        assertNotNull(result);
        assertEquals("Alice", result.getFIRSTNAME());
        verify(insRepository, times(1)).findById(1);
    }

    @Test
    void testDeleteInstructor() {
        instaService.deleteInstructor(5);

        verify(insRepository, times(1)).deleteById(5);
    }
}

