/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package modal;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.*;
import javax.persistence.*;

/**
 *
 * @author JONATHAN
 */
@Entity
public class Faculty implements Serializable{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "fac_id")
    private Integer facId;
    @Column(name = "fac_name")
    private String facName;
    @OneToOne
    private Dean dean;
    @OneToMany(mappedBy = "faculty")
    List<Department> departments= new ArrayList<>();

    public Faculty() {
    }

    public Faculty(Integer facId) {
        this.facId = facId;
    }

    public Faculty(Integer facId, String facName, Dean dean) {
        this.facId = facId;
        this.facName = facName;
        this.dean = dean;
    }

    public Integer getFacId() {
        return facId;
    }

    public void setFacId(Integer facId) {
        this.facId = facId;
    }

    public String getFacName() {
        return facName;
    }

    public void setFacName(String facName) {
        this.facName = facName;
    }

    public Dean getDean() {
        return dean;
    }

    public void setDean(Dean dean) {
        this.dean = dean;
    }

    public List<Department> getDepartments() {
        return departments;
    }

    public void setDepartments(List<Department> departments) {
        this.departments = departments;
    }

    @Override
    public String toString() {
        return  facName;
    }
    
}
