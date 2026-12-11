package ch.hftm;

import java.io.EOFException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.ServerSocket;
import java.net.Socket;

import ch.hftm.data.Course;
import ch.hftm.data.Mark;
import ch.hftm.data.Semester;
import ch.hftm.data.User;

public class MarkManagementServer {

    public enum RequestType {
        GET_USER,
        SET_CURRENT_SEMESTER,
        SAVE_SEMESTER,
        DELETE_SEMESTER,
        SAVE_COURSE,
        DELETE_COURSE,
        SAVE_MARK,
        DELETE_MARK
    }

    public static void main(String[] args) {
        new MarkManagementServer();
    }

    public MarkManagementServer() {
        int port = 1234;

        try (ServerSocket server = new ServerSocket(port)) {
            System.out.println("Server is running on port " + port);
            while (true) {
                Socket socket = server.accept();
                new Thread(() -> handleRequest(socket)).start();// mehrere gleichzeitige Anfragen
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

            User activeUser = null;

            while (true) {
                RequestType request = (RequestType) in.readObject();

                switch (request) {
                    case GET_USER -> {
                        String username = (String) in.readObject();
                        activeUser = getUser(username);
                        out.writeObject(activeUser);
                    }
                    case SET_CURRENT_SEMESTER -> {
                        int userId = in.readInt();
                        int semesterId = in.readInt();
                        DBAccess.setCurrentSemester(userId, semesterId);
                    }
                    case SAVE_SEMESTER -> {
                        Semester semester = (Semester) in.readObject();
                        int userId = in.readInt();
                        out.writeObject(DBAccess.saveSemester(semester, userId));
                    }
                    case DELETE_SEMESTER -> {
                        int semesterId = in.readInt();
                        int userId = in.readInt();
                        out.writeObject(DBAccess.deleteSemester(semesterId, userId));
                    }
                    case SAVE_COURSE -> {
                        Course course = (Course) in.readObject();
                        int semesterId = in.readInt();
                        int userId = in.readInt();
                        out.writeObject(DBAccess.saveCourse(course, semesterId, userId));
                    }
                    case DELETE_COURSE -> {
                        int courseId = in.readInt();
                        int userId = in.readInt();
                        out.writeObject(DBAccess.deleteCourse(courseId, userId));
                    }
                    case SAVE_MARK -> {
                        Mark mark = (Mark) in.readObject();
                        int courseId = in.readInt();
                        int userId = in.readInt();
                        out.writeObject(DBAccess.saveMark(mark, courseId, userId));
                    }
                    case DELETE_MARK -> {
                        int markId = in.readInt();
                        int userId = in.readInt();
                        out.writeObject(DBAccess.deleteMark(markId, userId));
                    }
                }

                out.flush();
                out.reset();
            }

        } catch (EOFException e) {
            System.out.println("Client disconnected");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private User getUser(String username) {
        int userId = DBAccess.findUserIdByUsername(username);
        return DBAccess.reload(userId);
    }
}
