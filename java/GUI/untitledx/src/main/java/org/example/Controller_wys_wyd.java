package org.example;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.Button;

import javafx.event.ActionEvent;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Controller_wys_wyd {
    @FXML
    private TextArea txt_wyd_wys_wyd;

    @FXML
    private Button but_wys_wys_wtd;

    @FXML
    private Button but_wys_wys_wtd_c;

    @FXML
    private Button but_sal_wts_wyd;

    @FXML
    private TextField txt_sal_wys_wtd;

    @FXML
    public void wyswietl(){
        File expenses = new File("expenses.txt");
        try(Scanner sc = new Scanner(expenses)){
            if(sc.hasNext()){
                String[] wyd = sc.nextLine().split("~");

                StringBuilder odw = new StringBuilder();

                for (int i = wyd.length - 1; i >= 0; i--) {
                    odw.append(wyd[i]).append("\n");
                }

                txt_wyd_wys_wyd.setText(odw.toString());
            }else{
                txt_wyd_wys_wyd.setText("Nie masz żadnych tranzakcji");
            }
        }catch (IOException e){
            e.printStackTrace();
        }
    }


    public void wyswietl_c(javafx.event.ActionEvent event) {
        txt_wyd_wys_wyd.setText("Wychodzenie");
        but_wys_wys_wtd.setDisable(true);
        but_wys_wys_wtd_c.setDisable(true);
        but_sal_wts_wyd.setDisable(true);

        javafx.animation.PauseTransition pauza =
                new javafx.animation.PauseTransition(
                        javafx.util.Duration.seconds(1)
                );

        pauza.setOnFinished(e -> {
            try {
                Parent nowy_widok = FXMLLoader.load(
                        getClass().getResource("/MainView.fxml")
                );
                Scene obecna_scena =
                        ((Node) event.getSource()).getScene();
                obecna_scena.setRoot(nowy_widok);
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        });
        pauza.play();
    }
    public void wys_sal(){
        File saldof = new File("saldof.txt");
        try(Scanner sd = new Scanner(saldof)){
            txt_sal_wys_wtd.setText(sd.nextLine());
        }catch(IOException e){
            e.printStackTrace();
        }
    }

    @FXML
    public void wyczysc(ActionEvent event) {
        try {
            Parent nowy_widok = FXMLLoader.load(
                    getClass().getResource("/kas.fxml")
            );

            Scene obecna_scena =
                    ((Node) event.getSource()).getScene();

            obecna_scena.setRoot(nowy_widok);

        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    @FXML
    public void wyc(ActionEvent event){
        File o = new File("expenses.txt");
        try(FileWriter g = new FileWriter(o)){
            g.close();
        }catch (IOException e){
            e.printStackTrace();
        }
        try {
            Parent nowy_widok = FXMLLoader.load(
                    getClass().getResource("/wyswietl_wydatki.fxml")
            );

            Scene obecna_scena =
                    ((Node) event.getSource()).getScene();

            obecna_scena.setRoot(nowy_widok);

        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    public void anul(ActionEvent event) {
        try {
            Parent nowy_widok = FXMLLoader.load(
                    getClass().getResource("/wyświetl_wydatki.fxml")
            );

            Scene obecna_scena =
                    ((Node) event.getSource()).getScene();

            obecna_scena.setRoot(nowy_widok);

        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
}
