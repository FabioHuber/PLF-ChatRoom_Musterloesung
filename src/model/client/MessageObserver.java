package model.client;

public interface MessageObserver {
    void onMessageReceived(String message);
}