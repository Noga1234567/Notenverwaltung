package ch.hftm;

import java.net.ServerSocket;
import java.net.Socket;

import ch.hftm.data.User;

public class MarkManagementServer {
    
    public static void main(String[] args) {
        new MarkManagementServer();
    }

    public MarkManagementServer() {
        int port = 1234;

        try (ServerSocket server = new ServerSocket(port)){
            System.out.println("Server ist am Laufen");
            while(true){
                Socket socket = server.accept();
                // sayHelloClient(socket);
                socket.close();
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static User getBenutzer(String benutzername) {
        return null;
    }
}
