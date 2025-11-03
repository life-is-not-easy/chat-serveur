/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.chat.serveur;

import chat.common.ChatInterface;
import chat.common.InterfaceClient;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author life
 */
public class Serveur extends UnicastRemoteObject implements ChatInterface {
    private final List<InterfaceClient> clients;

    protected Serveur() throws RemoteException {
        clients = new ArrayList<>();
    }

    @Override
    public synchronized void registerClient(InterfaceClient client) throws RemoteException {
        clients.add(client);
        System.out.println(client.getName() + " est connecté.");
        broadcastMessage("** " + client.getName() + " a rejoint le chat **");
    }
     @Override
    public synchronized void broadcastMessage(String message) throws RemoteException {
        System.out.println("Message diffusé : " + message);
        for (InterfaceClient client : clients) {
            client.receiveMessage(message);
        }
    }

    public static void main(String[] args) {
        try {
            // Démarre le registre RMI
            Registry registry = LocateRegistry.createRegistry(1099);
            Serveur server = new Serveur();
            registry.rebind("ChatService", server);
            System.out.println("Serveur de chat RMI démarré !");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
