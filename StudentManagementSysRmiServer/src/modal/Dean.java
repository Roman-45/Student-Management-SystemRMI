/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package modal;

import java.io.Serializable;
import javax.persistence.*;

/**
 *
 * @author JONATHAN
 */
@Entity
public class Dean implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "dean_id")
    private Integer deanID;
    private String names;
    @OneToOne(mappedBy = "dean")
    private Faculty faculty;

    public Dean() {
    }

    public Dean(Integer deanID) {
        this.deanID = deanID;
    }

    public Dean(Integer deanID, String names, Faculty faculty) {
        this.deanID = deanID;
        this.names = names;
        this.faculty = faculty;
    }

    public Integer getDeanID() {
        return deanID;
    }

    public void setDeanID(Integer deanID) {
        this.deanID = deanID;
    }

    public String getNames() {
        return names;
    }

    public void setNames(String names) {
        this.names = names;
    }

    public Faculty getFaculty() {
        return faculty;
    }

    public void setFaculty(Faculty faculty) {
        this.faculty = faculty;
    }

    @Override
    public String toString() {
        return  names;
    }
    
}
