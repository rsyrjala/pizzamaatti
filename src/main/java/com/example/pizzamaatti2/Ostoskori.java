package com.example.pizzamaatti2;

import java.io.Serializable;

/**
 * Taulukko-olio, johon lisätään tilaukseen sisältyvät Pizza-oliot
 */
public class Ostoskori implements Serializable {
    /**
     * Ostoskori-olio on 10 alkion kokoinen taulukko Pizza-olioluokan ilmentymiä
     */
    Pizza[] ostoskori = new Pizza[10];

    /**
     * Lisää pizza-luokan olion ostoskoriin seuraavaan vapaaseen paikkaan
     * @param pizza pizza-luokan olio
     */
    public void lisaaPizza(Pizza pizza) {
        int vapaaPaikka = -1;
        for (int i = 0; i < ostoskori.length; i++){
            if(ostoskori[i] == null){
                vapaaPaikka=i;
                break;
            }
        }
        if(vapaaPaikka != -1){
            ostoskori[vapaaPaikka] = pizza;
        }else{
            System.out.println("Ostoskori täynnä");
            Pizzamaatti pizzamaatti = new Pizzamaatti();
            pizzamaatti.ostoskoriTaynna();
        }
    }

    /**
     * Poistaa pizzan ostoskorista ja siirtää tyhjän kohdan taulukon viimeiseksi
     * @param pizza poistettava pizza
     */
    public void poistaPizza(Pizza pizza){
        int numero = -1;

        for (int i = 0; i < ostoskori.length; i++){
            if (ostoskori[i] != null && ostoskori[i].equals(pizza)){
                numero = i;
                break;
            }
        }
        //Jos pizza löytyi, muuta se nulliksi
        if (numero != -1){
            ostoskori[numero] = null;

            //Siirrä tyhjennetty kenttä viimeiseksi
            for (int i = numero; i < ostoskori.length -1; i++){
                ostoskori[i] = ostoskori[i+1];
            }
            ostoskori[ostoskori.length -1] = null;
        }
    }

    /**
     * GET-metodi ostoskorille
     * @return palauttaa ostoskorin sisällön
     */
    public Pizza[] getOstoskori() {
        return ostoskori;
    }

    /**
     * SET-metodi ososkorille
     * @param ostoskori ostoskorin sisältö, joka asetetaan ostoskoriksi
     */
    public void setOstoskori(Pizza[] ostoskori) {
        this.ostoskori = ostoskori;
    }

    /**
     * Laskee ostoskorin hinnan
     * @return ostoskorin pizzojen yhteishinta
     */
    public int laskeHinta(){
        int hinta = 0;

        for (Pizza pizza : ostoskori){
            if (pizza != null){
                hinta += pizza.getHinta();
            }
        }
        return hinta;
}

    /**
     * toString metodi ostoskorille
     * @return palauttaa ostoskorin sisällön String muodossa
     */
    public String toString(){
        boolean onSisaltoa = false;

        for (Pizza pizza : ostoskori){
            if (pizza != null){
                onSisaltoa = true;
                break;
            }
        }
        if (!onSisaltoa){
            return "Ostoskori tyhjä";
        }else{
            StringBuilder sb = new StringBuilder();
            for (Pizza pizza : ostoskori){
                if (pizza != null){
                    sb.append(pizza.toString()).append("\n");
                }
            }
            return sb.toString();
        }
}

    /**
     * metodi, joka laskee ostoskorin pizzojen lukumäärän
     * @return palauttaa numeron, joka vastaa ostoskorin pizzojen lukumäärää
     */
    public int ostoskorinkoko(){
        int koko = 0;
        for (Pizza pizza : ostoskori){
            if(pizza != null) {
                koko++;
            }
        }
        return koko;
}

}
