package com.example.pizzamaatti2;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableListValue;
import javafx.beans.value.ObservableValue;
import javafx.event.ActionEvent;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.io.*;

/**
 * Pizza-automaatti
 * Graafinen käyttöliittymä ja sen toiminnallisuus.
 *
 * Automaatin logo on luotu tekoälyllä: https://openart.ai/home
 *
 * Pizzojen kuvat ovat Ravintola FatBoyn verkkosivuilta: https://www.ravintolafatboy.fi/
 *
 *
 */
public class Pizzamaatti extends Application {

    private StackPane ikkuna;
    private Stage primaryStage;
    private BorderPane bpkori;
    private int laskuri;
    private Ostoskori ostoskori;
    private int pizzanumero = 0;
    private int valmistusaika = 10;
    private Timeline ajastin;
    private Label labeurot = new Label();
    private BorderPane bpmuokkaa;



    @Override
    public void start(Stage primaryStage) {
        this.primaryStage = primaryStage;
        this.primaryStage.setTitle("Pizzamaatti");
        this.ostoskori = new Ostoskori(); //alustetaan ohjelman käyttämä ostoskori


        avaaAloitusIkkuna();
        Scene aloitusikkuna = new Scene(ikkuna, 900,700);

        primaryStage.setScene(aloitusikkuna);

        primaryStage.show();


    }
    /**
     * rakentaa ja avaa ensimmäisen ikkunan, joka toimii etusivuna */
    private void avaaAloitusIkkuna(){
        ikkuna = new StackPane();

        //Kuvat
        Image logo = new Image("file:Kuvat/Pizza2.png");
        Image logo2 = new Image("file:Kuvat/Pizza.png");
        ImageView etulogo = new ImageView(logo); //Etusivun logo
        primaryStage.getIcons().add(logo2); // Ikonin logo
        etulogo.setFitHeight(400);
        etulogo.setFitWidth(400);

        //Napit
        Button aloita = new Button("Tilaamaan");
        aloita.setPrefSize(200, 100);
        Button poistu = new Button("Poistu");
        poistu.setPrefSize(200, 100);

        //Nappien teksti
        Font nappi = Font.font("Edwardian Script ITC", FontWeight.BOLD, 40);
        aloita.setFont(nappi);
        aloita.setTextFill(Color.BLACK);
        aloita.setStyle("-fx-background-color: lightgreen;" +
                " fx-border-color: black;" +
                "-fx-border-color: darkolivegreen;" +
                " -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.2), 5, 0, 0, 1);");
        poistu.setFont(nappi);
        poistu.setTextFill(Color.BLACK);
        poistu.setStyle("-fx-background-color: lightgreen;" +
                " fx-border-color: black;" +
                "-fx-border-color: darkolivegreen;" +
                " -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.2), 5, 0, 0, 1);");

        aloita.setOnAction(e -> tilaamaan()); // avaa tilaussivu
        poistu.setOnAction(e -> poistumaan()); // varmistaa halutaanko poistua


        Label etusivuTeksti = new Label("Pizzamaatti");
        etusivuTeksti.setFont(Font.font("Edwardian Script ITC", FontWeight.BOLD, 60));
        etusivuTeksti.setTextFill(Color.RED);

        HBox nappiBox = new HBox(aloita, poistu);
        nappiBox.setSpacing(15);
        nappiBox.setAlignment(Pos.CENTER);
        VBox etusivuBox = new VBox(etulogo, etusivuTeksti, nappiBox);
        etusivuBox.setAlignment(Pos.CENTER);
        etusivuBox.setSpacing(15);

        ikkuna.setStyle("-fx-background-color: beige");

        ikkuna.getChildren().add(etusivuBox);
    }

    /**
     * rakentaa ja avaa ruokalista-sivun, jossa asiakas näkee mahdolliset
     * tilausvaihtoehdot sekä ostoskorinsa sisällön
     */
    private void tilaamaan(){
        BorderPane bpmain = new BorderPane();
        bpmain.setStyle("-fx-background-color: beige");

        GridPane paaNakyma = new GridPane();
        paaNakyma.setPadding(new Insets(20, 20, 20, 20));
        paaNakyma.setHgap(30);
        paaNakyma.setVgap(30);

        //Napit
        Font nappi = Font.font("Edwardian Script ITC", FontWeight.BOLD, 25);
            //Opera
        Button btopera = new Button("Opera");
        btopera.setPrefSize(200, 40);
        btopera.setStyle("-fx-background-color: lightgreen;" +
                " -fx-border-color: black;" +
                "-fx-border-color: darkolivegreen;" +
                " -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.2), 5, 0, 0, 1);");
        btopera.setFont(nappi);
        Text operataytteet = new Text("Täytteet: Kinkku, Ananas, Tonnikala");
        operataytteet.setFill(Color.BLACK);
        Image imopera = new Image("file:Kuvat/opera.jpg");
        ImageView ivopera = new ImageView(imopera);
        ivopera.setFitWidth(200);
        ivopera.setFitHeight(100);
        VBox operabox = new VBox();
        Label operahinta = new Label("11€");
        operahinta.setFont(Font.font("Impact", FontWeight.BOLD, 25));
        operabox.getChildren().addAll(ivopera, btopera, operataytteet, operahinta);
        operabox.setSpacing(5);
        operabox.setAlignment(Pos.CENTER_RIGHT);

            //Hawaii
        Button bthawaii = new Button("Hawaii");
        bthawaii.setPrefSize(200, 40);
        bthawaii.setStyle("-fx-background-color: lightgreen;" +
                " -fx-border-color: black;" +
                "-fx-border-color: darkolivegreen;" +
                " -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.2), 5, 0, 0, 1);");
        bthawaii.setFont(nappi);
        Text hawaiitaytteet = new Text("Täytteet: Kinkku, Ananas, Aurajuusto");
        hawaiitaytteet.setFill(Color.BLACK);
        Image imhawaii = new Image("file:Kuvat/havaii.jpg");
        ImageView ivhawaii = new ImageView(imhawaii);
        ivhawaii.setFitWidth(200);
        ivhawaii.setFitHeight(100);
        VBox hawaiibox = new VBox();
        Label hawaiihinta = new Label("11€");
        hawaiihinta.setFont(Font.font("Impact", FontWeight.BOLD, 25));
        hawaiibox.getChildren().addAll(ivhawaii, bthawaii, hawaiitaytteet, hawaiihinta);    hawaiibox.setSpacing(5);hawaiibox.setAlignment(Pos.CENTER_RIGHT);

            //Bolognese
        Button btbolo = new Button("Bolognese");
        btbolo.setPrefSize(200, 40);
        btbolo.setStyle("-fx-background-color: lightgreen;" +
                " -fx-border-color: black;" +
                "-fx-border-color: darkolivegreen;" +
                " -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.2), 5, 0, 0, 1);");
        btbolo.setFont(nappi);
        Text bolotaytteet = new Text("Täytteet: Jauhelihakastike");
        bolotaytteet.setFill(Color.BLACK);
        Image imbolo = new Image("file:Kuvat/bolognese.jpg");
        ImageView ivbolo = new ImageView(imbolo);
        ivbolo.setFitWidth(200);
        ivbolo.setFitHeight(100);
        ivbolo.setRotate(180);
        VBox bolobox = new VBox();
        Label bolohinta = new Label("9€");
        bolohinta.setFont(Font.font("Impact", FontWeight.BOLD, 25));
        bolobox.getChildren().addAll(ivbolo, btbolo, bolotaytteet, bolohinta);
        bolobox.setSpacing(5);
        bolobox.setAlignment(Pos.CENTER_RIGHT);

        //Quatro
        Button btquatro = new Button("Quatro");
        btquatro.setPrefSize(200, 40);
        btquatro.setStyle("-fx-background-color: lightgreen;" +
                " -fx-border-color: black;" +
                "-fx-border-color: darkolivegreen;" +
                " -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.2), 5, 0, 0, 1);");
        btquatro.setFont(nappi);
        Text quatrotaytteet = new Text("Täytteet: Kinkku, Katkarapu,\nHerkkuieni, Tonnikala");
        quatrotaytteet.setTextAlignment(TextAlignment.RIGHT);
        quatrotaytteet.setFill(Color.BLACK);
        Image imquatro = new Image("file:Kuvat/quatro.jpg");
        ImageView ivquatro = new ImageView(imquatro);
        ivquatro.setFitWidth(200);
        ivquatro.setFitHeight(100);
        VBox quatrobox = new VBox();
        Label quatrohinta = new Label("12€");
        quatrohinta.setFont(Font.font("Impact", FontWeight.BOLD, 25));
        quatrobox.getChildren().addAll(ivquatro, btquatro, quatrotaytteet, quatrohinta);
        quatrobox.setSpacing(5);
        quatrobox.setAlignment(Pos.CENTER_RIGHT);

        //Kebab
        Button btkebab = new Button("Kebab");
        btkebab.setPrefSize(200, 40);
        btkebab.setStyle("-fx-background-color: lightgreen;" +
                " -fx-border-color: black;" +
                "-fx-border-color: darkolivegreen;" +
                " -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.2), 5, 0, 0, 1);");
        btkebab.setFont(nappi);
        Text kebabtaytteet = new Text("Täytteet: Kebab, Tomaatti, Jalapeno,\nPunasipuli, Aurajuusto");
        kebabtaytteet.setTextAlignment(TextAlignment.RIGHT);
        kebabtaytteet.setFill(Color.BLACK);
        Image imkebab = new Image("file:Kuvat/kebab.jpg");
        ImageView ivkebab = new ImageView(imkebab);
        ivkebab.setFitWidth(200);
        ivkebab.setFitHeight(100);
        VBox kebabbox = new VBox();
        Label kebabhinta = new Label("13€");
        kebabhinta.setFont(Font.font("Impact", FontWeight.BOLD, 25));
        kebabbox.getChildren().addAll(ivkebab, btkebab, kebabtaytteet, kebabhinta);
        kebabbox.setSpacing(5);
        kebabbox.setAlignment(Pos.CENTER_RIGHT);

        //Fantasia
        Button btfantasia = new Button("Fantasia");
        btfantasia.setPrefSize(200, 40);
        btfantasia.setStyle("-fx-background-color: lightgreen;" +
                " -fx-border-color: black;" +
                "-fx-border-color: darkolivegreen;" +
                " -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.2), 5, 0, 0, 1);");
        btfantasia.setFont(nappi);
        Text fantasiataytteet = new Text("Täytteet: 4 täytettä\noman valinnan mukaan");
        fantasiataytteet.setTextAlignment(TextAlignment.RIGHT);
        fantasiataytteet.setFill(Color.BLACK);
        Image imfantasia = new Image("file:Kuvat/fantasia.jpg");
        ImageView ivfantasia = new ImageView(imfantasia);
        ivfantasia.setFitWidth(200);
        ivfantasia.setFitHeight(100);
        VBox fantasiabox = new VBox();
        Label fantasiahinta = new Label("12€");
        fantasiahinta.setFont(Font.font("Impact", FontWeight.BOLD, 25));
        fantasiabox.getChildren().addAll(ivfantasia, btfantasia, fantasiataytteet, fantasiahinta);
        fantasiabox.setSpacing(5);
        fantasiabox.setAlignment(Pos.CENTER_RIGHT);


        paaNakyma.add(bolobox, 0, 0);
        paaNakyma.add(hawaiibox, 1, 0);
        paaNakyma.add(operabox,2,0);
        paaNakyma.add(quatrobox, 0, 1);
        paaNakyma.add(kebabbox, 1, 1);
        paaNakyma.add(fantasiabox, 2, 1);

        Text valitse = new Text("Valitse pizzasi");
        valitse.setFont(Font.font("Edwardian Script ITC", FontWeight.BOLD, 60));
        VBox kori = new VBox();
        bpkori = new BorderPane();
        Text okori = new Text("Ostoskori");
        Button osta = new Button("Ostamaan");
        Button muokkaa = new Button("Muokkaa ostoskoria");
        Button tyhjenna = new Button("Tyhjennä");
        okori.setFont(Font.font("Edwardian Script ITC", FontWeight.BOLD, 35));
        okori.setFill(Color.RED);
        Button btedellinen = new Button("Edellinen tilauksesi");
        HBox hbkori = new HBox();
        hbkori.getChildren().addAll(okori, btedellinen);
        hbkori.setSpacing(90);
        bpkori.setTop(hbkori);
        Label labhinta = new Label("Hinta: ");
        labhinta.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        labeurot.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        HBox alabox = new HBox(osta, muokkaa, tyhjenna);
        HBox hbhinta = new HBox(labhinta, labeurot);
        hbhinta.setAlignment(Pos.CENTER);
        VBox vbnapitjahinta = new VBox(alabox, hbhinta);
        vbnapitjahinta.setSpacing(20);
        alabox.setAlignment(Pos.CENTER);
        alabox.setSpacing(2);
        bpkori.setBottom(vbnapitjahinta);
        bpkori.setMinHeight(500);
        kori.getChildren().add(bpkori);
        paivitaOstoskori(bpkori, ostoskori, labeurot);

        kori.setStyle("-fx-background-color: lightgreen;" + "-fx-border-color: darkolivegreen;");
        kori.setMinHeight(700);
        kori.setMinWidth(300);
        valitse.setFill(Color.RED);
        bpmain.setTop(valitse);
        bpmain.setLeft(paaNakyma);
        bpmain.setRight(kori);

        //Nappien toiminnallisuus
        btbolo.setOnAction(e -> bolotilaus());
        bthawaii.setOnAction(e -> hawatilaus());
        btopera.setOnAction(e -> operatilaus());
        btquatro.setOnAction(e -> quatrotilaus());
        btkebab.setOnAction(e -> kebabtilaus());
        btfantasia.setOnAction(e -> fantasiatilaus());
        tyhjenna.setOnAction(e -> tyhjennakori(bpkori, ostoskori));
        osta.setOnAction(e -> tarkistakori());
        btedellinen.setOnAction(e -> tuoedellinen());
        muokkaa.setOnAction(e -> muokkaakoria());




        Scene ikkuna2 = new Scene(bpmain, 1000, 700);

        primaryStage.setScene(ikkuna2);
    }

    /**
     * rakentaa ja avaa poistumis-ikkunan, jossa asiakas vahvistaa tai peruu poistumisensa
     */
    private void poistumaan(){
        Stage poistutaanko = new Stage();
        poistutaanko.setTitle("Poistutaanko?");
        poistutaanko.initOwner(primaryStage);
        Image logo = new Image("file:Kuvat/Pizza.png");
        poistutaanko.getIcons().add(logo);
        Label vahvistus = new Label("Etkö olekaan nälkäinen?");

        Button nalka = new Button("Olen");
        Button poistu = new Button("Poistu");

        poistu.setOnAction(e ->{
            primaryStage.close();
            poistutaanko.close();
        });

        nalka.setOnAction(e -> poistutaanko.close());

        HBox hbox = new HBox(nalka, poistu);
        hbox.setSpacing(10);
        hbox.setAlignment(Pos.CENTER);
        VBox vbox = new VBox(vahvistus, hbox);
        vbox.setSpacing(20);
        vbox.setAlignment(Pos.CENTER);

        Scene scene = new Scene(vbox, 300, 150);
        poistutaanko.setScene(scene);

        poistutaanko.show();



    }

    /**
     * Rakentaa ja avaa ikkunan Bolognese-pizzan tilausta varten
     */
    private void bolotilaus(){
        BorderPane bpbolo = new BorderPane();
        bpbolo.setStyle("-fx-background-color: beige");
        Image imagebolo = new Image("file:Kuvat/bolognese2.jpg");
        ImageView ivbolo = new ImageView(imagebolo);
        ivbolo.setFitHeight(150);
        ivbolo.setFitWidth(400);
        bpbolo.setTop(ivbolo);

        //Napit
        Button btlisaabolo = new Button("Lisää ostoskoriin");
        Button btperubolo = new Button("Peruuta");
        HBox bolonapit = new HBox(btlisaabolo, btperubolo);
        bolonapit.setAlignment(Pos.CENTER);
        bolonapit.setSpacing(10);
        bpbolo.setBottom(bolonapit);

        //Toiminnot
        BorderPane bolotoiminnot = new BorderPane();
        bolotoiminnot.setPadding(new Insets(5,5,5,5));
        Text txbolo = new Text("Bolognese");
        txbolo.setFont(Font.font("Edwardian Script ITC", FontWeight.BOLD, 60));
        txbolo.setFill(Color.RED);
        bolotoiminnot.setTop(txbolo);

        Text bolopohja = new Text("Valitse pohja");
        bolopohja.setFont(Font.font("Edwardian Script ITC", FontWeight.BOLD, 40));
        GridPane pohjataulukko = new GridPane();
        pohjataulukko.setVgap(5);
        pohjataulukko.setHgap(10);
        Label labnormaali = new Label("Tavallinen pizzapohja");
        Label labtays = new Label("Täysjyväpizzapohja");
        CheckBox cbnormaali = new CheckBox();
        cbnormaali.setSelected(true);
        CheckBox cbtaysjyva = new CheckBox();
        pohjataulukko.add(cbnormaali, 0,0);
        pohjataulukko.add(cbtaysjyva, 0,1);
        pohjataulukko.add(labnormaali, 1,0);
        pohjataulukko.add(labtays, 1,1);
        VBox pohjatpystyyn = new VBox(bolopohja, pohjataulukko);
        pohjatpystyyn.setSpacing(10);
        HBox pohjatkeskelle = new HBox(pohjatpystyyn);
        //Varmistetaan, että jos toinen pohja valitaan, toinen poistuu
        cbnormaali.setOnAction(event -> {
            if (cbnormaali.isSelected()) {
                cbtaysjyva.setSelected(false);
            } else {
                // Varmista, että aina ainakin yksi on valittuna
                cbnormaali.setSelected(true);
            }
        });

        cbtaysjyva.setOnAction(event -> {
            if (cbtaysjyva.isSelected()) {
                cbnormaali.setSelected(false);
            } else {
                // Varmista, että aina ainakin yksi on valittuna
                cbtaysjyva.setSelected(true);
            }
        });



        Text taytteet = new Text("Täytteet");
        taytteet.setFont(Font.font("Edwardian Script ITC", FontWeight.BOLD, 40));
        GridPane gptaytteet = new GridPane();
        gptaytteet.setVgap(5);
        gptaytteet.setHgap(10);
        CheckBox cbjauheliha = new CheckBox();
        cbjauheliha.setSelected(true);
        Label labjauheliha = new Label("Jauhelihakastike");
        gptaytteet.add(cbjauheliha, 0, 0);
        gptaytteet.add(labjauheliha, 1, 0);
        VBox taytteetpystyyn = new VBox(taytteet, gptaytteet);
        taytteetpystyyn.setSpacing(10);
        HBox taytteetkeskelle = new HBox(taytteetpystyyn);




        GridPane toiminnottaulukko = new GridPane();
        toiminnottaulukko.setVgap(20);
        toiminnottaulukko.add(pohjatkeskelle, 0,0);
        toiminnottaulukko.add(taytteetkeskelle, 0, 1);
        bolotoiminnot.setCenter(toiminnottaulukko);
        bpbolo.setLeft(bolotoiminnot);


        Scene bolokehys = new Scene(bpbolo, 400, 600);
        Stage boloikkuna = new Stage();
        Image logo = new Image("file:Kuvat/Pizza.png");
        boloikkuna.getIcons().add(logo);
        boloikkuna.setScene(bolokehys);
        boloikkuna.setTitle("Bolognese");
        boloikkuna.show();

        btlisaabolo.setOnAction(e -> {
            String nimi = "Bolognese";
            String pohja = cbnormaali.isSelected() ? "Tavallinen pizzapohja" : "Täysjyväpizzapohja";
            List<String> toppings = new ArrayList<>();

            if(cbjauheliha.isSelected()){
                toppings.add("Jauhelihakastike");
            }
            int hinta = 9;
            Pizza pizzaBolognese = new Pizza(nimi, pohja, hinta);
            pizzaBolognese.lisaaTaytteet(toppings);
            ostoskori.lisaaPizza(pizzaBolognese);
            boloikkuna.close();
            paivitaOstoskori(bpkori, ostoskori, labeurot);
        });
        btperubolo.setOnAction(e -> {
            boloikkuna.close();
        });
    }

    /**
     * Rakentaa ja avaa ikkunan Hawaii-pizzan tilausta varten
     */
    private void hawatilaus(){
        BorderPane bphawa = new BorderPane();
        bphawa.setStyle("-fx-background-color: beige");
        Image imagebolo = new Image("file:Kuvat/bolognese2.jpg");
        ImageView ivbolo = new ImageView(imagebolo);
        ivbolo.setFitHeight(150);
        ivbolo.setFitWidth(400);
        bphawa.setTop(ivbolo);

        //Napit
        Button btlisaabolo = new Button("Lisää ostoskoriin");
        Button btperubolo = new Button("Peruuta");
        HBox bolonapit = new HBox(btlisaabolo, btperubolo);
        bolonapit.setAlignment(Pos.CENTER);
        bolonapit.setSpacing(10);
        bphawa.setBottom(bolonapit);

        //Toiminnot
        BorderPane bolotoiminnot = new BorderPane();
        bolotoiminnot.setPadding(new Insets(5,5,5,5));
        Text txbolo = new Text("Hawaii");
        txbolo.setFont(Font.font("Edwardian Script ITC", FontWeight.BOLD, 60));
        txbolo.setFill(Color.RED);
        bolotoiminnot.setTop(txbolo);

        Text bolopohja = new Text("Valitse pohja");
        bolopohja.setFont(Font.font("Edwardian Script ITC", FontWeight.BOLD, 40));
        GridPane pohjataulukko = new GridPane();
        pohjataulukko.setVgap(5);
        pohjataulukko.setHgap(10);
        Label labnormaali = new Label("Tavallinen pizzapohja");
        Label labtays = new Label("Täysjyväpizzapohja");
        CheckBox cbnormaali = new CheckBox();
        cbnormaali.setSelected(true);
        CheckBox cbtaysjyva = new CheckBox();
        pohjataulukko.add(cbnormaali, 0,0);
        pohjataulukko.add(cbtaysjyva, 0,1);
        pohjataulukko.add(labnormaali, 1,0);
        pohjataulukko.add(labtays, 1,1);
        VBox pohjatpystyyn = new VBox(bolopohja, pohjataulukko);
        pohjatpystyyn.setSpacing(10);
        HBox pohjatkeskelle = new HBox(pohjatpystyyn);
        //Asetetaan niin, että jos toinen pohja valitaan, toinen poistuu
        cbnormaali.setOnAction(event -> {
            if (cbnormaali.isSelected()) {
                cbtaysjyva.setSelected(false);
            } else {
                // Varmista, että aina ainakin yksi on valittuna
                cbnormaali.setSelected(true);
            }
        });

        cbtaysjyva.setOnAction(event -> {
            if (cbtaysjyva.isSelected()) {
                cbnormaali.setSelected(false);
            } else {
                // Varmista, että aina ainakin yksi on valittuna
                cbtaysjyva.setSelected(true);
            }
        });



        Text taytteet = new Text("Täytteet");
        taytteet.setFont(Font.font("Edwardian Script ITC", FontWeight.BOLD, 40));
        GridPane gptaytteet = new GridPane();
        gptaytteet.setVgap(5);
        gptaytteet.setHgap(10);
        CheckBox cbkinkku = new CheckBox();
        cbkinkku.setSelected(true);
        Label labkinkku = new Label("Kinkku");
        CheckBox cbananas = new CheckBox();
        cbananas.setSelected(true);
        Label labananas = new Label("Ananas");
        CheckBox cbaura = new CheckBox();
        cbaura.setSelected(true);
        Label labaura = new Label("Aurajuusto");
        gptaytteet.add(cbkinkku, 0, 0);
        gptaytteet.add(labkinkku, 1, 0);
        gptaytteet.add(cbananas, 0, 1);
        gptaytteet.add(labananas, 1, 1);
        gptaytteet.add(cbaura, 0, 2);
        gptaytteet.add(labaura, 1, 2);
        VBox taytteetpystyyn = new VBox(taytteet, gptaytteet);
        taytteetpystyyn.setSpacing(10);
        HBox taytteetkeskelle = new HBox(taytteetpystyyn);




        GridPane toiminnottaulukko = new GridPane();
        toiminnottaulukko.setVgap(20);
        toiminnottaulukko.add(pohjatkeskelle, 0,0);
        toiminnottaulukko.add(taytteetkeskelle, 0, 1);
        bolotoiminnot.setCenter(toiminnottaulukko);
        bphawa.setLeft(bolotoiminnot);


        Scene bolokehys = new Scene(bphawa, 400, 600);
        Stage boloikkuna = new Stage();
        Image logo = new Image("file:Kuvat/Pizza.png");
        boloikkuna.getIcons().add(logo);
        boloikkuna.setScene(bolokehys);
        boloikkuna.setTitle("Hawaii");
        boloikkuna.show();

        btlisaabolo.setOnAction(e -> {
            String nimi = "Hawaii";
            String pohja = cbnormaali.isSelected() ? "Tavallinen pizzapohja" : "Täysjyväpizzapohja";
            List<String> toppings = new ArrayList<>();

            if(cbkinkku.isSelected()){
                toppings.add("Kinkku");
            }
            if(cbananas.isSelected()){
                toppings.add("Ananas");
            }
            if(cbaura.isSelected()){
                toppings.add("Aurajuusto");
            }
            int hinta = 11;
            Pizza pizzaHawaii = new Pizza(nimi, pohja, hinta);
            pizzaHawaii.lisaaTaytteet(toppings);
            ostoskori.lisaaPizza(pizzaHawaii);
            boloikkuna.close();
            paivitaOstoskori(bpkori, ostoskori, labeurot);
        });
        btperubolo.setOnAction(e -> {
            boloikkuna.close();
        });
    }

    /**
     * Rakentaa ja avaa ikkunan Opera-pizzan tilausta varten
     */
    private void operatilaus(){
        BorderPane bphawa = new BorderPane();
        bphawa.setStyle("-fx-background-color: beige");
        Image imagebolo = new Image("file:Kuvat/opera2.jpg");
        ImageView ivbolo = new ImageView(imagebolo);
        ivbolo.setFitHeight(150);
        ivbolo.setFitWidth(400);
        bphawa.setTop(ivbolo);

        //Napit
        Button btlisaabolo = new Button("Lisää ostoskoriin");
        Button btperubolo = new Button("Peruuta");
        HBox bolonapit = new HBox(btlisaabolo, btperubolo);
        bolonapit.setAlignment(Pos.CENTER);
        bolonapit.setSpacing(10);
        bphawa.setBottom(bolonapit);

        //Toiminnot
        BorderPane bolotoiminnot = new BorderPane();
        bolotoiminnot.setPadding(new Insets(5,5,5,5));
        Text txbolo = new Text("Opera");
        txbolo.setFont(Font.font("Edwardian Script ITC", FontWeight.BOLD, 60));
        txbolo.setFill(Color.RED);
        bolotoiminnot.setTop(txbolo);

        Text bolopohja = new Text("Valitse pohja");
        bolopohja.setFont(Font.font("Edwardian Script ITC", FontWeight.BOLD, 40));
        GridPane pohjataulukko = new GridPane();
        pohjataulukko.setVgap(5);
        pohjataulukko.setHgap(10);
        Label labnormaali = new Label("Tavallinen pizzapohja");
        Label labtays = new Label("Täysjyväpizzapohja");
        CheckBox cbnormaali = new CheckBox();
        cbnormaali.setSelected(true);
        CheckBox cbtaysjyva = new CheckBox();
        pohjataulukko.add(cbnormaali, 0,0);
        pohjataulukko.add(cbtaysjyva, 0,1);
        pohjataulukko.add(labnormaali, 1,0);
        pohjataulukko.add(labtays, 1,1);
        VBox pohjatpystyyn = new VBox(bolopohja, pohjataulukko);
        pohjatpystyyn.setSpacing(10);
        HBox pohjatkeskelle = new HBox(pohjatpystyyn);
        //Asetetaan niin, että jos toinen pohja valitaan, toinen poistuu
        cbnormaali.setOnAction(event -> {
            if (cbnormaali.isSelected()) {
                cbtaysjyva.setSelected(false);
            } else {
                // Varmista, että aina ainakin yksi on valittuna
                cbnormaali.setSelected(true);
            }
        });

        cbtaysjyva.setOnAction(event -> {
            if (cbtaysjyva.isSelected()) {
                cbnormaali.setSelected(false);
            } else {
                // Varmista, että aina ainakin yksi on valittuna
                cbtaysjyva.setSelected(true);
            }
        });



        Text taytteet = new Text("Täytteet");
        taytteet.setFont(Font.font("Edwardian Script ITC", FontWeight.BOLD, 40));
        GridPane gptaytteet = new GridPane();
        gptaytteet.setVgap(5);
        gptaytteet.setHgap(10);
        CheckBox cbkinkku = new CheckBox();
        cbkinkku.setSelected(true);
        Label labkinkku = new Label("Kinkku");
        CheckBox cbananas = new CheckBox();
        cbananas.setSelected(true);
        Label labananas = new Label("Ananas");
        CheckBox cbtonni = new CheckBox();
        cbtonni.setSelected(true);
        Label labtonni = new Label("Tonnikala");
        gptaytteet.add(cbkinkku, 0, 0);
        gptaytteet.add(labkinkku, 1, 0);
        gptaytteet.add(cbananas, 0, 1);
        gptaytteet.add(labananas, 1, 1);
        gptaytteet.add(cbtonni, 0, 2);
        gptaytteet.add(labtonni, 1, 2);
        VBox taytteetpystyyn = new VBox(taytteet, gptaytteet);
        taytteetpystyyn.setSpacing(10);
        HBox taytteetkeskelle = new HBox(taytteetpystyyn);




        GridPane toiminnottaulukko = new GridPane();
        toiminnottaulukko.setVgap(20);
        toiminnottaulukko.add(pohjatkeskelle, 0,0);
        toiminnottaulukko.add(taytteetkeskelle, 0, 1);
        bolotoiminnot.setCenter(toiminnottaulukko);
        bphawa.setLeft(bolotoiminnot);


        Scene bolokehys = new Scene(bphawa, 400, 600);
        Stage boloikkuna = new Stage();
        Image logo = new Image("file:Kuvat/Pizza.png");
        boloikkuna.getIcons().add(logo);
        boloikkuna.setScene(bolokehys);
        boloikkuna.setTitle("Opera");
        boloikkuna.show();

        btlisaabolo.setOnAction(e -> {
            String nimi = "Opera";
            String pohja = cbnormaali.isSelected() ? "Tavallinen pizzapohja" : "Täysjyväpizzapohja";
            List<String> toppings = new ArrayList<>();

            if(cbkinkku.isSelected()){
                toppings.add("Kinkku");
            }
            if(cbananas.isSelected()){
                toppings.add("Ananas");
            }
            if(cbtonni.isSelected()){
                toppings.add("Tonnikala");
            }
            int hinta = 11;
            Pizza pizzaOpera = new Pizza(nimi, pohja, hinta);
            pizzaOpera.lisaaTaytteet(toppings);
            ostoskori.lisaaPizza(pizzaOpera);
            boloikkuna.close();
            paivitaOstoskori(bpkori, ostoskori, labeurot);
        });
        btperubolo.setOnAction(e -> {
            boloikkuna.close();
        });
    }

    /**
     * Rakentaa ja avaa ikkunan Quatro-pizzan tilausta varten
     */
    private void quatrotilaus(){
        BorderPane bpbolo = new BorderPane();
        bpbolo.setStyle("-fx-background-color: beige");
        Image imagebolo = new Image("file:Kuvat/quatro2.jpg");
        ImageView ivbolo = new ImageView(imagebolo);
        ivbolo.setFitHeight(150);
        ivbolo.setFitWidth(400);
        bpbolo.setTop(ivbolo);

        //Napit
        Button btlisaabolo = new Button("Lisää ostoskoriin");
        Button btperubolo = new Button("Peruuta");
        HBox bolonapit = new HBox(btlisaabolo, btperubolo);
        bolonapit.setAlignment(Pos.CENTER);
        bolonapit.setSpacing(10);
        bpbolo.setBottom(bolonapit);

        //Toiminnot
        BorderPane bolotoiminnot = new BorderPane();
        bolotoiminnot.setPadding(new Insets(5,5,5,5));
        Text txbolo = new Text("Quatro");
        txbolo.setFont(Font.font("Edwardian Script ITC", FontWeight.BOLD, 60));
        txbolo.setFill(Color.RED);
        bolotoiminnot.setTop(txbolo);

        Text bolopohja = new Text("Valitse pohja");
        bolopohja.setFont(Font.font("Edwardian Script ITC", FontWeight.BOLD, 40));
        GridPane pohjataulukko = new GridPane();
        pohjataulukko.setVgap(5);
        pohjataulukko.setHgap(10);
        Label labnormaali = new Label("Tavallinen pizzapohja");
        Label labtays = new Label("Täysjyväpizzapohja");
        CheckBox cbnormaali = new CheckBox();
        cbnormaali.setSelected(true);
        CheckBox cbtaysjyva = new CheckBox();
        pohjataulukko.add(cbnormaali, 0,0);
        pohjataulukko.add(cbtaysjyva, 0,1);
        pohjataulukko.add(labnormaali, 1,0);
        pohjataulukko.add(labtays, 1,1);
        VBox pohjatpystyyn = new VBox(bolopohja, pohjataulukko);
        pohjatpystyyn.setSpacing(10);
        HBox pohjatkeskelle = new HBox(pohjatpystyyn);
        //Asetetaan niin, että jos toinen pohja valitaan, toinen poistuu
        cbnormaali.setOnAction(event -> {
            if (cbnormaali.isSelected()) {
                cbtaysjyva.setSelected(false);
            } else {
                // Varmista, että aina ainakin yksi on valittuna
                cbnormaali.setSelected(true);
            }
        });

        cbtaysjyva.setOnAction(event -> {
            if (cbtaysjyva.isSelected()) {
                cbnormaali.setSelected(false);
            } else {
                // Varmista, että aina ainakin yksi on valittuna
                cbtaysjyva.setSelected(true);
            }
        });



        Text taytteet = new Text("Täytteet");
        taytteet.setFont(Font.font("Edwardian Script ITC", FontWeight.BOLD, 40));
        GridPane gptaytteet = new GridPane();
        gptaytteet.setVgap(5);
        gptaytteet.setHgap(10);
        CheckBox cbkinkku = new CheckBox();
        cbkinkku.setSelected(true);
        Label labkinkku = new Label("Kinkku");
        CheckBox cbkatka = new CheckBox();
        cbkatka.setSelected(true);
        Label labkatka = new Label("Katkarapu");
        CheckBox cbsieni = new CheckBox();
        cbsieni.setSelected(true);
        Label labsieni = new Label("Herkkusieni");
        CheckBox cbtonni = new CheckBox();
        cbtonni.setSelected(true);
        Label labtonni = new Label("Tonnikala");
        gptaytteet.add(cbkinkku, 0, 0);
        gptaytteet.add(labkinkku, 1, 0);
        gptaytteet.add(cbkatka, 0, 1);
        gptaytteet.add(labkatka, 1, 1);
        gptaytteet.add(cbsieni, 0, 2);
        gptaytteet.add(labsieni, 1, 2);
        gptaytteet.add(cbtonni, 0, 3);
        gptaytteet.add(labtonni, 1, 3);
        VBox taytteetpystyyn = new VBox(taytteet, gptaytteet);
        taytteetpystyyn.setSpacing(10);
        HBox taytteetkeskelle = new HBox(taytteetpystyyn);




        GridPane toiminnottaulukko = new GridPane();
        toiminnottaulukko.setVgap(20);
        toiminnottaulukko.add(pohjatkeskelle, 0,0);
        toiminnottaulukko.add(taytteetkeskelle, 0, 1);
        bolotoiminnot.setCenter(toiminnottaulukko);
        bpbolo.setLeft(bolotoiminnot);


        Scene bolokehys = new Scene(bpbolo, 400, 600);
        Stage boloikkuna = new Stage();
        Image logo = new Image("file:Kuvat/Pizza.png");
        boloikkuna.getIcons().add(logo);
        boloikkuna.setScene(bolokehys);
        boloikkuna.setTitle("Quatro");
        boloikkuna.show();

        btlisaabolo.setOnAction(e -> {
            String nimi = "Quatro";
            String pohja = cbnormaali.isSelected() ? "Tavallinen pizzapohja" : "Täysjyväpizzapohja";
            List<String> toppings = new ArrayList<>();

            if(cbkinkku.isSelected()){
                toppings.add("Kinkku");
            }
            if(cbkatka.isSelected()){
                toppings.add("Katkarapu");
            }
            if(cbsieni.isSelected()){
                toppings.add("Herkkusieni");
            }
            if(cbtonni.isSelected()){
                toppings.add("Tonnikala");
            }
            int hinta = 12;
            Pizza pizzaQuatro = new Pizza(nimi, pohja, hinta);
            pizzaQuatro.lisaaTaytteet(toppings);
            ostoskori.lisaaPizza(pizzaQuatro);
            boloikkuna.close();
            paivitaOstoskori(bpkori, ostoskori, labeurot);
        });
        btperubolo.setOnAction(e -> {
            boloikkuna.close();
        });
    }

    /**
     * Rakentaa ja avaa ikkunan Kebab-pizzan tilausta varten
     */
    private void kebabtilaus(){
        BorderPane bpbolo = new BorderPane();
        bpbolo.setStyle("-fx-background-color: beige");
        Image imagebolo = new Image("file:Kuvat/kebab2.jpg");
        ImageView ivbolo = new ImageView(imagebolo);
        ivbolo.setFitHeight(150);
        ivbolo.setFitWidth(400);
        bpbolo.setTop(ivbolo);

        //Napit
        Button btlisaabolo = new Button("Lisää ostoskoriin");
        Button btperubolo = new Button("Peruuta");
        HBox bolonapit = new HBox(btlisaabolo, btperubolo);
        bolonapit.setAlignment(Pos.CENTER);
        bolonapit.setSpacing(10);
        bpbolo.setBottom(bolonapit);

        //Toiminnot
        BorderPane bolotoiminnot = new BorderPane();
        bolotoiminnot.setPadding(new Insets(5,5,5,5));
        Text txbolo = new Text("Kebab");
        txbolo.setFont(Font.font("Edwardian Script ITC", FontWeight.BOLD, 60));
        txbolo.setFill(Color.RED);
        bolotoiminnot.setTop(txbolo);

        Text bolopohja = new Text("Valitse pohja");
        bolopohja.setFont(Font.font("Edwardian Script ITC", FontWeight.BOLD, 40));
        GridPane pohjataulukko = new GridPane();
        pohjataulukko.setVgap(5);
        pohjataulukko.setHgap(10);
        Label labnormaali = new Label("Tavallinen pizzapohja");
        Label labtays = new Label("Täysjyväpizzapohja");
        CheckBox cbnormaali = new CheckBox();
        cbnormaali.setSelected(true);
        CheckBox cbtaysjyva = new CheckBox();
        pohjataulukko.add(cbnormaali, 0,0);
        pohjataulukko.add(cbtaysjyva, 0,1);
        pohjataulukko.add(labnormaali, 1,0);
        pohjataulukko.add(labtays, 1,1);
        VBox pohjatpystyyn = new VBox(bolopohja, pohjataulukko);
        pohjatpystyyn.setSpacing(10);
        HBox pohjatkeskelle = new HBox(pohjatpystyyn);
        //Asetetaan niin, että jos toinen pohja valitaan, toinen poistuu
        cbnormaali.setOnAction(event -> {
            if (cbnormaali.isSelected()) {
                cbtaysjyva.setSelected(false);
            } else {
                // Varmista, että aina ainakin yksi on valittuna
                cbnormaali.setSelected(true);
            }
        });

        cbtaysjyva.setOnAction(event -> {
            if (cbtaysjyva.isSelected()) {
                cbnormaali.setSelected(false);
            } else {
                // Varmista, että aina ainakin yksi on valittuna
                cbtaysjyva.setSelected(true);
            }
        });



        Text taytteet = new Text("Täytteet");
        taytteet.setFont(Font.font("Edwardian Script ITC", FontWeight.BOLD, 40));
        GridPane gptaytteet = new GridPane();
        gptaytteet.setVgap(5);
        gptaytteet.setHgap(10);
        CheckBox cbkebab = new CheckBox();
        cbkebab.setSelected(true);
        Label labkebab = new Label("Kebab");
        CheckBox cbtomaatti = new CheckBox();
        cbtomaatti.setSelected(true);
        Label labtomaatti = new Label("Tomaatti");
        CheckBox cbjalapeno = new CheckBox();
        cbjalapeno.setSelected(true);
        Label labjalapeno = new Label("Jalapeno");
        CheckBox cbsipuli = new CheckBox();
        cbsipuli.setSelected(true);
        Label labsipuli = new Label("Punasipuli");
        CheckBox cbaura = new CheckBox();
        cbaura.setSelected(true);
        Label labaura = new Label("Aurajuusto");
        gptaytteet.add(cbkebab, 0, 0);
        gptaytteet.add(labkebab, 1, 0);
        gptaytteet.add(cbtomaatti, 0, 1);
        gptaytteet.add(labtomaatti, 1, 1);
        gptaytteet.add(cbjalapeno, 0, 2);
        gptaytteet.add(labjalapeno, 1, 2);
        gptaytteet.add(cbsipuli, 0, 3);
        gptaytteet.add(labsipuli, 1, 3);
        gptaytteet.add(cbaura, 0, 4);
        gptaytteet.add(labaura, 1, 4);
        VBox taytteetpystyyn = new VBox(taytteet, gptaytteet);
        taytteetpystyyn.setSpacing(10);
        HBox taytteetkeskelle = new HBox(taytteetpystyyn);




        GridPane toiminnottaulukko = new GridPane();
        toiminnottaulukko.setVgap(20);
        toiminnottaulukko.add(pohjatkeskelle, 0,0);
        toiminnottaulukko.add(taytteetkeskelle, 0, 1);
        bolotoiminnot.setCenter(toiminnottaulukko);
        bpbolo.setLeft(bolotoiminnot);


        Scene bolokehys = new Scene(bpbolo, 400, 600);
        Stage boloikkuna = new Stage();
        Image logo = new Image("file:Kuvat/Pizza.png");
        boloikkuna.getIcons().add(logo);
        boloikkuna.setScene(bolokehys);
        boloikkuna.setTitle("Kebab");
        boloikkuna.show();

        btlisaabolo.setOnAction(e -> {
            String nimi = "Kebab";
            String pohja = cbnormaali.isSelected() ? "Tavallinen pizzapohja" : "Täysjyväpizzapohja";
            List<String> toppings = new ArrayList<>();

            if(cbkebab.isSelected()){
                toppings.add("Kebab");
            }
            if(cbtomaatti.isSelected()){
                toppings.add("Tomaatti");
            }
            if(cbjalapeno.isSelected()){
                toppings.add("Jalapeno");
            }
            if(cbsipuli.isSelected()){
                toppings.add("Punasipuli");
            }
            if(cbaura.isSelected()){
                toppings.add("Aurajuusto");
            }
            int hinta = 13;
            Pizza pizzaKebab = new Pizza(nimi, pohja, hinta);
            pizzaKebab.lisaaTaytteet(toppings);
            ostoskori.lisaaPizza(pizzaKebab);
            boloikkuna.close();
            paivitaOstoskori(bpkori, ostoskori, labeurot);
        });
        btperubolo.setOnAction(e -> {
            boloikkuna.close();
        });
    }

    /**
     * Rakentaa ja avaa ikkunan Fantasia-pizzan tilausta varten
     */
    private void fantasiatilaus(){
        BorderPane bpbolo = new BorderPane();
        bpbolo.setStyle("-fx-background-color: beige");
        Image imagebolo = new Image("file:Kuvat/fantasia2.jpg");
        ImageView ivbolo = new ImageView(imagebolo);
        ivbolo.setFitHeight(150);
        ivbolo.setFitWidth(400);
        bpbolo.setTop(ivbolo);

        //Napit
        Button btlisaabolo = new Button("Lisää ostoskoriin");
        Button btperubolo = new Button("Peruuta");
        HBox bolonapit = new HBox(btlisaabolo, btperubolo);
        bolonapit.setAlignment(Pos.CENTER);
        bolonapit.setSpacing(10);
        bpbolo.setBottom(bolonapit);

        //Toiminnot
        BorderPane bolotoiminnot = new BorderPane();
        bolotoiminnot.setPadding(new Insets(5,5,5,5));
        Text txbolo = new Text("Fantasia");
        txbolo.setFont(Font.font("Edwardian Script ITC", FontWeight.BOLD, 60));
        txbolo.setFill(Color.RED);
        bolotoiminnot.setTop(txbolo);

        Text bolopohja = new Text("Valitse pohja");
        bolopohja.setFont(Font.font("Edwardian Script ITC", FontWeight.BOLD, 40));
        GridPane pohjataulukko = new GridPane();
        pohjataulukko.setVgap(5);
        pohjataulukko.setHgap(10);
        Label labnormaali = new Label("Tavallinen pizzapohja");
        Label labtays = new Label("Täysjyväpizzapohja");
        CheckBox cbnormaali = new CheckBox();
        cbnormaali.setSelected(true);
        CheckBox cbtaysjyva = new CheckBox();
        pohjataulukko.add(cbnormaali, 0,0);
        pohjataulukko.add(cbtaysjyva, 0,1);
        pohjataulukko.add(labnormaali, 1,0);
        pohjataulukko.add(labtays, 1,1);
        VBox pohjatpystyyn = new VBox(bolopohja, pohjataulukko);
        pohjatpystyyn.setSpacing(10);
        HBox pohjatkeskelle = new HBox(pohjatpystyyn);
        //Asetetaan niin, että jos toinen pohja valitaan, toinen poistuu
        cbnormaali.setOnAction(event -> {
            if (cbnormaali.isSelected()) {
                cbtaysjyva.setSelected(false);
            } else {
                // Varmista, että aina ainakin yksi on valittuna
                cbnormaali.setSelected(true);
            }
        });

        cbtaysjyva.setOnAction(event -> {
            if (cbtaysjyva.isSelected()) {
                cbnormaali.setSelected(false);
            } else {
                // Varmista, että aina ainakin yksi on valittuna
                cbtaysjyva.setSelected(true);
            }
        });



        Text taytteet = new Text("Täytteet");
        taytteet.setFont(Font.font("Edwardian Script ITC", FontWeight.BOLD, 40));
        Text valitse4 = new Text("Valitse korkeintaan neljä täytettä");
        HBox hbtaytteet = new HBox(taytteet, valitse4);
        hbtaytteet.setAlignment(Pos.BOTTOM_LEFT);
        hbtaytteet.setSpacing(10);
        GridPane gptaytteet = new GridPane();
        /**
         * laskuri pitää kirjaa montako täytettä on valittuna
         */
        laskuri = 0;
        gptaytteet.setVgap(5);
        gptaytteet.setHgap(10);
        CheckBox cbananas = new CheckBox();
        Label labananas = new Label("Ananas");
        CheckBox cbaurajuusto = new CheckBox();
        Label labaurajuusto = new Label("Aurajuusto");
        CheckBox cbchili = new CheckBox();
        Label labchili = new Label("Chili");
        CheckBox cbsieni = new CheckBox();
        Label labsieni = new Label("Herkkusieni");
        CheckBox cbjalapeno = new CheckBox();
        Label labjalapeno = new Label("Jalapeno");
        CheckBox cbjauhe = new CheckBox();
        Label labjauhe = new Label("Jauheliha");
        CheckBox cbkana = new CheckBox();
        Label labkana = new Label("Kana");
        CheckBox cbkananmuna = new CheckBox();
        Label labkananmuna = new Label("Kananmuna");
        CheckBox cbkatka = new CheckBox();
        Label labkatka = new Label("Katkarapu");
        CheckBox cbkebab = new CheckBox();
        Label labkebab = new Label("Kebab");
        CheckBox cbkinkku = new CheckBox();
        Label labkinkku = new Label("Kinkku");
        CheckBox cboliivi = new CheckBox();
        Label laboliivi = new Label("Oliivi");
        CheckBox cbpaprika = new CheckBox();
        Label labpaprika = new Label("Paprika");
        CheckBox cbpekoni = new CheckBox();
        Label labpekoni = new Label("Pekoni");
        CheckBox cbpepperoni = new CheckBox();
        Label labpepperoni = new Label("Pepperoni");
        CheckBox cbsipuli = new CheckBox();
        Label labsipuli = new Label("Punasipuli");
        CheckBox cbtomaatti = new CheckBox();
        CheckBox cbsalami = new CheckBox();
        Label labsalami = new Label("Salami");
        Label labtomaatti = new Label("Tomaatti");
        CheckBox cbtonni = new CheckBox();
        Label labtonni = new Label("Tonnikala");
        CheckBox cbtuplajuusto = new CheckBox();
        Label labtuplajuusto = new Label("Tuplajuusto");
        gptaytteet.add(cbananas, 0, 0);
        gptaytteet.add(labananas, 1, 0);
        gptaytteet.add(cbaurajuusto, 0, 1);
        gptaytteet.add(labaurajuusto, 1, 1);
        gptaytteet.add(cbchili, 0, 2);
        gptaytteet.add(labchili, 1, 2);
        gptaytteet.add(cbsieni, 0, 3);
        gptaytteet.add(labsieni, 1, 3);
        gptaytteet.add(cbjalapeno, 0, 4);
        gptaytteet.add(labjalapeno, 1, 4);
        gptaytteet.add(cbjauhe, 0, 5);
        gptaytteet.add(labjauhe, 1, 5);
        gptaytteet.add(cbkana, 0, 6);
        gptaytteet.add(labkana, 1, 6);
        gptaytteet.add(new Label(""),2, 0);
        gptaytteet.add(cbkananmuna, 3, 0);
        gptaytteet.add(labkananmuna, 4, 0);
        gptaytteet.add(cbkatka, 3, 1);
        gptaytteet.add(labkatka, 4, 1);
        gptaytteet.add(cbkebab, 3, 2);
        gptaytteet.add(labkebab, 4, 2);
        gptaytteet.add(cbkinkku, 3, 3);
        gptaytteet.add(labkinkku, 4, 3);
        gptaytteet.add(cboliivi, 3, 4);
        gptaytteet.add(laboliivi, 4, 4);
        gptaytteet.add(cbpaprika, 3, 5);
        gptaytteet.add(labpaprika, 4, 5);
        gptaytteet.add(cbpekoni, 3, 6);
        gptaytteet.add(labpekoni, 4, 6);
        gptaytteet.add(new Label(""),5, 0);
        gptaytteet.add(cbpepperoni, 6, 0);
        gptaytteet.add(labpepperoni, 7, 0);
        gptaytteet.add(cbsipuli, 6, 1);
        gptaytteet.add(labsipuli, 7, 1);
        gptaytteet.add(cbsalami, 6, 2);
        gptaytteet.add(labsalami, 7, 2);
        gptaytteet.add(cbtomaatti, 6, 3);
        gptaytteet.add(labtomaatti, 7, 3);
        gptaytteet.add(cbtonni, 6, 4);
        gptaytteet.add(labtonni, 7, 4);
        gptaytteet.add(cbtuplajuusto, 6, 5);
        gptaytteet.add(labtuplajuusto, 7, 5);
        VBox taytteetpystyyn = new VBox(hbtaytteet, gptaytteet);
        taytteetpystyyn.setSpacing(10);
        HBox taytteetkeskelle = new HBox(taytteetpystyyn);

        //Varmistetaan, että checkboxeja valittuna korkeintaan 4
        cbananas.selectedProperty().addListener(new ChangeListener<Boolean>() {
            @Override
            public void changed(ObservableValue<? extends Boolean> observableValue, Boolean aBoolean, Boolean t1) {
                if (cbananas.isSelected()){
                    laskuri++;
                    if (laskuri > 4){
                        cbananas.setSelected(false);
                    }

                }else {
                    laskuri--;
                }
            }
        });
        cbaurajuusto.selectedProperty().addListener(new ChangeListener<Boolean>() {
            @Override
            public void changed(ObservableValue<? extends Boolean> observableValue, Boolean aBoolean, Boolean t1) {
                if (cbaurajuusto.isSelected()){
                    laskuri++;
                    if (laskuri > 4){
                        cbaurajuusto.setSelected(false);
                    }

                }else {
                    laskuri--;
                }
            }
        });
        cbchili.selectedProperty().addListener(new ChangeListener<Boolean>() {
            @Override
            public void changed(ObservableValue<? extends Boolean> observableValue, Boolean aBoolean, Boolean t1) {
                if (cbchili.isSelected()){
                    laskuri++;
                    if (laskuri > 4){
                        cbchili.setSelected(false);
                    }

                }else {
                    laskuri--;
                }
            }
        });
        cbsieni.selectedProperty().addListener(new ChangeListener<Boolean>() {
            @Override
            public void changed(ObservableValue<? extends Boolean> observableValue, Boolean aBoolean, Boolean t1) {
                if (cbsieni.isSelected()){
                    laskuri++;
                    if (laskuri > 4){
                        cbsieni.setSelected(false);
                    }

                }else {
                    laskuri--;
                }
            }
        });
        cbjalapeno.selectedProperty().addListener(new ChangeListener<Boolean>() {
            @Override
            public void changed(ObservableValue<? extends Boolean> observableValue, Boolean aBoolean, Boolean t1) {
                if (cbjalapeno.isSelected()){
                    laskuri++;
                    if (laskuri > 4){
                        cbjalapeno.setSelected(false);
                    }

                }else {
                    laskuri--;
                }
            }
        });
        cbjauhe.selectedProperty().addListener(new ChangeListener<Boolean>() {
            @Override
            public void changed(ObservableValue<? extends Boolean> observableValue, Boolean aBoolean, Boolean t1) {
                if (cbjauhe.isSelected()){
                    laskuri++;
                    if (laskuri > 4){
                        cbjauhe.setSelected(false);
                    }

                }else {
                    laskuri--;
                }
            }
        });
        cbkana.selectedProperty().addListener(new ChangeListener<Boolean>() {
            @Override
            public void changed(ObservableValue<? extends Boolean> observableValue, Boolean aBoolean, Boolean t1) {
                if (cbkana.isSelected()){
                    laskuri++;
                    if (laskuri > 4){
                        cbkana.setSelected(false);
                    }

                }else {
                    laskuri--;
                }
            }
        });
        cbkananmuna.selectedProperty().addListener(new ChangeListener<Boolean>() {
            @Override
            public void changed(ObservableValue<? extends Boolean> observableValue, Boolean aBoolean, Boolean t1) {
                if (cbkananmuna.isSelected()){
                    laskuri++;
                    if (laskuri > 4){
                        cbkananmuna.setSelected(false);
                    }

                }else {
                    laskuri--;
                }
            }
        });
        cbkatka.selectedProperty().addListener(new ChangeListener<Boolean>() {
            @Override
            public void changed(ObservableValue<? extends Boolean> observableValue, Boolean aBoolean, Boolean t1) {
                if (cbkatka.isSelected()){
                    laskuri++;
                    if (laskuri > 4){
                        cbkatka.setSelected(false);
                    }

                }else {
                    laskuri--;
                }
            }
        });
        cbkebab.selectedProperty().addListener(new ChangeListener<Boolean>() {
            @Override
            public void changed(ObservableValue<? extends Boolean> observableValue, Boolean aBoolean, Boolean t1) {
                if (cbkebab.isSelected()){
                    laskuri++;
                    if (laskuri > 4){
                        cbkebab.setSelected(false);
                    }

                }else {
                    laskuri--;
                }
            }
        });
        cbkinkku.selectedProperty().addListener(new ChangeListener<Boolean>() {
            @Override
            public void changed(ObservableValue<? extends Boolean> observableValue, Boolean aBoolean, Boolean t1) {
                if (cbkinkku.isSelected()){
                    laskuri++;
                    if (laskuri > 4){
                        cbkinkku.setSelected(false);
                    }

                }else {
                    laskuri--;
                }
            }
        });
        cboliivi.selectedProperty().addListener(new ChangeListener<Boolean>() {
            @Override
            public void changed(ObservableValue<? extends Boolean> observableValue, Boolean aBoolean, Boolean t1) {
                if (cboliivi.isSelected()){
                    laskuri++;
                    if (laskuri > 4){
                        cboliivi.setSelected(false);
                    }

                }else {
                    laskuri--;
                }
            }
        });
        cbpaprika.selectedProperty().addListener(new ChangeListener<Boolean>() {
            @Override
            public void changed(ObservableValue<? extends Boolean> observableValue, Boolean aBoolean, Boolean t1) {
                if (cbpaprika.isSelected()){
                    laskuri++;
                    if (laskuri > 4){
                        cbpaprika.setSelected(false);
                    }

                }else {
                    laskuri--;
                }
            }
        });
        cbpekoni.selectedProperty().addListener(new ChangeListener<Boolean>() {
            @Override
            public void changed(ObservableValue<? extends Boolean> observableValue, Boolean aBoolean, Boolean t1) {
                if (cbpekoni.isSelected()){
                    laskuri++;
                    if (laskuri > 4){
                        cbpekoni.setSelected(false);
                    }

                }else {
                    laskuri--;
                }
            }
        });
        cbpepperoni.selectedProperty().addListener(new ChangeListener<Boolean>() {
            @Override
            public void changed(ObservableValue<? extends Boolean> observableValue, Boolean aBoolean, Boolean t1) {
                if (cbpepperoni.isSelected()){
                    laskuri++;
                    if (laskuri > 4){
                        cbpepperoni.setSelected(false);
                    }

                }else {
                    laskuri--;
                }
            }
        });
        cbsipuli.selectedProperty().addListener(new ChangeListener<Boolean>() {
            @Override
            public void changed(ObservableValue<? extends Boolean> observableValue, Boolean aBoolean, Boolean t1) {
                if (cbsipuli.isSelected()){
                    laskuri++;
                    if (laskuri > 4){
                        cbsipuli.setSelected(false);
                    }

                }else {
                    laskuri--;
                }
            }
        });
        cbsalami.selectedProperty().addListener(new ChangeListener<Boolean>() {
            @Override
            public void changed(ObservableValue<? extends Boolean> observableValue, Boolean aBoolean, Boolean t1) {
                if (cbsalami.isSelected()){
                    laskuri++;
                    if (laskuri > 4){
                        cbsalami.setSelected(false);
                    }

                }else {
                    laskuri--;
                }
            }
        });
        cbtomaatti.selectedProperty().addListener(new ChangeListener<Boolean>() {
            @Override
            public void changed(ObservableValue<? extends Boolean> observableValue, Boolean aBoolean, Boolean t1) {
                if (cbtomaatti.isSelected()){
                    laskuri++;
                    if (laskuri > 4){
                        cbtomaatti.setSelected(false);
                    }

                }else {
                    laskuri--;
                }
            }
        });
        cbtonni.selectedProperty().addListener(new ChangeListener<Boolean>() {
            @Override
            public void changed(ObservableValue<? extends Boolean> observableValue, Boolean aBoolean, Boolean t1) {
                if (cbtonni.isSelected()){
                    laskuri++;
                    if (laskuri > 4){
                        cbtonni.setSelected(false);
                    }

                }else {
                    laskuri--;
                }
            }
        });
        cbtuplajuusto.selectedProperty().addListener(new ChangeListener<Boolean>() {
            @Override
            public void changed(ObservableValue<? extends Boolean> observableValue, Boolean aBoolean, Boolean t1) {
                if (cbtuplajuusto.isSelected()){
                    laskuri++;
                    if (laskuri > 4){
                        cbtuplajuusto.setSelected(false);
                    }

                }else {
                    laskuri--;
                }
            }
        });





        GridPane toiminnottaulukko = new GridPane();
        toiminnottaulukko.setVgap(20);
        toiminnottaulukko.add(pohjatkeskelle, 0,0);
        toiminnottaulukko.add(taytteetkeskelle, 0, 1);
        bolotoiminnot.setCenter(toiminnottaulukko);
        bpbolo.setLeft(bolotoiminnot);


        Scene bolokehys = new Scene(bpbolo, 400, 600);
        Stage boloikkuna = new Stage();
        Image logo = new Image("file:Kuvat/Pizza.png");
        boloikkuna.getIcons().add(logo);
        boloikkuna.setScene(bolokehys);
        boloikkuna.setTitle("Fantasia");
        boloikkuna.show();

        btlisaabolo.setOnAction(e -> {
            String nimi = "Fantasia";
            String pohja = cbnormaali.isSelected() ? "Tavallinen pizzapohja" : "Täysjyväpizzapohja";
            List<String> toppings = new ArrayList<>();

            if(cbananas.isSelected()){
                toppings.add("Ananas");
            }
            if(cbaurajuusto.isSelected()){
                toppings.add("Aurajuusto");
            }
            if(cbchili.isSelected()){
                toppings.add("Chili");
            }
            if(cbsieni.isSelected()){
                toppings.add("Herkkusieni");
            }
            if(cbjalapeno.isSelected()){
                toppings.add("Jalapeno");
            }
            if(cbjauhe.isSelected()){
                toppings.add("Jauheliha");
            }
            if(cbkana.isSelected()){
                toppings.add("Kana");
            }
            if(cbkananmuna.isSelected()){
                toppings.add("Kananmuna");
            }
            if(cbkatka.isSelected()){
                toppings.add("Katkarapu");
            }
            if(cbkebab.isSelected()){
                toppings.add("Kebab");
            }
            if(cbkinkku.isSelected()){
                toppings.add("Kinkku");
            }
            if(cboliivi.isSelected()){
                toppings.add("Oliivi");
            }
            if(cbpaprika.isSelected()){
                toppings.add("Paprika");
            }
            if(cbpekoni.isSelected()){
                toppings.add("Pekoni");
            }
            if(cbpepperoni.isSelected()){
                toppings.add("Pepperoni");
            }
            if(cbsipuli.isSelected()){
                toppings.add("Punasipuli");
            }
            if(cbsalami.isSelected()){
                toppings.add("Salami");
            }
            if(cbtomaatti.isSelected()){
                toppings.add("Tomaatti");
            }
            if(cbtonni.isSelected()){
                toppings.add("Tonnikala");
            }
            if(cbtuplajuusto.isSelected()){
                toppings.add("Tuplajuusto");
            }
            int hinta = 12;
            Pizza pizzaFantasia = new Pizza(nimi, pohja, hinta);
            pizzaFantasia.lisaaTaytteet(toppings);
            ostoskori.lisaaPizza(pizzaFantasia);
            boloikkuna.close();
            paivitaOstoskori(bpkori, ostoskori, labeurot);
        });
        btperubolo.setOnAction(e -> {
            boloikkuna.close();
        });
    }


    /**
     * Päivittää ostoskorin
     * @param bp BorderPane, joka sisältää ostoskorin sisällön
     * @param ostoskori ostoskori-olio, joka pitää sisällään ostoskorin sisällön
     */
    public static void paivitaOstoskori(BorderPane bp, Ostoskori ostoskori, Label labeurot) {
        ListView<String> ostoskorissa = new ListView<>();
        boolean tyhja = true;

        for (Pizza pizza : ostoskori.getOstoskori()) {
            if (pizza != null) {
                ostoskorissa.getItems().addAll(pizza.getNimi() + " (" + pizza.getPohja() + ")");
                for (String tayte : pizza.getTaytteet()){
                    ostoskorissa.getItems().add("- " + tayte);
                }
                ostoskorissa.getItems().add(pizza.getHinta() + "€");
                tyhja = false;
            }
        }
        labeurot.setText(ostoskori.laskeHinta() + "€");
        if (!tyhja) {
            bp.setCenter(ostoskorissa);
        } else {
            Text teksti = new Text("Ostoskori tyhjä");
            bp.setCenter(teksti);
        }

    }

    /**
     * Tyhjentää ostoskorin sisällön
     * @param bp BorderPane, joka näyttää ostoskorin sisällön
     * @param ostoskori Ostoskori-luokan olio, joka sisältää tilauksen pizzat
     */
    public void tyhjennakori(BorderPane bp, Ostoskori ostoskori){
        Arrays.fill(ostoskori.getOstoskori(), null);
        paivitaOstoskori(bp, ostoskori, labeurot);
    }

    /**
     * Rakentaa ja avaa ikkunan, jossa asiakas pääsee tarkastamaan tilauksensa ennen valmistusta
     */
    private void tarkistakori(){
        BorderPane bptarkista = new BorderPane();
        bptarkista.setStyle("-fx-background-color: beige");
        bptarkista.setPadding(new Insets(5, 5, 5, 5));


        Text txbolo = new Text("Tarkista tilauksesi");
        txbolo.setFont(Font.font("Edwardian Script ITC", FontWeight.BOLD, 60));
        txbolo.setFill(Color.RED);
        bptarkista.setTop(txbolo);

        Button btvahvista = new Button("Vahvista ja valmista");
        Button btperuuta = new Button("Peruuta");
        HBox hbnapit = new HBox();
        hbnapit.getChildren().addAll(btvahvista, btperuuta);
        hbnapit.setSpacing(10);
        hbnapit.setAlignment(Pos.CENTER);
        bptarkista.setBottom(hbnapit);


        VBox vbkorissa = new VBox();
        vbkorissa.setSpacing(15);
        boolean tyhja = true;

        for (Pizza pizza : ostoskori.getOstoskori()){
            if (pizza != null){
                VBox vbpizza = new VBox();//yksittäisen pizzan vbox
                vbpizza.setSpacing(5);

                Label labnimi = new Label(pizza.getNimi());
                labnimi.setFont(Font.font("Arial", FontWeight.BOLD, 18));
                Label labpohja = new Label("Pohja: " + pizza.getPohja());

                VBox vbtaytteet = new VBox();
                for (String tayte : pizza.getTaytteet()){
                    Label labtayte = new Label("- " + tayte);
                    vbtaytteet.getChildren().add(labtayte);
                }
                Label labhinta = new Label(pizza.getHinta() + "€");

                vbpizza.getChildren().addAll(labnimi, labpohja, vbtaytteet, labhinta);

                vbkorissa.getChildren().add(vbpizza);
                tyhja = false;
            }
        }
        if (tyhja){
            Label labtyhja = new Label("Ostoskori tyhjä");
            vbkorissa.getChildren().add(labtyhja);
        }

        int kokonaishinta = ostoskori.laskeHinta();
        String hintaString = "Yhteishinta: " + kokonaishinta + "€";
        Text txkokonaishinta = new Text(hintaString);
        txkokonaishinta.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        vbkorissa.getChildren().add(txkokonaishinta);
        vbkorissa.setStyle("-fx-background-color: beige");
        vbkorissa.setSpacing(20);

        ScrollPane sptarkista = new ScrollPane();
        vbkorissa.prefWidthProperty().bind(sptarkista.widthProperty());
        vbkorissa.prefHeightProperty().bind(sptarkista.heightProperty());
        sptarkista.setContent(vbkorissa);
        bptarkista.setCenter(sptarkista);




        Scene tarkistakehys = new Scene(bptarkista, 400, 600);
        Stage tarkistaikkuna = new Stage();
        Image logo = new Image("file:Kuvat/Pizza.png");
        tarkistaikkuna.getIcons().add(logo);
        tarkistaikkuna.setScene(tarkistakehys);
        tarkistaikkuna.setTitle("Tarkista tilauksesi");
        tarkistaikkuna.show();

        btperuuta.setOnAction(e -> tarkistaikkuna.close());
        btvahvista.setOnAction(e -> {
            if (ostoskori.ostoskorinkoko() != 0) {
                tarkistaikkuna.close();
                valmista();
            }else {
                korityhja();
            }
        });
    }

    /**
     * metodi, joka avaa ikkunan, josta asiakas pystyy poistamaan yksittäisiä pizzoja.
     */
    private void muokkaakoria(){

        //Pohja
        bpmuokkaa = new BorderPane();
        bpmuokkaa.setStyle("-fx-background-color: beige");
        bpmuokkaa.setPadding(new Insets(5, 5, 5, 5));
        Text txmuokkaa = new Text("Muokkaa ostoskoria");
        txmuokkaa.setFont(Font.font("Edwardian Script ITC", FontWeight.BOLD, 60));
        txmuokkaa.setFill(Color.RED);
        bpmuokkaa.setTop(txmuokkaa);

        //Napit
        Button bttakaisin = new Button("Takaisin");
        HBox hbnapit = new HBox(bttakaisin);
        bpmuokkaa.setBottom(hbnapit);
        hbnapit.setAlignment(Pos.CENTER);

        //Ostoskorin sisältö
        muokkauskori(bpmuokkaa);



        Scene muokkaakehys = new Scene(bpmuokkaa, 600, 600);
        Stage muokkaaikkuna = new Stage();
        Image logo = new Image("file:Kuvat/Pizza.png");
        muokkaaikkuna.getIcons().add(logo);
        muokkaaikkuna.setScene(muokkaakehys);
        muokkaaikkuna.setTitle("Muokkaa ostoskoria");
        muokkaaikkuna.show();

        bttakaisin.setOnAction(e -> {
            muokkaaikkuna.close();
        });
    }

    /**
     * metodi tuo ostoskorin sisällön näytölle, mahdollistaa pizzan poiston ostoskorista ja päivittää sekä ikkunan, sekä tilausikkunan ostoskorinäkymän
     * @param bp borderpane, jonka sisällä ostoskorin sisältö näytetään
     */
    public void muokkauskori(BorderPane bp){
        ScrollPane splista = new ScrollPane();
        VBox vbkorissa = new VBox();
        vbkorissa.setSpacing(15);
        boolean tyhja = true;

        for (Pizza pizza : ostoskori.getOstoskori()){
            if (pizza != null){
                VBox vbpizza = new VBox();//yksittäisen pizzan vbox
                vbpizza.setSpacing(5);

                Label labnimi = new Label(pizza.getNimi());
                labnimi.setFont(Font.font("Arial", FontWeight.BOLD, 18));
                Label labpohja = new Label("Pohja: " + pizza.getPohja());

                VBox vbtaytteet = new VBox();
                for (String tayte : pizza.getTaytteet()){
                    Label labtayte = new Label("- " + tayte);
                    vbtaytteet.getChildren().add(labtayte);
                }
                Label labhinta = new Label(pizza.getHinta() + "€");

                vbpizza.getChildren().addAll(labnimi, labpohja, vbtaytteet, labhinta);

                //Poistonappi
                Button btpoista = new Button("Poista pizza");
                btpoista.setStyle("-fx-background-color: red; -fx-text-fill: white;");
                btpoista.setOnAction(e ->{
                    ostoskori.poistaPizza(pizza);
                    paivitaOstoskori(bpkori, ostoskori, labeurot);
                    muokkauskori(bpmuokkaa);
                });

                vbpizza.getChildren().add(btpoista);

                vbkorissa.getChildren().add(vbpizza);
                tyhja = false;
            }
        }
        if (tyhja){
            Label labtyhja = new Label("Ostoskori tyhjä");
            vbkorissa.getChildren().add(labtyhja);
        }
        splista.setContent(vbkorissa);
        bp.setCenter(splista);
    }

    /**
     * Rakentaa ja avaa ikkunan, jossa tailuksen pizzat valmistetaan
     */
    private void valmista() {
        Label pizzavuorossa = new Label();
        Label pizzalaskuri = new Label();
        Label labelajastin = new Label();

        BorderPane bpvalmista = new BorderPane();
        bpvalmista.setStyle("-fx-background-color: beige");
        HBox hbvuorossa = new HBox(pizzavuorossa, pizzalaskuri);
        hbvuorossa.setSpacing(40);
        bpvalmista.setTop(hbvuorossa);
        bpvalmista.setCenter(labelajastin);
        bpvalmista.setPadding(new Insets(20, 20, 20, 20));
        Scene valmistakehys = new Scene(bpvalmista, 300, 200);
        Stage valmistaikkuna = new Stage();
        Image logo = new Image("file:Kuvat/Pizza.png");
        valmistaikkuna.getIcons().add(logo);
        valmistaikkuna.setScene(valmistakehys);
        valmistaikkuna.setTitle("Valmistetaan");
        valmistaikkuna.show();

        aloitavalmistus(pizzavuorossa, pizzalaskuri, labelajastin);
    }

    /**
     * Metodi, jossa tilauksen pizzat valmkistetaan yksi kerrallaan
     * @param pizzavuorossa Label, joka näyttää mikä pizza on vuorossa
     * @param pizzalaskuri Label, joka näyttää monesko pizza on vuorossa
     * @param labelajastin Label, joka näyttää kauan pizzan valmistumisessa kestää
     */
    private void aloitavalmistus(Label pizzavuorossa, Label pizzalaskuri, Label labelajastin){
        if(pizzanumero <= ostoskori.ostoskorinkoko()){
            valmistusaika = 10;
            Pizza valmistettava = ostoskori.getOstoskori()[pizzanumero];
            if(valmistettava != null) {
                pizzavuorossa.setText("Valmistetaan pizzaa: " + valmistettava.getNimi());
                pizzalaskuri.setText(pizzanumero + 1 + "/" + ostoskori.ostoskorinkoko());

                ajastin = new Timeline(new KeyFrame(Duration.seconds(1), e -> {
                    labelajastin.setText("Aikaa jäljellä: " + valmistusaika);
                    valmistusaika--;

                    if (valmistusaika < 0) {
                        ajastin.stop();
                        pizzanumero++;
                        aloitavalmistus(pizzavuorossa, pizzalaskuri, labelajastin);
                    }
                }));
                ajastin.setCycleCount(10);
                ajastin.setOnFinished(e -> {
                    ajastin.stop();
                    pizzanumero++;
                    aloitavalmistus(pizzavuorossa, pizzalaskuri, labelajastin);
                });
                ajastin.play();
            }else{
                pizzavuorossa.setText("Kaikki pizzat valmiita.");
                labelajastin.setText("Hyvää ruokahalua!");
                valmistusaika = 10;
                pizzanumero = 0;
                tallennaOstoskori(ostoskori, "ostoskori.dat");
                tyhjennakori(bpkori, ostoskori);

            }
        }
    }

    /**
     * Metodi, joka tallentaa tilauksen sisällön tiedostoon
     * @param ostoskori Ostoskori-luokan olio, joka sisältää tilauksen sisällön
     * @param tiedostoNimi tiedoston nimi, jolla tiedosto tallennetaan
     */
    public static void tallennaOstoskori(Ostoskori ostoskori, String tiedostoNimi) {
        try (ObjectOutputStream outputStream = new ObjectOutputStream(new FileOutputStream(tiedostoNimi))) {
            outputStream.writeObject(ostoskori);
            System.out.println("Ostoskori tallennettu tiedostoon: " + tiedostoNimi);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Lukee tiedostosta edellisen tilauksen sisällön
     * @param tiedostoNimi haettavan tiedoston nimi
     * @return palauttaa tiedoston sisällön, eli viimeksi tehdyn tilauksen
     */
    public static Ostoskori lueOstoskori(String tiedostoNimi) {
        try (ObjectInputStream inputStream = new ObjectInputStream(new FileInputStream(tiedostoNimi))) {
            Ostoskori ostoskori = (Ostoskori) inputStream.readObject();
            System.out.println("Ostoskori luettu tiedostosta: " + tiedostoNimi);
            return ostoskori;
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Metodi, joka käyttää lueOstoskori-metodia ja näyttää metodin palauttaman
     * edellisen tilauksen sisällön näytöllä uutena tilauksena
     */
    public void tuoedellinen() {
        String tiedostonimi = "ostoskori.dat";
        File tiedosto = new File(tiedostonimi);

        if (tiedosto.exists()) {
                Ostoskori ostoskori1 = lueOstoskori(tiedostonimi);

                if (ostoskori1 != null) {
                    ostoskori = ostoskori1;
                    paivitaOstoskori(bpkori, ostoskori, labeurot);
                } else {
                    System.out.println("Tiedosto tyhjä");
                }
        } else {
            System.out.println("Tiedostoa ei löydy");
        }
    }

    /**
     * metodi avaa ikkunan, joka ilmoittaa asiakkaalle ostoskorin olevan täynnä
     */
    public void ostoskoriTaynna(){
        Stage koritaysi = new Stage();
        koritaysi.setTitle("Ostoskori täynnä");
        koritaysi.initOwner(primaryStage);
        Image logo = new Image("file:Kuvat/Pizza.png");
        koritaysi.getIcons().add(logo);
        Label taysi = new Label("Ostoskorisi on täynnä");

        Button btok = new Button("OK");

        btok.setOnAction(e ->{
            koritaysi.close();
        });

        VBox vbox = new VBox(taysi, btok);
        vbox.setSpacing(20);
        vbox.setAlignment(Pos.CENTER);

        Scene scene = new Scene(vbox, 300, 150);
        koritaysi.setScene(scene);

        koritaysi.show();
    }

    /**
     * metodi ilmoittaa asiakkaalle, että ostoskori on tyhjä
     */
    private void korityhja() {
        Stage korityhja = new Stage();
        korityhja.setTitle("Ostoskorisi tyhjä");
        Image logo = new Image("file:Kuvat/Pizza.png");
        korityhja.getIcons().add(logo);
        Label taysi = new Label("Ostoskorisi on tyhjä");

        Button btok = new Button("OK");

        btok.setOnAction(e -> {
            korityhja.close();
        });

        VBox vbox = new VBox(taysi, btok);
        vbox.setSpacing(20);
        vbox.setAlignment(Pos.CENTER);

        Scene scene = new Scene(vbox, 300, 150);
        korityhja.setScene(scene);

        korityhja.show();
    }





    public static void main(String[] args){
        Application.launch(args);
    }
}
