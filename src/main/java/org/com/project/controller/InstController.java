package org.com.project.controller;

import org.com.project.model.Instructor;
import org.com.project.service.InstaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/instructor")
//@RequestMapping("instructor2")
public class InstController {
    @Autowired
    private InstaService instaService;
    @PostMapping("/")
    public Instructor createInstructor( @RequestBody Instructor instructor) {

        return instaService.createInstructor(instructor);
    }
    @GetMapping("/")
    public java.util.List<Instructor> getInstructors() {
        //System.out.println("Retrieving all instructors");
        return instaService.getInstructors();
    }
    @GetMapping("/{INSTID}")
    public Instructor getInstructor(@PathVariable ("INSTID") Integer INSTID) {
        //System.out.println("Retrieving instructor by id: " + INSTID);
        return instaService.getInstructor(INSTID);
    }
    @DeleteMapping("/{INSTID}")
    public ResponseEntity<String> deleteInstructor(@PathVariable Integer INSTID) {
        instaService.deleteInstructor(INSTID);
        return ResponseEntity.ok("Instructor deleted");
    }

}
