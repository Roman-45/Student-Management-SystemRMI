/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package service.implementation;

import dao.FacultyDao;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.List;
import modal.Faculty;
import service.FacultyService;

/**
 *
 * @author JONATHAN
 */
public class FacultyServiceImpl extends UnicastRemoteObject implements FacultyService{
    public FacultyServiceImpl() throws RemoteException{}
    FacultyDao dao =new FacultyDao();
    @Override
    public Faculty recordFaculty(Faculty deanObj) throws javassist.tools.rmi.RemoteException {
        return dao.registerFaculty(deanObj);
    }

    @Override
    public List<Faculty> allFacultys() throws javassist.tools.rmi.RemoteException {
        return dao.allFacultys();
    }
    
    
}
