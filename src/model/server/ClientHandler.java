package model.server;

import java.io.*;
import java.net.Socket;
import model.server.ChatServer;

public class ClientHandler implements Runnable {

    private Socket socket;
    private BufferedReader br;
    private BufferedWriter bw;

    public ClientHandler(Socket socket) throws IOException {
        this.socket = socket;

        br = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        bw = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
    }

    @Override
    public void run() {
        try {
            String msg;
            while ((msg = br.readLine()) != null) {
                ChatServer.broadcast(msg);
            }
        } catch (IOException e) {
            System.out.println("Client disconnected");
        } finally {
            ChatServer.remove(this);
        }
    }

    public void send(String message) {
        try {
            bw.write(message);
            bw.newLine();
            bw.flush();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}