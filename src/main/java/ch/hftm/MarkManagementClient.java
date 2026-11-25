package ch.hftm;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

import ch.hftm.MarkManagementServer.RequestType;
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

	@Override
	public void close() throws Exception {
		socket.close();
	}

}