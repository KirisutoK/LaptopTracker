package io.github.kirisutok.laptoptracker;

import javafx.application.Application;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class App extends Application {
    @Override public void start(Stage stage) throws Exception {

        // SET UP
        FXMLLoader AuthenticationUI = new FXMLLoader(App.class.getResource("Authentication.fxml"));
        Scene logInScreen = new Scene(AuthenticationUI.load());

        // CONNECT VISUALS
        Button logInButton = (Button) AuthenticationUI.getNamespace().get("logInButton");
        Button signInButton = (Button) AuthenticationUI.getNamespace().get("signInButton");

        // EVENTS
        signInButton.setOnAction(event -> {
            try {
                // POP-UPS IN PROGRESS UI
                FXMLLoader inProgressPopUpUI = new FXMLLoader(App.class.getResource("inProgressPopUp.fxml"));
                Stage popUpStage = new Stage();
                Scene popUpScene = new Scene(inProgressPopUpUI.load());

                // SET UI
                popUpStage.setTitle("Pop-Up Message");
                popUpStage.setScene(popUpScene);
                popUpStage.initOwner(stage);                          // belongs to the login window
                popUpStage.initModality(Modality.APPLICATION_MODAL);  // blocks the login window until closed
                popUpStage.show();
            } catch (Exception e) {
                e.printStackTrace();
            }

        });



        // SETTING IT UP
        stage.setScene(logInScreen);
        stage.setTitle("CHUDDDDDDDDDDDDDDDDD");

        stage.show();
    }
}

// Christ Note: I will be using FXML to design the visuals of the scene, this way we can separate the UI and the Logic.
// Christ Note: This is just a placeholder code, we are not gonna be putting 1000+ lines of code in a single file, we
// Christ Note: will be organizing them and follow waht is the best project structure design for this project in order for us to maintain, fix, and scale it.
