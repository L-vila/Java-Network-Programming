package accse.csc2b.client;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
public class ImageClient  extends Application {
/**
 *  function to Start program
 * @param args
 */
	public static void main(String[] args) {

		launch(args);
	}

	@Override
	public void start(Stage primaryStage) throws Exception
	{
		ImageClientPane root = new ImageClientPane(primaryStage);
		Scene scene = new Scene(root, 800, 600);
		primaryStage.setScene(scene);
		primaryStage.setTitle("Image Client");
		primaryStage.show();
	}

}
