package csc2b.server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class MusicServer
{

	private ServerSocket server;
	private boolean running;

	/**
	 * construct for server
	 *
	 */
	public MusicServer() {

		try {
			System.out.println("Server up an Running");
			server = new ServerSocket(2024);
			StartServer();

		} catch (IOException e) {

			System.out.println("could not create server socket");
		} finally
		{
			if(server!=null) {
				try {
					server.close();
				} catch (IOException e) {

				System.out.println("could not close connection");
				}
			}
		}

	};
	/**
	 * function for multithreading
	 *
	 */
	public void StartServer() {

		try {
			Socket incconnectinon = server.accept();
			System.out.println("New Client Connected");
			MusicHandler M = new MusicHandler(incconnectinon);
			Thread t = new Thread(M);
			t.start();
		} catch (IOException e) {

			System.out.println("OOPS could not Establish Connection");
		}

	};
	public static void main(String[] args)
	{
		try {
		MusicServer s = new MusicServer();
		}catch(Exception e) {
			e.printStackTrace();
		}
	}

}
