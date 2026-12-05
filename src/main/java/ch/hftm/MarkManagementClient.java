package ch.hftm;

import ch.hftm.MarkManagementServer.UpdateMarkResult;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

import ch.hftm.MarkManagementServer.RequestType;
import ch.hftm.data.Course;
import ch.hftm.data.Semester;
import ch.hftm.data.User;

public class MarkManagementClient implements AutoCloseable {

	private Socket socket;
	private ObjectOutputStream out;
	private ObjectInputStream in;

	public MarkManagementClient(String hostname, int port) throws IOException {
		socket = new Socket(hostname, port);
		out = new ObjectOutputStream(socket.getOutputStream());
		out.flush();
		in = new ObjectInputStream(socket.getInputStream());
	}

	public synchronized User getUser(String username) {

		try {
			out.writeObject(RequestType.GET_USER);
			out.writeObject(username);
			out.flush();
			out.reset();
			return (User) in.readObject();
		} catch (Exception e) {
			System.out.println("Fehler beim Abrufen des Benutzers: " + e.getMessage());
			return null;
		}
	}

	public synchronized void setCurrentSemesterId(int userId, int semesterId) {

		try {
			out.writeObject(RequestType.SET_CURRENT_SEMESTER);
			out.writeInt(userId);
			out.writeInt(semesterId);
			out.flush();
			out.reset();
		} catch (Exception e) {
			System.out.println("Fehler beim speichern des aktuellen Semesters: " + e.getMessage());

		}

	}

	public synchronized UpdateMarkResult updateMark(
			int markId, String exam, double mark, double weight) throws IOException, ClassNotFoundException {
		out.writeObject(RequestType.UPDATE_MARK);
		out.writeInt(markId);
		out.writeObject(exam);
		out.writeDouble(mark);
		out.writeDouble(weight);
		out.flush();
		out.reset();

		return (UpdateMarkResult) in.readObject();
	}

	public synchronized User saveSemester(Semester semester, int userId) {
		try {
			out.writeObject(RequestType.SAVE_SEMESTER);
			out.writeObject(semester);
			out.writeInt(userId);
			out.flush();
			out.reset();
			return (User) in.readObject();
		} catch (Exception e) {
			System.out.println("Fehler beim Speichern des Semesters: " + e.getMessage());
			return null;
		}
	}

	public synchronized User deleteSemester(int semesterId, int userId) {
		try {
			out.writeObject(RequestType.DELETE_SEMESTER);
			out.writeInt(semesterId);
			out.writeInt(userId);
			out.flush();
			out.reset();
			return (User) in.readObject();
		} catch (Exception e) {
			System.out.println("Fehler beim Löschen des Semesters: " + e.getMessage());
			return null;
		}
	}

	public synchronized User saveCourse(Course course, int semesterId, int userId) {
		try {
			out.writeObject(RequestType.SAVE_COURSE);
			out.writeObject(course);
			out.writeInt(semesterId);
			out.writeInt(userId);
			out.flush();
			out.reset();
			return (User) in.readObject();
		} catch (Exception e) {
			System.out.println("Fehler beim Speichern des Kurses: " + e.getMessage());
			return null;
		}
	}

	public synchronized User deleteCourse(int courseId, int userId) {
		try {
			out.writeObject(RequestType.DELETE_COURSE);
			out.writeInt(courseId);
			out.writeInt(userId);
			out.flush();
			out.reset();
			return (User) in.readObject();
		} catch (Exception e) {
			System.out.println("Fehler beim Löschen des Kurses: " + e.getMessage());
			return null;
		}
	}

	@Override
	public void close() throws Exception {
		socket.close();
	}

}