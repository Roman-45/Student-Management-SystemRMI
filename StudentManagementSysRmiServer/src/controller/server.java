/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controller;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import service.implementation.CourseServiceImpl;
import service.implementation.DeanServiceImpl;
import service.implementation.DepartmentServiceImpl;
import service.implementation.FacultyServiceImpl;
import service.implementation.StudentServiceImpl;

/**
 *
 * @author JONATHAN
 */
public class server {
    public static void main(String[] args) {
        try {
            //set properties
            System.setProperty("java.rmi.server.hostname", "127.0.0.1");
            Registry theRegistry=LocateRegistry.createRegistry(7000);
            theRegistry.rebind("dean",new DeanServiceImpl());
            theRegistry.rebind("student",new StudentServiceImpl());
            theRegistry.rebind("faculty",new FacultyServiceImpl());
            theRegistry.rebind("dep",new DepartmentServiceImpl());
            theRegistry.rebind("course",new CourseServiceImpl());
            System.out.println("Server is running on port 7000!!!!! wallah");
            Thread.currentThread().join();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
}
