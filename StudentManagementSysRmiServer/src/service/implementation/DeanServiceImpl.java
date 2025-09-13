/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package service.implementation;

import dao.DeanDao;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.List;
import modal.Dean;
import service.DeanService;

/**
 *
 * @author JONATHAN
 */
public class DeanServiceImpl extends UnicastRemoteObject implements DeanService{
    public DeanServiceImpl() throws RemoteException{}
    DeanDao dao =new DeanDao();
    @Override
    public Dean recordDean(Dean deanObj) throws javassist.tools.rmi.RemoteException {
        return dao.registerDean(deanObj);
    }

    @Override
    public List<Dean> allDeans() throws javassist.tools.rmi.RemoteException {
        return dao.allDeans();
    }
    
    
}
