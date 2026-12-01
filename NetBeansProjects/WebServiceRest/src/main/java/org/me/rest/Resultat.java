package org.me.rest;

import javax.xml.bind.annotation.XmlRootElement;

/** Objet converti automatiquement en XML ou en JSON. */
@XmlRootElement(name = "resultat")
public class Resultat {

    private String message;
    private int valeur;

    public Resultat() {
        // constructeur sans argument exigé par JAXB
    }

    public Resultat(String message, int valeur) {
        this.message = message;
        this.valeur = valeur;
    }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public int getValeur() { return valeur; }
    public void setValeur(int valeur) { this.valeur = valeur; }
}
