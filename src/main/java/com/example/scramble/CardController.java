package com.example.scramble;

import classes.cryptography;
import classes.clipboard;
import db.dao;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

import javax.crypto.SecretKey;

public class CardController {


    @FXML
    private Label passwordLabel;
    @FXML
    private Label createdAtLabel;

    private int passwordID;

    private boolean showing = false;

    public void setInvisible(){
        passwordLabel.setText("********");
    }

    public void setData(String password, String createdAt) {
        passwordLabel.setText(password);
        createdAtLabel.setText(createdAt);
    }

    public void setPasswordID(int id){
        this.passwordID =  id;
    }

    public void togglePasswordVisibility() throws Exception {
        SecretKey key = cryptography.getOrCreateKey();
        dao dao =  new dao();
        if(passwordLabel.getText().equals("********")){

            String realPassword = cryptography.decrypt(dao.getById(passwordID).getPassword(), key);
            System.out.println(realPassword);
            if (realPassword.length() > 10){
                System.out.println("TESTE");
                char[] letters = realPassword.toCharArray();
                for (int i = 11; i < realPassword.length(); i++) {
                    if (10 < i &&  i < 14){
                        letters[i] = '.';
                    }
                    else{
                        letters[i] = '\0';
                    }
                }
                String dotsPassword = new String(letters);
                System.out.println(dotsPassword);
                passwordLabel.setText(dotsPassword);
            }
            else{
                passwordLabel.setText(realPassword);
            }

        }
        else {
            passwordLabel.setText("********");
        }

    }
    @FXML
    public void copyToClipboard(ActionEvent event) throws Exception {
        String txt= passwordLabel.getText();

        SecretKey key = cryptography.getOrCreateKey();
        dao dao =  new dao();
        if (!txt.equals("Your secure password...")){
            String realPassword = cryptography.decrypt(dao.getById(passwordID).getPassword(), key);
            clipboard.copyText(realPassword);
        }
    }


}
