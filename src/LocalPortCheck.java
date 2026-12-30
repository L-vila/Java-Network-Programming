import java.io.IOException;
import java.net.*;
import java.net.Socket;
import java.net.UnknownHostException;

public class LocalPortCheck {

	public static void main(String[] args) throws IOException {

	//declaring variables
		Socket connection = null;

		//for loop to go through the port numbers

		for (int i=1;i<65535;i+=5) {

		//try catch for socket connection

	 try {
		 connection = new Socket("localhost", i);

	 } catch (UnknownHostException e) {

	} catch (IOException e) {

		 System.out.println("could not connect to port : " + i);
	}
	 finally {
		 if (connection != null) {
			 System.out.println("....");
			 System.out.println("program connected to localhost port : " + i);
			 System.out.println("Local port of the connection : "  + connection.getLocalPort());
			 System.out.println("Remote port of the connection : " + connection.getPort() );

			 connection.close();
		 }
	 }
		}
		System.out.println(" ");
		 System.out.println("The computer IP Address is : " + InetAddress.getLocalHost() );
	}

}
