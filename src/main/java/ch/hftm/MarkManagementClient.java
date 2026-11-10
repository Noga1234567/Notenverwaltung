package ch.hftm;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class MarkManagementClient {
    
    public MarkManagementClient() {
        String hostname = "localhost"; 
        int port = 1234;

        try {
            Socket socket = new Socket(hostname,port);

			// Stream lesend vom Server
			BufferedReader fromServer = new BufferedReader(new InputStreamReader(socket.getInputStream()));
			// Stream schreibend an Server
			PrintWriter toServer = new PrintWriter(socket.getOutputStream(), true);
			// Tastatur-Stream lesend
			BufferedReader fromCommand = new BufferedReader(new InputStreamReader(System.in));

			// Konversation mit Client
			System.out.print("Anfrage an Server " + hostname + ":" + port + "  ");
			String antwort = fromServer.readLine();
			System.out.print("\n" + antwort);
			String senden = fromCommand.readLine();
			toServer.println(senden);
			antwort = fromServer.readLine();
			System.out.println(antwort);
			antwort = fromServer.readLine();
			System.out.println(antwort);
            antwort = fromServer.readLine();
			System.out.println(antwort);

			socket.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
