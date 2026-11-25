package ch.hftm;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.ServerSocket;
import java.net.Socket;

import ch.hftm.data.User;

public class MarkManagementServer {

    public enum RequestType {
        GET_USER;
    }
    
    public static void main(String[] args) {
        new MarkManagementServer();
    }

    public MarkManagementServer() {
        int port = 1234;

        try (ServerSocket server = new ServerSocket(port)){
            System.out.println("Server ist am Laufen");
            while(true){
                Socket socket = server.accept();
                new Thread(() -> handleRequest(socket)).start();//mehrere gleichzeitige Anfragen
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void handleRequest(Socket socket) {
        try (socket) {

            ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
            out.flush();
            ObjectInputStream in = new ObjectInputStream(socket.getInputStream());

            while (true) {
                RequestType request = (RequestType) in.readObject();

                switch (request) {
                    case GET_USER:
                        String username = (String) in.readObject();
                        out.writeObject(getUser(username));
                        break;
                    default:
                        System.out.println("Unbekannter Request: " + request);
                }
                out.flush();
                out.reset();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private User getUser(String username) {
        int userId = DBAccess.findUserIdByUsername(username);
        return DBAccess.reload(userId);
    }
}
