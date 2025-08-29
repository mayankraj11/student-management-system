package org.com.project.exception;

import org.hibernate.id.IdentifierGenerationException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;

import java.sql.SQLIntegrityConstraintViolationException;
import java.util.NoSuchElementException;

@ControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(SQLIntegrityConstraintViolationException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ResponseBody
    public ResponseEntity<String> handleSQLIntegrityConstraintViolationException(SQLIntegrityConstraintViolationException ex) {
        if (ex.getMessage().contains("Duplicate entry")) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Duplicate entry: The email you provided already exists.");
        }
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Database error: " + ex.getMessage());
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ResponseBody
    public ResponseEntity<String> handleDataIntegrityViolationException (DataIntegrityViolationException ex) {
        if (ex.getRootCause() != null && ex.getRootCause().getMessage().contains("Duplicate entry")) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Duplicate entry: The email you provided already exists.");
        }
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Data integrity violation: " + ex.getMessage());
    }

    @ExceptionHandler(NoSuchElementException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    @ResponseBody
    public ResponseEntity<String>  handleNoSuchElementException(NoSuchElementException ex) {
        if (ex != null && ex.getMessage().contains("No value present")) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("RECORDS NOT FOUND");
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No value present" + ex.getMessage());
    }

    @ExceptionHandler(IdentifierGenerationException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ResponseBody
    public ResponseEntity<String> handleIdentifierGenerationException  (IdentifierGenerationException ex) {
        if (ex != null && ex.getMessage().contains("Identifier of entity ")) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("You submit wrong URI");
        }
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Identifier of entity" + ex.getMessage());
    }



}

