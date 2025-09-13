/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package service.implementation;

import dao.StudentDao;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.List;
import modal.Student;
import service.StudentService;

/**
 *
 * @author JONATHAN
 */
public class StudentServiceImpl extends UnicastRemoteObject implements StudentService{
    public StudentServiceImpl() throws RemoteException{}
//initialization and declaration
    StudentDao dao=new StudentDao();
    @Override
    public Student recordStudent(Student deanObj) throws javassist.tools.rmi.RemoteException {
        return dao.registerStudent(deanObj);
    }

    @Override
    public List<Student> allStudents() throws javassist.tools.rmi.RemoteException {
            return dao.allStudents();
    }

    
    
}
