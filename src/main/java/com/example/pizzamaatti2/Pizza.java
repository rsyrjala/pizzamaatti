package com.example.pizzamaatti2;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Luokka Pizzojen luomiseen ja käsittelyyn
 */
public class Pizza implements Serializable {

    /**
     * Pizzan nimi
     */
    private String nimi;
    /**
     * Pizzan täytteet listamuodossa
     */
    private List<String> taytteet;
    /**
     * Pizzan hinta
     */
    private double hinta;
    /**
     * Pizzan pohja
     */
    private String pohja;

    /**
     * Pizza-luokan olioiden konstruktori
     * @param nimi pizzan nimi
     * @param pohja valittu pizzapohja
     * @param hinta pizzan hinta
     */
    public Pizza(String nimi, String pohja, double hinta){
        this.nimi = nimi;
        this.pohja = pohja;
        this.hinta = hinta;
    }

    /**
     * Lisää pizzalle toivottavat täytteet
     * @param lisattavatTaytteet täytteet, jotka asiakas haluaa pizzaansa
     */
    public void lisaaTaytteet(List<String> lisattavatTaytteet) {
        if(this.taytteet == null){
            this.taytteet = new ArrayList<>();
        }
        this.taytteet.addAll(lisattavatTaytteet);
    }

    /**
     * GET-metodi pizzan nimelle
     * @return pizzan nimi
     */
    public String getNimi() {
        return nimi;
    }

    /**
     * SET-metodi pizzan nimelle
     * @param nimi pizzalle asetettava nimi
     */
    public void setNimi(java.lang.String nimi) {
        this.nimi = nimi;
    }

    /**
     * GET-metodi pizzan täytteille
     * @return lista pizzan täytteistä
     */
    public List<String> getTaytteet() {
        return taytteet;
    }

    /**
     * SET-metodi pizzan täyteille
     * @param taytteet lista pizzaan halutuista täytteistä
     */
    public void setTaytteet(List<String> taytteet) {
        this.taytteet = taytteet;
    }

    /**
     * GET-metodi pizzan hinnalle
     * @return Pizzan hinta
     */
    public double getHinta() {
        return hinta;
    }

    /**
     * SET-metodi pizzan hinnalle
     * @param hinta pizzalle haluttu hinta
     */
    public void setHinta(double hinta) {
        this.hinta = hinta;
    }

    /**
     * GET-metodi pizzapohjalle
     * @return palauttaa pizzalle valitun pizzapohjan
     */
    public String getPohja() {
        return pohja;
    }

    /**
     * SET-metodi pizzapohjalle
     * @param pohja pizzalle toivottu pohja
     */
    public void setPohja(String pohja) {
        this.pohja = pohja;
    }

    /**
     * toString metodi pizzan tiedoille
     * @return palauttaa pizzan tiedot String-muodossa
     */
    public String toString(){
        String tayteString = String.join("\n", taytteet);
        return nimi + "-pizza" + "\n" + pohja + "\n\n" + tayteString + "\n" + "\n" + hinta + "€\n\n";
    }

}
