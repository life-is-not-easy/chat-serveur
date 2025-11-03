/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.chat.client;
import chat.common.ChatInterface;
import chat.common.InterfaceClient;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;
import java.rmi.RemoteException;
import java.util.Scanner;


/**
 *
 * @author life
 */


public class ChatClient extends UnicastRemoteObject implements InterfaceClient {
    private final String name;
    private final ChatInterface chat;

    public ChatClient(String name, ChatInterface chat) throws RemoteException {
        this.name = name;
        this.chat = chat;
        chat.registerClient(this);
    }

    @Override
    public void receiveMessage(String message) throws RemoteException {
        System.out.println(message);
    }

    @Override
    public String getName() throws RemoteException {
        return name;
    }

    public static void main(String[] args) {
        try {
            Scanner sc = new Scanner(System.in);
            System.out.print("Entrez votre nom : ");
            String name = sc.nextLine();

            // Connexion au registre RMI
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);
            ChatInterface chat = (ChatInterface) registry.lookup("ChatService");

            ChatClient client = new ChatClient(name, chat);
            System.out.println("Connecté au chat. Tapez vos messages :");

            while (true) {
                String msg = sc.nextLine();
                chat.broadcastMessage(name + " : " + msg);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

