/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package dao;

import java.util.*;
import modal.Dean;
import org.hibernate.Session;

/**
 *
 * @author JONATHAN
 */
public class DeanDao {
    public Dean registerDean(Dean theDean){
        try {
            
            Session ss=HibernateUtil.getSessionFactory().openSession();
            ss.save(theDean);
            ss.beginTransaction().commit();
            ss.close();
            return theDean;
        } catch (Exception e) {
            e.printStackTrace();
        }
    return null;}
    public List<Dean> allDeans(){
        try {
            Session ss= HibernateUtil.getSessionFactory().openSession();
            List<Dean>theDeans=ss.createQuery("select theDean from Dean theDean").list();
            ss.close();
            return theDeans;
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    
    }
    
}
