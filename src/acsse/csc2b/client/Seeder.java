package acsse.csc2b.client;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class Seeder implements Runnable {

	 //declaring variable

	public int getleecherport;
	public InetAddress getleecheraddress;
	DatagramSocket SeederSocket;

	public String dir= "data/Seeder";
	public String saveF = "data/Seeder/filelist";
	File des = new File(dir);

	/**
	  * parameterless Constructor
	  */
	public Seeder(){

	};
	/**
	 * function to connect to peer
	 */
	@Override
	public void run() {

		try {
			 InetAddress localHost = InetAddress.getByName("localhost");
			DatagramSocket SeederSocket = new DatagramSocket(1000,localHost);
			System.out.println("seeder waiting for leecher on port: 1000, adress : localhost");
			byte[] receiveData = new byte[1024];

			// Accepting messages and responding

				DatagramPacket receiveP = new DatagramPacket(receiveData,receiveData.length);
				SeederSocket.receive(receiveP);
				System.out.println("connection Established,");
				String greeting = new String(receiveP.getData());
				System.out.println(greeting);
				// get leecher addres and port
				getleecherport= receiveP.getPort();
				getleecheraddress = receiveP.getAddress();
		} catch (SocketException e) {

			System.out.println("no connection Established");
		} catch (IOException e) {

			System.out.println("Packet not Received");
		}
		finally {

		};

	};

	/**
	 * function to add files and save path
	 */
  public void saveFile(String Filepath){
	   File file = new File(Filepath);
	   File source = new File(Filepath);
	  // check if the file exists
	   if (!file.exists()) {
	        System.out.println("ERROR: File does not exist -> " + Filepath);
	        return;
	    }
	   String fileName =file.getName();

	  try {
		  BufferedWriter Bw = new BufferedWriter(new FileWriter(saveF,true));
		  Bw.write(fileName);
			Bw.newLine();
			Bw.flush();

	  }catch(IOException e)
	  {
		  System.out.println("File not found");
	  }
	  copyfile(source,des);
  }

  /**
   * function to copy and send file
   * @param source , source of file
   * @param des, destination of file
   */
  public void copyfile(File source , File des) {
	  try {
	  InputStream in = new FileInputStream(source);
	  OutputStream out = new FileOutputStream(des);

	  byte[] buffer = new byte[2060];
	  int length;
	  while((length =in.read(buffer))>0) {
		  out.write(buffer,0,length);
	  }

  }catch(IOException e) {
	  System.out.println("");};
  }
/**
 * function to load saved files
 * @return  list of files saved
 */
  public List<String> loadFiles(){

	  List<String>files = new ArrayList<>();
	  File file = new File(saveF);

	  if (file.exists()) {
          try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
              String line;
              while ((line = reader.readLine()) != null) {
                  files.add(line);
              }
          } catch (IOException e) {
              e.printStackTrace();
          }
      }
	  return files;
  }

/**
 * function to send list to client
 */
  public void sendlist() {

	  File filelist = new File("data/leecher/filelist.txt");
	  List<String> files = new ArrayList<>();
	  if (filelist.exists()) {

		  try (BufferedReader br = new BufferedReader(new FileReader(filelist))) {
              String line;
              while ((line = br.readLine()) != null) {
                  files.add(line);
              }
          } catch (FileNotFoundException e) {

			System.out.println("file not found");
		} catch (IOException e) {
			// TODO Auto-generated catch block
		System.out.println("invalid file");
		}

		  String respond = String.join("/n",files);
		  byte[] sendData = respond.getBytes();

		  InetAddress leecherAdress =getleecheraddress;
		  int leecherport =getleecherport;
		  DatagramPacket sendPacket = new DatagramPacket(sendData,sendData.length,leecherAdress,leecherport);
		  try {
			SeederSocket.send(sendPacket);
			System.out.println("files sent to client");
		} catch (IOException e) {

			System.out.println("could not send Packet");
		}

	  }
  };
/**
 * main function for multithreading
 * @param args
 */

public static void main(String[] args)
{
	int connections = 0;

	Seeder conServer = new Seeder();
	Thread t = new Thread(conServer);
	t.start();
}
  };
