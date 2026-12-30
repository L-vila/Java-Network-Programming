package csc2b.client;

import java.io.BufferedReader;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.FileOutputStream;
import java.io.PrintWriter;
import java.net.Socket;

import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class MusicClientPane extends GridPane //You may change the JavaFX pane layout
{
	 private Socket socket;
	 private InputStream is;
	 private OutputStream os;
	 private PrintWriter pw;
	 private BufferedReader br;
	 private DataInputStream dis;
	 private DataOutputStream dos;
	 private String[] listdata;

     // declaring log-in variables
	  private Button btnLogin;
	  private Label lblpass;

	  private Label lbluser;

	  private TextField txtpass;

	  private TextField txtuser;

	  private String usernamer;
	  private String password;

	 // after log-in variables
	  private Button btnlist;
	  private Button btnDownload;
	  private Button btnlogout;
	  private Label lblfileID;
	  private TextField txtFileID;
	  private TextArea txtarea;

	/**
	 * class constructor
	 * @param stage
	 */
	public MusicClientPane (Stage stage) {
		setuploginGUI ();
		try {
			socket = new Socket("localhost",2024);
			os = socket.getOutputStream();
			is = socket.getInputStream();
			br = new BufferedReader(new InputStreamReader(is));
			pw = new PrintWriter(os);
			dis = new DataInputStream(is);
			dos = new DataOutputStream(os);

			// button action to login
			btnLogin.setOnAction(e->{
			usernamer = txtuser.getText().trim();
			 password = txtpass.getText().trim();

			      // System.out.println(usernamer);
				   // check credentials
			       sendcommand(pw,"MUSICIN");
			       response(br);

			       //System.out.println(response(br));
				   sendcommand(pw,usernamer);

				   response(br);
				//   System.out.println(response(br));
				   sendcommand(pw,password);

				    String res= response(br);

				   System.out.println(res);

				   if(res.contains("Match"))
				   {
				  	   setupGUI();
				  	   }
				   else {
					   Alert alert = new Alert(AlertType.INFORMATION);
					   alert.setHeaderText("Login Status");
					   alert.setContentText("username or password is incorrect");
					   alert.showAndWait();
				   }

			});

		} catch (IOException e) {

			System.out.println(" could not connect to server");

		}

	};
	 /**
	  * Function to setup GUI for logging in
	  */
	public void setuploginGUI () {

	  setHgap(10); // horizontal spacing
	  setVgap(10); // vertival spacing
	  setAlignment(Pos.CENTER);
	  // Initialize variables

	   btnLogin = new Button("Log-In");
	   add(btnLogin,1,2);

	  Label lblpass = new Label("password");
	  add(lblpass,0,1);

	  Label lbluser = new Label("username");
	  add(lbluser,0,0);
	txtuser = new TextField();
	txtpass = new TextField();

	  add(txtpass,1,1);

	  add(txtuser,1,0);

	};
	 /**
	  * Function to setup GUI after a successful log in
	  */
	public void setupGUI() {
		setHgap(10); // horizontal spacing
		  setVgap(10); // vertival spacing
		  setAlignment(Pos.CENTER);

		  btnlist = new Button("Show List");
		  add(btnlist,0,3);

		  btnDownload = new Button("Download");
		   add(btnDownload,2,4);
		 btnlogout = new Button("Log Out");
		 add(btnlogout,1,5);
		  lblfileID = new Label("File ID");
		  add(lblfileID,0,4);
		  txtFileID = new TextField();
		  add(txtFileID,1,4);
		   txtarea = new TextArea();
		  txtarea.setEditable(false);
		  txtarea.setPrefColumnCount(10);
		  add(txtarea,0,7);

		// button to receive and view list
	btnlist.setOnAction(e->{

				sendcommand(pw,"LIST");
				 txtarea.setText(response(br));

			});

	btnDownload.setOnAction(e->{

	sendcommand(pw,"MUSICDOWN");
	txtarea.clear();
	String com =txtFileID.getText();
	response(br);
	sendcommand(pw,com);
	String res1 =response(br);
	txtarea.setText(res1);
	sendcommand(pw,"ready");
	String responseb = response(br);
		String[] parts = responseb.split(" ");
		int filesize = Integer.parseInt(parts[1]);
		try {
			FileOutputStream fos = new FileOutputStream("data/client/"+res1);
			byte[] buffer = new byte[7898];
			int n ;
			int totalbytes=0;
			while(totalbytes<filesize && (n=dis.read(buffer))!=-1) {
				fos.write(buffer,0,n);
				totalbytes += n;
			}
			fos.flush();
			fos.flush();
			System.out.println("file received");
		} catch (FileNotFoundException e1) {

			System.out.println("File not found");
		} catch (IOException e1) {

			System.out.println("could not read");
		}
	});
		 btnlogout.setOnAction(e->{
			 sendcommand(pw,"MUSICOUT");

			  System.out.println(response(br));
			 if(socket!=null)
			 {
				 try {
					socket.close();
					is.close();
					os.close();
					pw.close();
					br.close();
					dis.close();
					dos.close();
				} catch (IOException e1) {

					System.out.println("Could not close Socket");

				}
			 }
		 });
	};
	/**
	 * function to help send commands to server
	 * @param pw
	 * @param msg
	 */
	public void sendcommand( PrintWriter pw, String msg) {

		pw.println(msg);
		pw.flush();
	};
	public String response(BufferedReader br) {

		String response=" ";
		try {
			response= br.readLine();
		} catch (IOException e) {

			System.out.println("Could not read response");
		}
		return response;

	};

}
