package com.example.scramble;

import db.passwordModel;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.util.List;

public class historyController {

    @FXML
    private VBox cardContainer;
    @FXML
    private Stage stage;
    @FXML
    private Scene scene;

    public historyController() throws IOException, NoSuchAlgorithmException {
    }

    @FXML
    public void swicthToMain(ActionEvent event) throws IOException {
        //Parent root = FXMLLoader.load(getClass().getResource("/com/example/scramble/main.fxml"));
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/main.fxml"));
        scene = new Scene(loader.load());
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        //scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
    public void loadHistory(List<passwordModel> passwordList){

        cardContainer.getChildren().clear();

        for(passwordModel password : passwordList){
            try{
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/card.fxml"));
                AnchorPane card = loader.load();

                CardController controller = loader.getController();
                controller.setPasswordID(password.getId());
                controller.setData(password.getPassword(), password.getCreateAt());
                controller.setInvisible();

                cardContainer.getChildren().add(card);
            }
            catch (IOException e){
                System.out.println("Houve um erro ao adicionar um novo card");
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }

    }
}
