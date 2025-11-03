/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package chat.common;

import java.rmi.Remote;
import java.rmi.RemoteException;

/**
 *
 * @author life
 */
public interface InterfaceClient extends Remote {
     void receiveMessage(String message)
             throws RemoteException;
    String getName()
            throws RemoteException;
    
}
