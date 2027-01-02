package io.github.kirisutok.laptoptracker.Controllers;

// Creation Date: December 31, 2026. at 4:13 PM
// Last Modified: December 31, 2026. at 4:13 PM

import io.github.kirisutok.laptoptracker.Authentication;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class AuthenticationController {
    //=======VARIABLES=======//
    @FXML private Button logInButton; // private/public doesnt really matter but it's profesional standard to use it
    @FXML private Button signInButton;

    //=======EVENTS=======//
    @FXML private void signInButton_onClick() {
        try {
            // POP-UPS IN PROGRESS UI
            FXMLLoader inProgressPopUpUI = new FXMLLoader(Authentication.class.getResource("inProgressPopUp.fxml"));
            Stage popUpStage = new Stage();
            Scene popUpScene = new Scene(inProgressPopUpUI.load());

            // SET UP
            popUpStage.setTitle("Pop-Up Message");
            popUpStage.setScene(popUpScene);
            popUpStage.initModality(Modality.APPLICATION_MODAL);  // blocks the login window until closed
            popUpStage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML private void logInButton_onClick() {
        try {
            // POP-UPS IN PROGRESS UI
            FXMLLoader mainScreenUI = new FXMLLoader(Authentication.class.getResource("MainScreen.fxml"));
            Stage mainScreenStage = new Stage();
            Scene mainScreenScene = new Scene(mainScreenUI.load());

            // SET UP
            mainScreenStage.setTitle("Laptop Tracker");
            mainScreenStage.setScene(mainScreenScene);
            mainScreenStage.initModality(Modality.APPLICATION_MODAL);  // blocks the login window until closed
            mainScreenStage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    // ================================================== OTHER CLASSES ================================================== \\
}
