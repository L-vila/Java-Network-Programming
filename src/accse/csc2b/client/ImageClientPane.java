package accse.csc2b.client;

import java.io.BufferedReader;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.net.Socket;
import java.net.UnknownHostException;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.DirectoryChooser;
import javafx.stage.Stage;

/**
 * class for client pane
 *
 */
public class ImageClientPane extends GridPane {

	private Socket socket;
	private OutputStream os;
	private InputStream is;
	private PrintWriter pw;
	private BufferedReader br;
	private DataOutputStream dos;
	private DataInputStream dis;

	//GUI
	private Button btnConnect;
	private Button btnlist;
	private Button btnUpload;
    private DirectoryChooser directoryChooser;

	private TextField txtIDToRetrieve;
	private Label lblID;
	private Button btnDownload;
	private TextArea responseArea;
	private Label lblResponse;
	private Button btnRecord;

	/**
	 * class construstor
	 * @param stage
	 */
	public ImageClientPane(Stage stage)
	{
		setupUI();

		// button action, to connect to sever
		btnConnect.setOnAction((e)->{
			try {
				// declari variables

				socket = new Socket("localhost", 5432);
				os = socket.getOutputStream();
				is = socket.getInputStream();
				br = new BufferedReader(new InputStreamReader(is));
				pw = new PrintWriter(os);
				dis = new DataInputStream(is);
				dos = new DataOutputStream(os);

			} catch (UnknownHostException e1) {

				e1.printStackTrace();
			} catch (IOException e1) {

				e1.printStackTrace();
			}

		});

		btnDownload.setOnAction((e)->{
			int idToRetrieve = Integer.parseInt(txtIDToRetrieve.getText());
			pw.println("DOWNLOAD " + idToRetrieve);
			pw.flush();
			//server to response with file size followed by actual file
			String response = "";
			try
			{
				response = br.readLine();
				int fileSize = Integer.parseInt(response);
				responseArea.appendText( response);
				String fileToReceive = "img.jpg";
				File fileDownloaded = new File("data/client/"+fileToReceive);
				FileOutputStream fos = null;

				fos = new FileOutputStream(fileDownloaded);
				byte[] buffer = new byte[1024];
				int n = 0;
				int totalBytes = 0;
				while(totalBytes != fileSize)
				{
					n = dis.read(buffer, 0, buffer.length);
					fos.write(buffer, 0, n);
					fos.flush();
					totalBytes += n;
				}
				System.out.println("File saved to client");
			}
			catch(IOException e1)
			{
				e1.printStackTrace();
			}
		});

		btnRecord.setOnAction((e)->{
			pw.print("List");
			pw.flush();
			//server to respond with list of image file names and IDs
			String response = "";
			try
			{
				response = br.readLine();
				int fileSize = Integer.parseInt(response);
				responseArea.appendText("File size received from server: "+ response);
				String fileToReceive = "img.jpg";
				File fileDownloaded = new File("data/client/"+fileToReceive);
				FileOutputStream fos = null;

				fos = new FileOutputStream(fileDownloaded);
				byte[] buffer = new byte[1024];
				int n = 0;
				int totalBytes = 0;
				while(totalBytes != fileSize)
				{
					n = dis.read(buffer, 0, buffer.length);
					fos.write(buffer, 0, n);
					fos.flush();
					totalBytes += n;
				}
				System.out.println("File saved to client");
			}
			catch(IOException e1)
			{
				e1.printStackTrace();
			}
		});
	}
	/**
	 * function to set up GUI
	 */
	private void setupUI()
	{
		setHgap(10); // setting Horizontal Spacing between elements
		setVgap(10); // setting Vertical spacing between elements
		setAlignment(Pos.CENTER);
		btnConnect = new Button("Connect");
		// creating my GUI
		txtIDToRetrieve = new TextField();
		lblID = new Label("File ID to retrive");
		btnDownload = new Button("Download");
		responseArea = new TextArea();
		responseArea.setPrefHeight(150);
		lblResponse = new Label("Server Response:");
		btnRecord = new Button("List");

		add(btnConnect, 0, 0);
		add(lblID, 0, 1);
		add(txtIDToRetrieve, 1,1);
		add(btnDownload, 2, 1);
		add(btnRecord,0 ,2);
		add(lblResponse, 0, 4);
		add(responseArea, 0, 5, 5 , 3);

	}

}
