/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package dao;

import java.util.*;
import modal.Student;
import org.hibernate.Session;

/**
 *
 * @author JONATHAN
 */
public class StudentDao {
    public Student registerStudent(Student theStudent){
        try {
            
            Session ss=HibernateUtil.getSessionFactory().openSession();
            ss.save(theStudent);
            ss.beginTransaction().commit();
            ss.close();
            return theStudent;
        } catch (Exception e) {
            e.printStackTrace();
        }
    return null;}
    public List<Student> allStudents(){
        try {
            Session ss= HibernateUtil.getSessionFactory().openSession();
            List<Student>theStudents=ss.createQuery("select theStudent from Student theStudent").list();
            ss.close();
            return theStudents;
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    
    }
    
}
