package model.server;

import java.io.*;
import java.net.*;
import java.util.LinkedList;
import java.util.Properties;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.locks.ReentrantLock;

public class ChatServer {

    private static int port;

    private static LinkedList<ClientHandler> clients = new LinkedList<>();
    private static ReentrantLock lock = new ReentrantLock();
    private static ExecutorService pool = Executors.newFixedThreadPool(10);

    public static void main(String[] args){

        try {
            Properties props = new Properties();
            props.load(new FileInputStream("connection.properties"));

            port = Integer.parseInt(props.getProperty("PORT"));

            ServerSocket serverSocket = new ServerSocket(port);
            System.out.println("Server läuft...");

            while (true) {

                ClientHandler client = new ClientHandler(serverSocket.accept());

                lock.lock();
                try {
                    clients.add(client);
                } finally {
                    lock.unlock();
                }

                // 🔥 statt new Thread(...)
                pool.execute(client);
            }
        } catch (IOException | NumberFormatException e) {
            e.printStackTrace();
        }
    }

    public static void broadcast(String message) {
        lock.lock();
        try {
            for (ClientHandler client : clients) {
                client.send(message);
            }
        } finally {
            lock.unlock();
        }

        saveToFile(message);
    }

    public static void remove(ClientHandler client) {
        lock.lock();
        try {
            clients.remove(client);
        } finally {
            lock.unlock();
        }
    }

    private static void saveToFile(String message) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("chatlog.txt", true))) {
            writer.write(message);
            writer.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}