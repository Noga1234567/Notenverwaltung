package ch.hftm;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.ServerSocket;
import java.net.Socket;

import ch.hftm.data.Course;
import ch.hftm.data.Mark;
import ch.hftm.data.Semester;
import ch.hftm.data.User;

public class MarkManagementServer {
    
    public static void main(String[] args) {
        new MarkManagementServer();
    }

    public MarkManagementServer() {
        int port = 1234;

        try (ServerSocket server = new ServerSocket(port)){
            System.out.println("Server ist am Laufen");
            User user = DBAccess.reload(1);
            if (user != null) {
                System.out.println(user.getId() + " " + user.getUsername());
                for (Semester sem : user.getSemester()) {
                    System.out.println(sem.getId() + " " + sem.getName());

                    for (Course course : sem.getCourses()) {
                        System.out.println(course.getId() + " " + course.getNumber() + " " + course.getName());

                        for (Mark mark : course.getMarks()) {
                            System.out.println(mark.getId() + " " + mark.getExam() + " " + mark.getMark() + " " + mark.getWeight());
                        }
                    }
                }
            }
            while(true){
                Socket socket = server.accept();
                ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
                ObjectInputStream in = new ObjectInputStream(socket.getInputStream());
                
                String request = (String) in.readObject();
                String username = (String) in.readObject();
                int userId = DBAccess.findUserIdByUsername(username);
                System.out.println("Received request: " + request);
                User u = DBAccess.reload(userId);
                out.writeObject(u);
                out.flush();
               
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static User getBenutzer(String benutzername) {
        return null;
    }
}
