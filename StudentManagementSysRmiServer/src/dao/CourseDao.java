/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package dao;

import java.util.*;
import modal.Course;
import org.hibernate.Session;

/**
 *
 * @author JONATHAN
 */
public class CourseDao {
    public Course registerCourse(Course theCourse){
        try {
            
            Session ss=HibernateUtil.getSessionFactory().openSession();
            ss.save(theCourse);
            ss.beginTransaction().commit();
            ss.close();
            return theCourse;
        } catch (Exception e) {
            e.printStackTrace();
        }
    return null;}
    public List<Course> allCourses(){
        try {
            Session ss= HibernateUtil.getSessionFactory().openSession();
            List<Course>theCourses=ss.createQuery("select theCourse from Course theCourse").list();
            ss.close();
            return theCourses;
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    
    }
    
}
