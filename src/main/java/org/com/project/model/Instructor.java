package org.com.project.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Instructor {
    @Id
    //@GeneratedValue(strategy = GenerationType.IDENTITY)
   // @EmbeddedId
    //@GeneratedValue(strategy = GenerationType.AUTO)
    // @Column(name = "instid")
    @JsonProperty("instid")
    private Integer INSTID ;
    // @Column(name = "firstname")
    @JsonProperty("firstname")
    private String FIRSTNAME;
    // @Column(name = "lastname")
    @JsonProperty("lastname")
    private String LASTNAME ;
    // @Column(name = "email")
    @Column(name = "email", unique = true)
    @JsonProperty("email")
     private String Email ;
    // @Column(name = "hire_date")
    @Temporal(TemporalType.DATE)
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    @JsonProperty("hire_date")
    private String HireDate ;
    @Column(name = "departmentid",unique = true)
    @JsonProperty("departmentid")
    private String DEPARTMENTID;

    @Override
    public String toString() {
        return "Instructor{" +
                "HireDate='" + HireDate + '\'' +
                ", INSTID=" + INSTID +
                ", FIRSTNAME='" + FIRSTNAME + '\'' +
                ", LASTNAME='" + LASTNAME + '\'' +
                ", Email='" + Email + '\'' +
                ", DEPARTMENTID='" + DEPARTMENTID + '\'' +
                '}';
    }

    public Integer getINSTID() {
        return INSTID;
    }

    public void setINSTID(Integer INSTID) {
        this.INSTID = INSTID;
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

    public String getEmail() {
        return Email;
    }

    public void setEmail(String email) {
        Email = email;
    }

    public String getHireDate() {
        return HireDate;
    }

    public void setHireDate(String hireDate) {
        HireDate = hireDate;
    }

    public String getDEPARTMENTID() {
        return DEPARTMENTID;
    }

    public void setDEPARTMENTID(String DEPARTMENTID) {
        this.DEPARTMENTID = DEPARTMENTID;
    }
}
