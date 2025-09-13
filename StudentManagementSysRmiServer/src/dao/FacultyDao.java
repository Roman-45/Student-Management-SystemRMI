/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package dao;

import java.util.*;
import modal.Faculty;
import org.hibernate.Session;

/**
 *
 * @author JONATHAN
 */
public class FacultyDao {
    public Faculty registerFaculty(Faculty theFaculty){
        try {
            
            Session ss=HibernateUtil.getSessionFactory().openSession();
            ss.save(theFaculty);
            ss.beginTransaction().commit();
            ss.close();
            return theFaculty;
        } catch (Exception e) {
            e.printStackTrace();
        }
    return null;}
    public List<Faculty> allFacultys(){
        try {
            Session ss= HibernateUtil.getSessionFactory().openSession();
            List<Faculty>theFacultys=ss.createQuery("select theFaculty from Faculty theFaculty").list();
            ss.close();
            return theFacultys;
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    
    }
    
}
