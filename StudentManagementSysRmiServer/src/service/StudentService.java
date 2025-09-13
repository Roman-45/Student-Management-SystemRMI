/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package service;

import java.rmi.Remote;
import java.util.List;
import java.rmi.RemoteException;
import modal.Student;

/**
 *
 * @author JONATHAN
 */
public interface StudentService extends Remote{
    Student recordStudent(Student deanObj) throws RemoteException;
    List<Student> allStudents() throws RemoteException;
    
}
