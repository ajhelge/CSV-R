package org.openjfx.csv_r;

import javafx.application.Platform;
import javafx.fxml.FXML;

public class PrimaryController {

    @FXML
    private void closeApplication() {
    	Platform.exit();
    }
    
    @FXML
    private void importFile(){
    	//Open file chooser from App.java and pass the imported file to State.java to store it.
    	State.importDataFromFile(App.showFileChooser());
    }
    @FXML
    private void openConfig() {
    	App.showConfig();
    }
    
}
