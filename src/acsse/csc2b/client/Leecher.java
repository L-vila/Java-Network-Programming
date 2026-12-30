package acsse.csc2b.client;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.Arrays;
import java.util.List;

public class Leecher {
 /**
  * parameterless Constructor
  */

	public Leecher() {

	};
	/**
	 * function to connect to peer and send message
	 *
	 */
	public void sendmessage(String Adress,int port,String msg){

		try {
			DatagramSocket leecher = new DatagramSocket();
			InetAddress IPAddres = InetAddress.getByName(Adress);

			// send greeting
			String greet =msg;
			byte[] sendData = greet.getBytes();
			DatagramPacket sendPacket = new DatagramPacket(sendData,sendData.length,IPAddres,port);
			leecher.send(sendPacket);
			System.out.println(greet);
			leecher.close();
		}
		 catch (UnknownHostException e) {

				System.out.println("localhost not found");
			}
		 catch (SocketException e) {

			System.out.println("could not assign port");
		} catch (IOException e) {

			System.out.println("Packet not Sent");
		}

	};
	/**
	 * function to Receive message
	 *
	 */
	public void Receivemessage(String Adress,int port) {
		byte[] buffer = new byte[2046];
		DatagramPacket receivePacket = new DatagramPacket(buffer,buffer.length);

		try {
			DatagramSocket leecher = new DatagramSocket();
			InetAddress IPAddres = InetAddress.getByName(Adress);
		// get list of available files
			leecher.receive(receivePacket);
			int length = receivePacket.getLength();
			String recrived = new String(buffer,0,length);
			List<String> response = Arrays.asList(recrived.split("\n"));

			System.out.println(response);

			leecher.close();

		} catch (SocketException e) {
			System.out.println("could not assign port");

		} catch (UnknownHostException e) {

			System.out.println("localhost not found");
		} catch (IOException e) {
			//
			System.out.println("packet not received");
		}

	};
}
