/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Chat;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author User
 */
public class ChatController {
    
    private static ChatController instance;
    private final List<Observer> observers = new ArrayList<>();
    private final DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");

    private ChatController() {}

    public static ChatController getInstance() {
        if (instance == null) {
            instance = new ChatController();
        }
        return instance;
    }

    public void registerObserver(Observer observer) {
        observers.add(observer);
    }

    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    public void broadcastMessage(String sender, String message) {
        String timestamp = LocalDateTime.now().format(timeFormatter);
        String formattedMessage = String.format("[%s] %s: %s", timestamp, sender, message);
        
        for (Observer observer : observers) {
            observer.receiveMessage(formattedMessage);
        }
    }
    
}
