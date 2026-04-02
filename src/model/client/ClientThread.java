package model.client;

import java.io.*;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

public class ClientThread implements Runnable {

    private Socket socket;
    private BufferedReader br;
    private BufferedWriter bw;

    private List<MessageObserver> observers = new ArrayList<>();

    public void addObserver(MessageObserver observer) {
        observers.add(observer);
    }

    public void removeObserver(MessageObserver observer) {
        observers.remove(observer);
    }

    private void notifyObservers(String message) {
        for (MessageObserver obs : observers) {
            obs.onMessageReceived(message);
        }
    }

    private Socket connect() throws IOException {
        Properties props = new Properties();
        props.load(new FileInputStream("connection.properties"));

        int port = Integer.parseInt(props.getProperty("PORT"));
        String host = props.getProperty("HOST");

        return new Socket(host, port);
    }

    @Override
    public void run() {
        try {
            socket = connect();

            br = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            bw = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));

            String msg;
            while ((msg = br.readLine()) != null) {
                notifyObservers(msg); // 🔥 KEIN UI
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void send(String message) {
        try {
            if (bw != null) {
                bw.write(message);
                bw.newLine();
                bw.flush();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}