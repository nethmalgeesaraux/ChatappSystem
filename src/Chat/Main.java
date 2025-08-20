/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Chat;

/**
 *
 * @author User
 */
public class Main {
     public static void main(String[] args) {
        ChatController controller = ChatController.getInstance();
       
        Kamal kamal = new Kamal();
        Nimal nimal = new Nimal();
        Suman suman = new Suman();
       // Sunil sunil = new Sunil();
       
        kamal.setVisible(true);
        nimal.setVisible(true);
        suman.setVisible(true);
       // sunil.setVisible(true);
    }
    
}
