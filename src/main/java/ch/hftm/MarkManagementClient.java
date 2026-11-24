package ch.hftm;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.PrintWriter;
import java.net.Socket;

import ch.hftm.data.User;

public class MarkManagementClient {

	private Socket socket;
	private ObjectOutputStream out;
	private ObjectInputStream in;

	public MarkManagementClient(String hostname, int port) {

		try {
			socket = new Socket(hostname, port);
			out = new ObjectOutputStream(socket.getOutputStream());
			in = new ObjectInputStream(socket.getInputStream());


		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public synchronized User getUser(String username) {

		try {
			out.writeObject("GET_USER");
			out.writeObject(username);
			out.flush();

			return (User) in.readObject();
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}

	}

}