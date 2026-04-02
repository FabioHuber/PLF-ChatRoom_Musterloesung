package controller;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import model.client.ClientThread;
import model.client.MessageObserver;

public class ChatController implements MessageObserver {

    @FXML
    private TextArea chatArea;

    @FXML
    private TextField inputField;

    private ClientThread clientThread;

    @FXML
    public void initialize() {
        clientThread = new ClientThread();
        clientThread.addObserver(this);

        new Thread(clientThread).start();
    }

    @Override
    public void onMessageReceived(String message) {
        Platform.runLater(() ->
                chatArea.appendText(message + "\n"));
    }

    @FXML
    private void sendMessage() {
        String text = inputField.getText();
        if (!text.isEmpty()) {
            clientThread.send(text);
            inputField.clear();
        }
    }
}