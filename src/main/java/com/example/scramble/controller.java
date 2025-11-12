package com.example.scramble;

import classes.password;
import classes.clipboard;
import classes.cryptography;
import classes.formatDataTime;
import db.dao;
import db.passwordModel;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.stage.Stage;
import javafx.scene.Node;

import javax.crypto.SecretKey;
import java.io.IOException;
import java.net.URL;
import java.security.NoSuchAlgorithmException;
import java.util.ResourceBundle;

public class controller implements Initializable {

    @FXML
    private Label labelthin;
    @FXML
    private Label passwordSizeLabel;
    @FXML
    private Slider sliderSize;
    @FXML
    private CheckBox upperCaseCB;
    @FXML
    private CheckBox lowerCaseCB;
    @FXML
    private CheckBox numbersCB;
    @FXML
    private CheckBox symbolsCB;

    int passwordSize = 8;
    boolean includeUpperCase = true;
    boolean includeLowerCase = true;
    boolean includeNumbers = true;
    boolean includeSymbols = true;

    dao dao =  new dao();

    private SecretKey key = cryptography.getOrCreateKey();

    @FXML
    private Stage stage;
    @FXML
    private Scene scene;
    @FXML
    private Parent root;

    private passwordModel passwordModel =  new passwordModel();

    public controller() throws IOException, NoSuchAlgorithmException {
    }

    // Functions
    @FXML
    public void swicthToHistory(ActionEvent event) throws IOException, NoSuchAlgorithmException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/history.fxml"));
        scene = new Scene(loader.load());

        historyController historyController = loader.getController();

        historyController.loadHistory(dao.getPasswords());
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();

        String css = this.getClass().getResource("/css/history.css").toExternalForm();
        scene.getStylesheets().add(css);

        stage.setScene(scene);
        stage.show();
    }
    @FXML
    public void generatePassword(ActionEvent event) throws Exception {
        password userpassword =  new password();
        String newpassword = userpassword.generatorPassword(passwordSize, includeUpperCase,includeLowerCase, includeNumbers,includeSymbols);
        labelthin.setText(newpassword);
        String txt= labelthin.getText();

        if (!txt.equals("Your secure password...")){

            clipboard.copyText(txt);

            passwordModel.setPassword(cryptography.encrypt(newpassword, key));
            passwordModel.setCreateAt(formatDataTime.getFormatDate());

            dao.savePassword(passwordModel);
        }
    }

    @FXML
    public void copyToClipboard(ActionEvent event){
        String txt= labelthin.getText();
        if (!txt.equals("Your secure password...")){
            clipboard.copyText(txt);
        }
    }

    @FXML
    public void setTrue(ActionEvent event){
        if(!upperCaseCB.isSelected()){
            includeUpperCase =  false;
        }
        else{
            includeUpperCase = true;
        }
        if(!lowerCaseCB.isSelected()){
            includeLowerCase =  false;
        }
        else{
            includeLowerCase = true;
        }
        if(!numbersCB.isSelected()){
            includeNumbers =  false;
        }
        else{
            includeNumbers = true;
        }
        if(!symbolsCB.isSelected()){
            includeSymbols =  false;
        }
        else{
            includeSymbols = true;
        }
    }
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        if (sliderSize != null){
            sliderSize.valueProperty().addListener((observable, oldVal, newVal) -> {
                passwordSizeLabel.setText("Size: " + newVal.intValue());
                passwordSize = newVal.intValue();
            });
        }
        else {
            System.out.println("sliderSize is null!");
        }
    }


}

// Ctrl + K + C -> Comentar