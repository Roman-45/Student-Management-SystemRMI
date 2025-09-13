/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package service.implementation;

import dao.DepartmentDao;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.List;
import modal.Department;
import service.DepartmentService;

/**
 *
 * @author JONATHAN
 */
public class DepartmentServiceImpl extends UnicastRemoteObject implements DepartmentService{
    public DepartmentServiceImpl() throws RemoteException{}
    DepartmentDao dao =new DepartmentDao();
    @Override
    public Department recordDepartment(Department deanObj) throws javassist.tools.rmi.RemoteException {
        return dao.registerDepartment(deanObj);
    }

    @Override
    public List<Department> allDepartments() throws javassist.tools.rmi.RemoteException {
        return dao.allDepartments();
    }
    
    
}
