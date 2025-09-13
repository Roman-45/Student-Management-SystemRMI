/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package service;

import java.rmi.Remote;
import java.util.List;
import java.rmi.RemoteException;
import modal.Faculty;

/**
 *
 * @author JONATHAN
 */
public interface FacultyService extends Remote{
    Faculty recordFaculty(Faculty deanObj) throws RemoteException;
    List<Faculty> allFacultys() throws RemoteException;
    
}
