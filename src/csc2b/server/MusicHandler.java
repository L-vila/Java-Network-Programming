package csc2b.server;

import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.StringTokenizer;

public class MusicHandler implements Runnable {
	// declaring variables
	private Socket incconnection;
	private PrintWriter pw;
	private BufferedReader br;
	private InputStream is;
	private OutputStream os;
	private DataOutputStream dos;
	private DataInputStream dis;
	/**
	 * constructor with one parameter
	 * @param connection , for the socket connection
	 */
	public MusicHandler(Socket connection) {

		this.incconnection = connection;

		try {
			is =incconnection.getInputStream();
			os = incconnection.getOutputStream();
			pw = new PrintWriter(os);
			br = new BufferedReader(new InputStreamReader(is));
			dos = new DataOutputStream(os);
			dis = new DataInputStream(is);
		} catch (IOException e) {

			System.out.println("Could not Connect");
		}

	}

	@Override
	public void run() {
			System.out.println("now taking client requests");
			//String req ="MUSICIN";
		 boolean  processing = true;
		 while(processing) {
			  try {
				String req = br.readLine();
				System.out.println(req);

				switch(req) {

				case "MUSICIN":

					String msg;
					String user;
					String pass;
					pw.println("Request received, checking credentials");
					pw.flush();
					user= br.readLine();
					 pw.println("username received, checking for match");
					 pw.flush();
					 pass =br.readLine();

					 boolean res = matchLogin(user,pass);
					 if(res == true) {
						 pw.println("Match");

					 } else {

						 pw.println("incorrect credentials, please try again");

					 }
					     pw.flush();
					break;
				// send list to client
				case "LIST":
					pw.println(getFileList());
					pw.flush();
					break;
				case "MUSICDOWN":
					pw.println("Request received, checking credentials");
					pw.flush();
					String res1 = idToFileName( br.readLine());
				    pw.println(res1);
				    pw.flush();
				    // send files to client
				       br.readLine();
				       File filesend =new File("data/server/"+ res1 );
				       FileInputStream fis = new FileInputStream(filesend);
					   pw.println("OK "+filesend.length());
				       pw.flush();

				       byte [] buffer =new byte[2080];
				       int n;
				       while((n=fis.read(buffer))!=-1) {
				    	   dos.write(buffer,0,n);
				       }
				      dos.flush();
				      fis.close();
				      System.out.println("file sent");
					break;

				case "MUSICOUT":
					pw.println("Logging out");
					pw.flush();
					try {if (incconnection!=null)
					{
						incconnection.close();
						is.close();
						os.close();
						pw.close();
						br.close();
						dis.close();
						dos.close();
					}
					} catch (IOException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
					break;
				}
			} catch (IOException e) {

				System.out.println("could not read line");
			}

		 }
	}

	private boolean matchLogin(String userN, String passW)
	{
		boolean found = false;
		userN = userN.trim();
	    passW = passW.trim();
		//Code to search users.txt file for match with userN and passW.
		File userFile = new File("data/server/Users.txt"/*OMITTED - Enter file location*/);
		try
		{
		    Scanner scan = new Scanner(userFile);
		    while(scan.hasNextLine()&&!found)
		    {
			String line = scan.nextLine().trim();
			String lineSec[] = line.split("\\s+");
		    System.out.println("Line read from file: '" + line + "'");
			//***OMITTED - Enter code here to compare user***
			  if (lineSec[0].trim().equals(userN) && lineSec[1].trim().equals(passW)) {
			        found = true;
			    }else {System.out.println("Line read from file: '" + line + "'");}

		    }
		    scan.close();
		}
		catch(IOException ex)
		{
		    System.out.println("file not found");
		}

		return found;
	}

	private ArrayList<String> getFileList()
	{
		ArrayList<String> result = new ArrayList<String>();

		//Code to add list text file contents to the arraylist.
		File lstFile = new File("data/server/Docs.txt"/*OMITTED - Enter file location*/);
		try
		{
			Scanner scan = new Scanner(lstFile);
       while(scan.hasNextLine())
       {
    	   String res  =scan.nextLine() ;
    	   result.add(res);
       }
			//***OMITTED - Read each line of the file and add to the arraylist***

			scan.close();
		}
		catch(IOException ex)
		{
			ex.printStackTrace();
		}

		return result;
	}

	private String idToFileName(String strID)
	{
		String result ="";

		//Code to find the file name that matches strID
		File lstFile = new File("data/server/Docs.txt"/*OMITTED - Enter file location*/);
    	try
    	{
    		Scanner scan = new Scanner(lstFile);

    		String line = "";
    		while(scan.hasNextLine())
    		{
    		line =scan.nextLine()	;
    		StringTokenizer st = new StringTokenizer(line);
    		String id = st.nextToken();
    		String fname = st.nextToken();
    		if(id.equals(strID)){
    			result = fname;

    		}
    		}
    		//***OMITTED - Read filename from file and search for filename based on ID***

    		scan.close();
    	}
    	catch(IOException ex)
    	{
    		ex.printStackTrace();
    	}
		return result;
	}

}
