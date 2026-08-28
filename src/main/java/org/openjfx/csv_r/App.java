package org.openjfx.csv_r;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.File;
import java.io.IOException;
import javafx.stage.FileChooser;

/**
 * JavaFX Application
 */
public class App extends Application {

    private static Scene scene;    
    
    public static void showConfig() {
    	try {
	    	Stage stage = new Stage();
	    	Scene tempScene = new Scene(loadFXML("configuration"), 600, 400);
	    	stage.setScene(tempScene);
	    	stage.show();
    	}catch(IOException e) {
    		e.printStackTrace();
    	}
    }
    /**
     * 
     * @return the file selected by the user.
     */
    public static File showFileChooser() {
    	Stage stage = new Stage();
    	FileChooser fileChooser = new FileChooser();
    	fileChooser.setTitle("Import");
    	File selectedFile = fileChooser.showOpenDialog(stage);
    	return selectedFile;
    }
    
    @Override
    public void start(Stage stage) throws IOException {
        scene = new Scene(loadFXML("primary"), 640, 480);
        stage.setScene(scene);
        stage.setTitle("CSV Reader");
        stage.show();
    }

    static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));
    }

    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(fxml + ".fxml"));
        return fxmlLoader.load();
    }
    
    public static void main(String[] args) {
        launch();
    }

}