package accse.csc2b.server;

import java.io.BufferedReader;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;
import java.util.StringTokenizer;

/**
 * server class
 */

public class ImageRequestHandler implements Runnable {

	private Socket incomingCon;
	private OutputStream os;
	private InputStream is;
	private PrintWriter pw;
	private BufferedReader br;
	private DataOutputStream dos;
	private DataInputStream dis;
	/**
	 *  class constructor
	 * @param s
	 */
	public ImageRequestHandler(Socket s)
	{
		this.incomingCon = s;
		try {
			os = incomingCon.getOutputStream();
			is = incomingCon.getInputStream();
			pw = new PrintWriter(os);
			br = new BufferedReader(new InputStreamReader(is));
			dos = new DataOutputStream(os);
			dis = new DataInputStream(is);
		}
		catch(IOException e)
		{
			e.printStackTrace();
		}
	}
	@Override
	public void run() {

		System.out.println("Handling client requests");
		boolean processing = true;

		try
		{
			while(processing)
			{
				String message = br.readLine();
				System.out.println("Message:" + message);
				StringTokenizer st = new StringTokenizer(message);
				String command = st.nextToken().toUpperCase();
				switch(command)
				{
				case "List":
					File fileList1 = new File("data/server/ImgList.text");
					Scanner sc1 = new Scanner(fileList1);

					pw.print(sc1);
					break;

				case "DOWNLOAD":
					String fileID = st.nextToken();
					String fileName = "";
					File fileList = new File("data/server/ImgList.txt");
					Scanner sc = new Scanner(fileList);
					String line = "";
					while(sc.hasNext())
					{
						line = sc.nextLine();
						StringTokenizer tokenizer = new StringTokenizer(line);
						String id = tokenizer.nextToken();
						String fName = tokenizer.nextToken();
						if(id.equals(fileID))
						{
							fileName = fName;

						}
					}
					sc.close();
					System.out.println("Name of the requested file: " + fileName);
					File fileToReturn = new File("data/server/"+fileName);
					if(fileToReturn.exists())
					{
						pw.println(fileToReturn.length());
						pw.flush();
						FileInputStream fis = new FileInputStream(fileToReturn);
						byte[] buffer = new byte[1024];
						int n = 0;
						while((n = fis.read(buffer))>0) {
							dos.write(buffer, 0, n);
							dos.flush();
						}
						fis.close();
						System.out.println("File sent to client!");
					}
					break;

				case "UPLOAD":

					break;
				default:
					break;

				}
			}
		}
		catch(IOException e) {
			e.printStackTrace();
		}
	}

}
