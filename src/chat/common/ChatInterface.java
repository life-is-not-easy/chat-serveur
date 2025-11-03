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
public interface ChatInterface extends Remote {
    void registerClient(InterfaceClient client)
            throws RemoteException;
    void broadcastMessage(String message)
            throws RemoteException;
    
}
