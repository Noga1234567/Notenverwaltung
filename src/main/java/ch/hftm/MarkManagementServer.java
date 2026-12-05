package ch.hftm;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.net.ServerSocket;
import java.net.Socket;
import java.sql.SQLException;

import ch.hftm.data.Course;
import ch.hftm.data.Semester;
import ch.hftm.data.User;

public class MarkManagementServer {

    public enum RequestType {
        GET_USER,
        UPDATE_MARK,
        SET_CURRENT_SEMESTER,
        SAVE_SEMESTER,
        DELETE_SEMESTER,
        SAVE_COURSE,
        DELETE_COURSE,
    }

    public record UpdateMarkResult(User user, String error) implements Serializable {
    }
    private UpdateMarkResult updateMark(
            User activeUser, int markId, String exam, double mark, double weight
    ) {
        if (activeUser == null) {
            return new UpdateMarkResult(null, "Bitte zuerst anmelden.");
        }

        if (!Double.isFinite(mark) || mark < 1 || mark > 6) {
            return new UpdateMarkResult(null, "Die Note muss zwischen 1 und 6 liegen.");
        }

        if (!Double.isFinite(weight) || weight <= 0) {
            return new UpdateMarkResult(null, "Die Gewichtung muss grösser als 0 sein.");
        }

        try {
            int userId = activeUser.getId();

            if (!DBAccess.saveMark(userId, markId, exam, mark, weight)) {
                return new UpdateMarkResult(null, "Die Note wurde nicht gefunden.");
            }

            User updatedUser = DBAccess.reload(userId);
            if (updatedUser == null) {
                return new UpdateMarkResult(
                        null, "Die Note wurde gespeichert. Bitte melde dich erneut an."
                );
            }

            return new UpdateMarkResult(updatedUser, null);
        } catch (SQLException e) {
            System.err.println("Fehler beim Speichern der Note: " + e.getMessage());
            return new UpdateMarkResult(null, "Die Note konnte nicht gespeichert werden.");
        }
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

            User activeUser = null;

            while (true) {
                RequestType request = (RequestType) in.readObject();

                switch (request) {
                    case GET_USER -> {
                        String username = (String) in.readObject();
                        activeUser = getUser(username);
                        out.writeObject(activeUser);
                    }
                    case UPDATE_MARK -> {
                        int markId = in.readInt();
                        String exam = (String) in.readObject();
                        double mark = in.readDouble();
                        double weight = in.readDouble();

                        out.writeObject(updateMark(activeUser, markId, exam, mark, weight));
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
