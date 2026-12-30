package acsse.csc2b.client;
import java.io.File;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;
import java.util.List;
import java.util.Scanner;
import java.util.StringTokenizer;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

/**
 * Class to Set up grid
 */
public class PeerPane extends GridPane{

	// declaring  variables

	private Button btnSendfile = new Button("SEND FILE");;
	private Button  btnViewList = new Button("VIEW LIST");;
	private Button btnadd = new Button("ADD FILE");
	private Button btnSendList = new Button("SEND LIST");

	private FileChooser flchoser;
	private ListView<String> listview = new ListView<>(); // show list of available file
	Scanner scanner = new Scanner(System.in);// to get input from user

	 private Button btnconnect = new Button("Connect");;
	 private TextField txtport = new TextField ("700");
	 private TextField txtAddress = new TextField ("localhost");
	 private Button btnRequestlist = new Button("Request list");
	 private Button btnRequestFile = new Button("Request File");
	 private TextField txtfilenumber;

	 // instance of leecher class
	 Leecher lee = new Leecher();
	 Seeder see = new Seeder();

		// get user input
		String adress = txtAddress.getText();
		String getport = txtport.getText();
		int port = Integer.parseInt(getport);
	/**
	 * class constructor
	 */
	 public PeerPane( Stage Stage){

		mode();
		// button to connect to peer
		btnconnect.setOnAction(e->{
			lee.sendmessage(adress, port,"Hello");

		});
		btnRequestlist.setOnAction(e->{
			lee.sendmessage(adress, port,"Can i please get the list of Available files");
		});
		// button to files available in the list
		 btnViewList.setOnAction(e->{
			 viewlist();

		 });
		 //button to send list of available files to leecher
		 btnSendList.setOnAction(e->{
			 see.sendlist();
			 System.out.println("i work");
		 } );
		// button for Adding file to file list
		btnadd.setOnAction(e->{
			flchoser = new FileChooser();
			File file = flchoser.showOpenDialog(Stage);
			// add file to listview and alert user that the file has been sent
			if (file != null)
			{

				see.saveFile(file.getAbsolutePath());
				Alert ainf = new Alert(AlertType.INFORMATION);
				ainf.setContentText("File Added to list");
				ainf.showAndWait();
			};
		});
	}
	/**
	 * set up Seeder GUI
	 *
	 */
	public void SeederGUI() {
		setHgap(10);
		setVgap(10);
		setAlignment(Pos.CENTER);

		add(btnadd,0,2);
		add(btnSendfile,0,3);
		add(btnSendList,0,1);
		add( btnViewList,0,0);

	};

	/**
	 * set up leecher GUI
	 *
	 */
	public void LeecherGUI() {

		setHgap(10);
		setVgap(10);
		setAlignment(Pos.CENTER);

		add(btnconnect,0,1);

		add(txtAddress,1,1);

		add(txtport,2,1);

		add(btnRequestlist,0,2);

		add(btnRequestFile,0,3);

		txtfilenumber = new TextField("File number");
		add(txtfilenumber,1,3);
	};

	/**
	 * User chooses mode
	 *
	 */
	public void mode(){
	System.out.println("SELECT MODE:PRESS 1 FOR SEEDER AND 2 FOR LEECCHER");

   // get client Response
   String response =  scanner.nextLine();

   switch(response) {
   case "2":

	   LeecherGUI();

	   break;
   case "1":
	   SeederGUI();
	   see.run();
	   break;
   }

	};

	/**
	 * show list of available files
	 */
 public void viewlist()	{
		listview.getItems().clear();
        List<String>savedfiles = see.loadFiles();
        if (savedfiles.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION, "No files saved yet.");
            alert.showAndWait();
        } else {
            listview.getItems().addAll(savedfiles);

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Saved Files");
            alert.setHeaderText("Here are the saved files:");
            alert.setContentText(String.join("\n", savedfiles));
            alert.showAndWait();

 };

 };

}
