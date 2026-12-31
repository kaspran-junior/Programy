package org.example;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.event.ActionEvent;

import java.io.IOException;
import java.time.LocalDate;

class wydatek {
    double cena;
    String opis;
    LocalDate data;
    String kat;

    wydatek(double cena, String opis, LocalDate data, String kat){
        this.cena = cena;
        this.opis = opis;
        this.data = data;
        this.kat = kat;
    }
}

public class Controller {



    @FXML
    public void dodaj_wydatek(ActionEvent actionEvent) throws IOException {
        Parent nowy_widok = FXMLLoader.load(
                getClass().getResource("/dodaj_wydatek.fxml")
        );

        Scene obecna_scena = ((Node) actionEvent.getSource()).getScene();
        obecna_scena.setRoot(nowy_widok);
    }

    @FXML
    public void dodaj_wplyw(ActionEvent actionEvent) throws IOException {
        Parent nowy_widok = FXMLLoader.load(
                getClass().getResource("/dodaj_wplyw.fxml")
        );

        Scene obecna_scena = ((Node) actionEvent.getSource()).getScene();
        obecna_scena.setRoot(nowy_widok);
    }


    @FXML
    public void wyswietl_wyd(ActionEvent actionEvent) throws IOException {
        Parent nowy_widok = FXMLLoader.load(
                getClass().getResource("/wyswietl_wydatki.fxml")
        );

        Scene obecna_scena = ((Node) actionEvent.getSource()).getScene();
        obecna_scena.setRoot(nowy_widok);
    }

    @FXML
    public void ustaw(ActionEvent event) throws IOException {
        Parent nowy_widok = FXMLLoader.load(
                getClass().getResource("/ustawienia.fxml")
        );

        Scene obecna_scena = ((Node) event.getSource()).getScene();
        obecna_scena.setRoot(nowy_widok);
    }

    @FXML
    public void wylog(){
        javafx.animation.PauseTransition pauza =
                new javafx.animation.PauseTransition(
                        javafx.util.Duration.seconds(1)
                );

        pauza.setOnFinished(e -> {
            System.exit(0);
        });
        pauza.play();

    }
}