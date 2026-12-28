package org.example;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class Controller_log {
    @FXML
    private PasswordField hasw;

    @FXML
    private TextField logw;

    @FXML
    private Label labasd;

    @FXML
    public void an(){
        System.exit(0);
    }

    @FXML
    public void potwq(javafx.event.ActionEvent event){
        File h =new File("ustawienia.txt");

        try(Scanner d= new Scanner(h)){
            String[] f =d.nextLine().split(";");
            if(f[2].equals(logw.getText()) && f[0].equals(hasw.getText())){
                try {
                    Parent nowy_widok = FXMLLoader.load(
                            getClass().getResource("/MainView.fxml")
                    );

                    Scene obecna_scena = ((Node) event.getSource()).getScene();

                    obecna_scena.setRoot(nowy_widok);

                    // Zmiana rozmiaru okna
                    Stage stage = (Stage) obecna_scena.getWindow();
                    stage.setWidth(1268);
                    stage.setHeight(920);
                    //prefHeight="920.0" prefWidth="1268.0"
                } catch (IOException ex) {
                    ex.printStackTrace();
                }
            }else{
                labasd.setText("Zły login lub hasło");
            }
        }catch (IOException r){
            r.printStackTrace();
        }
    }
}
