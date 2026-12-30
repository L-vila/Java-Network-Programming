package acsse.csc2b;

import acsse.csc2b.client.PeerPane;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class UdpPeerLauncher extends Application {

	public static void main(String[] args) {

	     launch(args);
		}

		@Override
		public void start(Stage primaryStage) throws Exception {
			//
			PeerPane root = new PeerPane(primaryStage);
			Scene scene = new Scene(root, 600, 400);
			primaryStage.setScene(scene);
			primaryStage.setTitle("UDP");
			primaryStage.show();
		}

}
