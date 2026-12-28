package org.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.awt.*;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.classfile.FieldTransform;
import java.util.Scanner;

public class Controller_ust {

    static String s;

    @FXML
    private TextField txt_sal_ust;

    @FXML
    private Label txt_inf_ust;

    @FXML
    private TextField txt_pli_ust;

    @FXML
    private Label lab_inf_ust;

    @FXML
    private Label lab_inf_zmia_pas;

    @FXML
    private PasswordField pas_has_zmia_has;

    @FXML
    private PasswordField pas_nhas;

    @FXML
    private PasswordField pas_pnhas;

    @FXML
    private Label lab_inf_ust_zmia_has_potw;

    @FXML
    private CheckBox che_pyt_has_ust;

    @FXML
    public void an(javafx.event.ActionEvent event) throws IOException {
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

    @FXML
    public void zap(javafx.event.ActionEvent event){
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
    }

    @FXML
    public void wyczysc(javafx.event.ActionEvent event) {
        try {
            Parent nowy_widok = FXMLLoader.load(
                    getClass().getResource("/kasu.fxml")
            );

            Scene obecna_scena =
                    ((Node) event.getSource()).getScene();

            obecna_scena.setRoot(nowy_widok);

        } catch (IOException ex) {
            ex.printStackTrace();        }

    }

    @FXML
    public void wyc(javafx.event.ActionEvent event){
        File o = new File("ustawienia.txt");
        try(FileWriter g = new FileWriter(o)){
            g.write("P@ssw0rd;true");
        }catch (IOException e){
            e.printStackTrace();
        }
        try {
            Parent nowy_widok = FXMLLoader.load(
                    getClass().getResource("/ustawienia.fxml")
            );

            Scene obecna_scena =
                    ((Node) event.getSource()).getScene();

            obecna_scena.setRoot(nowy_widok);

        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    @FXML
    public void anul(ActionEvent event) {
        try {
            Parent nowy_widok = FXMLLoader.load(
                    getClass().getResource("/ustawienia.fxml")
            );

            Scene obecna_scena =
                    ((Node) event.getSource()).getScene();

            obecna_scena.setRoot(nowy_widok);

        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    @FXML
    public void posa(javafx.event.ActionEvent event){
        try {
            Parent nowy_widok = FXMLLoader.load(
                    getClass().getResource("/ustsal.fxml")
            );

            Scene obecna_scena =
                    ((Node) event.getSource()).getScene();

            obecna_scena.setRoot(nowy_widok);

        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    @FXML
    public void nad(javafx.event.ActionEvent event){
        File saldof = new File("saldof.txt");
        if(!txt_sal_ust.getText().isEmpty()){
            try{
                Double d = Double.valueOf((txt_sal_ust.getText()).replace(',','.'));
                try(FileWriter w = new FileWriter(saldof)){
                    w.write(String.valueOf(d));
                    txt_inf_ust.setText("Zapisano");

                    try {
                        Parent nowy_widok = FXMLLoader.load(
                                getClass().getResource("/ustawienia.fxml")
                        );

                        Scene obecna_scena =
                                ((Node) event.getSource()).getScene();

                        obecna_scena.setRoot(nowy_widok);

                    } catch (IOException ex) {
                        ex.printStackTrace();
                    }
                }catch (IOException p){
                    p.printStackTrace();
                }
            } catch (Exception e) {
                txt_inf_ust.setText("Wpisz poprawe saldo");
            }
        }else{
            txt_inf_ust.setText("Wpisz saldo do ustawienia");
        }
    }
    //++++++++++++++++++++++++++USTHIS+++++++++++++++++++++++++++++
    @FXML
    public void usthis(ActionEvent event) {
        File expenses = new File("expenses.txt");

        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/usthis.fxml")
            );

            Parent nowy_widok = loader.load();

            Controller_ust kontroler = loader.getController();

            try (Scanner g = new Scanner(expenses)) {
                if (g.hasNextLine()) {
                    kontroler.txt_pli_ust.setText(g.nextLine());
                } else {
                    kontroler.txt_pli_ust.setText("");
                }
            }

            Scene obecna_scena =
                    ((Node) event.getSource()).getScene();

            obecna_scena.setRoot(nowy_widok);

        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }


    @FXML
    public void zapp(javafx.event.ActionEvent event){
        s = txt_pli_ust.getText();

        try {
            Parent nowy_widok = FXMLLoader.load(
                    getClass().getResource("/kasul.fxml")
            );

            Scene obecna_scena =
                    ((Node) event.getSource()).getScene();

            obecna_scena.setRoot(nowy_widok);

        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    @FXML
    public void anull(javafx.event.ActionEvent event){
        try {
            Parent nowy_widok = FXMLLoader.load(
                    getClass().getResource("/ustawienia.fxml")
            );

            Scene obecna_scena =
                    ((Node) event.getSource()).getScene();

            obecna_scena.setRoot(nowy_widok);

        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    @FXML
    public void zappp(javafx.event.ActionEvent event){
        File expenses = new File("expenses.txt");
        try(FileWriter k = new FileWriter(expenses)){
            k.write(s);
        } catch (IOException e) {
            e.printStackTrace();
        }

        try {
            Parent nowy_widok = FXMLLoader.load(
                    getClass().getResource("/ustawienia.fxml")
            );

            Scene obecna_scena =
                    ((Node) event.getSource()).getScene();

            obecna_scena.setRoot(nowy_widok);

        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    //++++++++++++++++++++++++++++++++++++++++++++++++++++++++ZMIANA HASŁA ++++++++++++++++++++++++++++++++++++++++++++++++++++++++

    @FXML
    public void zmiahas(javafx.event.ActionEvent event){
        try {
            Parent nowy_widok = FXMLLoader.load(
                    getClass().getResource("/zamiahasreq.fxml")
            );

            Scene obecna_scena =
                    ((Node) event.getSource()).getScene();

            obecna_scena.setRoot(nowy_widok);

        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    @FXML
    public void zat(javafx.event.ActionEvent event){
        File ustawienia = new File("ustawienia.txt");
        try(Scanner e = new Scanner(ustawienia)){
            String h = pas_has_zmia_has.getText();
            String[] u = e.nextLine().split(";");
            if(h.equals(u[0])){
                lab_inf_zmia_pas.setText("Poprawnie przyznkano dostęp");

                javafx.animation.PauseTransition pauza =
                        new javafx.animation.PauseTransition(
                                javafx.util.Duration.seconds(1)
                        );

                pauza.setOnFinished(q -> {
                    try {
                        Parent nowy_widok = FXMLLoader.load(
                                getClass().getResource("/zmiahas.fxml")
                        );
                        Scene obecna_scena =
                                ((Node) event.getSource()).getScene();
                        obecna_scena.setRoot(nowy_widok);
                    } catch (IOException ex) {
                        ex.printStackTrace();
                    }
                });
                pauza.play();
            }else{
                lab_inf_zmia_pas.setText("Niepoprawne hasło");
            }
        }catch(IOException e){
            e.printStackTrace();
        }
    }

    @FXML
    public void zatt(javafx.event.ActionEvent event) {

        File ustawienia = new File("ustawienia.txt");

        if (pas_nhas.getText().equals(pas_pnhas.getText())) {

            try {
                String[] g;

                try (Scanner o = new Scanner(ustawienia)) {
                    g = o.nextLine().split(";");
                }

                try (FileWriter p = new FileWriter(ustawienia)) {
                    p.write(pas_nhas.getText() + ";" + g[1]);
                }

                lab_inf_ust_zmia_has_potw.setText("Poprawnie zmieniono hasło");

                javafx.animation.PauseTransition pauza =
                        new javafx.animation.PauseTransition(
                                javafx.util.Duration.seconds(1)
                        );

                pauza.setOnFinished(q -> {
                    try {
                        Parent nowy_widok = FXMLLoader.load(
                                getClass().getResource("/ustawienia.fxml")
                        );

                        Scene obecna_scena =
                                ((Node) event.getSource()).getScene();

                        obecna_scena.setRoot(nowy_widok);

                    } catch (IOException ex) {
                        ex.printStackTrace();
                    }
                });

                pauza.play();

            } catch (IOException r) {
                r.printStackTrace();
            }

        } else {
            lab_inf_ust_zmia_has_potw.setText("Hasła nie są jednakowe");
        }
    }

    //++++++++++++++++++++++++++++++++++++++++++=PYTANIE O HASŁO=++++++++++++++++++++++++++++++++++++++++++++=

    @FXML
    public void zattt(javafx.event.ActionEvent event) {
        File ustawienia = new File("ustawienia.txt");
        try {
            String[] g;
            try (Scanner o = new Scanner(ustawienia)) {
                g = o.nextLine().split(";");
            }
            try (FileWriter p = new FileWriter(ustawienia)) {
                p.write(g[0] + ";" + che_pyt_has_ust.isSelected());
            }
            javafx.animation.PauseTransition pauza =
                    new javafx.animation.PauseTransition(
                            javafx.util.Duration.seconds(1)
                    );
            pauza.setOnFinished(q -> {
                try {
                    Parent nowy_widok = FXMLLoader.load(
                            getClass().getResource("/ustawienia.fxml")
                    );
                    Scene obecna_scena =
                            ((Node) event.getSource()).getScene();
                    obecna_scena.setRoot(nowy_widok);
                } catch (IOException ex) {
                    ex.printStackTrace();
                }
            });
            pauza.play();
        } catch (IOException r) {
            r.printStackTrace();
        }
    }

    @FXML
    public void pythas(javafx.event.ActionEvent event){
        try {
            Parent nowy_widok = FXMLLoader.load(
                    getClass().getResource("/pyt_has.fxml")
            );
            Scene obecna_scena =
                    ((Node) event.getSource()).getScene();
            obecna_scena.setRoot(nowy_widok);
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
}
