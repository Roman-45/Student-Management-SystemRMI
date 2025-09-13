/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package service;

import java.rmi.Remote;
import java.util.List;
import java.rmi.RemoteException;
import modal.Dean;

/**
 *
 * @author JONATHAN
 */
public interface DeanService extends Remote{
    Dean recordDean(Dean deanObj) throws RemoteException;
    List<Dean> allDeans() throws RemoteException;
    
}
