package accse.csc2b.server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
public class ImageServer {

	private ServerSocket server;
	private boolean running;

	public ImageServer(int port) {
		try {
			server = new ServerSocket(port);
			running = true;
			startServer();
		} catch(IOException e) {
			e.printStackTrace();
		}
	}

	/**
	 * start server
	 */
	private void startServer() {
		System.out.println("Starting the server...");
		while(running) {
			try {
				Socket incomingCon = server.accept();
				System.out.println("New Client Connected");
				ImageRequestHandler imgHandler = new ImageRequestHandler(incomingCon);
				Thread t = new Thread(imgHandler);
				t.start();
			}
			catch(IOException e)
			{
				e.printStackTrace();
			}
		}
	}
	/**
	 *  function to Start program
	 * @param args
	 */
	public static void main(String[] args) {
		ImageServer s = new ImageServer(5432);
	}
}
