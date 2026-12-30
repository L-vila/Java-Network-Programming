package csc2b.client;
import csc2b.client.MusicClientPane;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MusicClient extends Application {

	public static void main(String[] args)
	{
		launch(args);
	}

	@Override
	public void start(Stage primaryStage) throws Exception {
	try {
		MusicClientPane root =new MusicClientPane(primaryStage);
		Scene scene = new Scene(root,500,500);
		primaryStage.setScene(scene);
		primaryStage.setTitle("MUSCINET");
		primaryStage.show();
	}catch(Exception e) {
		e.printStackTrace();
	}

	}

}
