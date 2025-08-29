package org.com.project.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Date;
import java.util.*;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Student {
    @Id
    // @GeneratedValue(strategy = GenerationType.IDENTITY)
    // @Column(name = "studentid")
    @JsonProperty("studentid")
    private Integer STUDENTID;

    public Integer getSTUDENTID() {
        return STUDENTID;
    }

    public void setSTUDENTID(Integer STUDENTID) {
        this.STUDENTID = STUDENTID;
    }

    public String getFIRSTNAME() {
        return FIRSTNAME;
    }

    public void setFIRSTNAME(String FIRSTNAME) {
        this.FIRSTNAME = FIRSTNAME;
    }

    public String getLASTNAME() {
        return LASTNAME;
    }

    public void setLASTNAME(String LASTNAME) {
        this.LASTNAME = LASTNAME;
    }

    public String getDEPARTMENTID() {
        return DEPARTMENTID;
    }

    public void setDEPARTMENTID(String DEPARTMENTID) {
        this.DEPARTMENTID = DEPARTMENTID;
    }

    public Date getDOB() {
        return DOB;
    }

    public void setDOB(Date DOB) {
        this.DOB = DOB;
    }

    // @Column(name = "firstname")
    @JsonProperty("firstname")
    private String FIRSTNAME;
    // @Column(name = "lastname")
    @JsonProperty("lastname")
    private String LASTNAME;
    // @Column(name = "departmentid")
    @JsonProperty("departmentid")
    private String DEPARTMENTID;
    @Temporal(TemporalType.DATE)
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    @JsonProperty("dob")
    private Date DOB;
/*
    public String getStudentFirstName() {
        return FIRSTNAME;
    }

    public String getStudentLastName() {
        return LASTNAME;
    }

    public void setStudentFirstName(String uFirstName) {
        this.FIRSTNAME=uFirstName;
    }

    public void setStudentLastName(String uLastName) {
        this.LASTNAME=uLastName;
    }

 */
}

