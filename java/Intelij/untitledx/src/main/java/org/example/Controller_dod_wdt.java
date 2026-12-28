package org.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.Button;

import java.awt.*;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.Locale;
import java.util.Scanner;

public class Controller_dod_wdt {
    @FXML
    private TextField txt_kwo_dod_wyd;

    @FXML
    private TextField txt_ops_dod_wyd;

    @FXML
    private TextField txt_dat_dod_wyd;

    @FXML
    private CheckBox che_dat_dod_wyd;

    @FXML
    private Label lab_dod_wyd;

    @FXML
    private Button but_dod_dod_wyd;

    @FXML
    private Button but_dod_dod_wyd_c;

    public static String toSave(wydatek w){
        return w.opis + "|" + w.cena + "|" + w.data + "|" + w.kat + "~";
    }

    @FXML
    public void dodaj_wyd(ActionEvent event) {

        File expenses = new File("expenses.txt");
        File saldof = new File("saldof.txt");
        try {
            double kwota = Double.parseDouble(
                    txt_kwo_dod_wyd.getText().replace(",", ".")
            );

            String opis = txt_ops_dod_wyd.getText();

            if (opis.isBlank()) {
                lab_dod_wyd.setText("Wpisz opis wydatku!");
                return;
            }
            LocalDate data;
            if (che_dat_dod_wyd.isSelected()) {
                data = LocalDate.now();
                txt_dat_dod_wyd.setText(String.valueOf(data));
            } else {
                data = LocalDate.parse(
                        txt_dat_dod_wyd.getText()
                );
            }
            // Zapis bezpośrednio po kliknięciu
            wydatek nowyWydatek = new wydatek(
                    kwota, opis, data, "wydatek"
            );

            double saldo;

            try (Scanner e = new Scanner(saldof);FileWriter r = new FileWriter(expenses,true)) {
                r.write(toSave(nowyWydatek));
                saldo = Double.parseDouble(
                        e.nextLine().replace(',', '.')
                );
            }
            saldo -= kwota;
            try (FileWriter w = new FileWriter(saldof)) {
                w.write(String.format(Locale.US, "%.2f", saldo));
            }
            lab_dod_wyd.setText("Zapisano!");
            but_dod_dod_wyd.setDisable(true);
            but_dod_dod_wyd_c.setDisable(true);
            che_dat_dod_wyd.setDisable(true);

            // Powrót do głównego widoku po sekundzie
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

        } catch (NumberFormatException e) {
            lab_dod_wyd.setText("Niepoprawna kwota!");

        } catch (java.time.format.DateTimeParseException e) {
            lab_dod_wyd.setText(
                    "Niepoprawna data! Użyj RRRR-MM-DD"
            );

        } catch (IOException e) {
            lab_dod_wyd.setText("Błąd zapisu!");
            e.printStackTrace();
        }
    }


    @FXML
    public void dodaj_wyd_c(ActionEvent event) {

        lab_dod_wyd.setText("Anulowano");

        but_dod_dod_wyd.setDisable(true);
        but_dod_dod_wyd_c.setDisable(true);
        che_dat_dod_wyd.setDisable(true);

        javafx.animation.PauseTransition pauza =
                new javafx.animation.PauseTransition(
                        javafx.util.Duration.seconds(2)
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

}
