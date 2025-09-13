/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package dao;

import java.util.*;
import modal.Department;
import org.hibernate.Session;

/**
 *
 * @author JONATHAN
 */
public class DepartmentDao {
    public Department registerDepartment(Department theDepartment){
        try {
            
            Session ss=HibernateUtil.getSessionFactory().openSession();
            ss.save(theDepartment);
            ss.beginTransaction().commit();
            ss.close();
            return theDepartment;
        } catch (Exception e) {
            e.printStackTrace();
        }
    return null;}
    public List<Department> allDepartments(){
        try {
            Session ss= HibernateUtil.getSessionFactory().openSession();
            List<Department>theDepartments=ss.createQuery("select theDepartment from Department theDepartment").list();
            ss.close();
            return theDepartments;
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    
    }
    
}
