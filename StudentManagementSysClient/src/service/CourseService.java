/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package service;

import java.rmi.Remote;
import java.util.List;
import java.rmi.RemoteException;
import modal.Course;

/**
 *
 * @author JONATHAN
 */
public interface CourseService extends Remote{
    Course recordCourse(Course deanObj) throws RemoteException;
    List<Course> allCourses() throws RemoteException;
    
}
