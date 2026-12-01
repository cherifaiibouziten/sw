package org.me.tp3;

import javax.xml.ws.Endpoint;

/** Publie le service sans GlassFish (serveur HTTP intégré au JDK 8). */
public class Serveur {

    public static void main(String[] args) {
        String adresse = "http://localhost:8089/OperationsWS";
        Endpoint.publish(adresse, new OperationsImpl());
        System.out.println("Service publié : " + adresse + "?wsdl");
        System.out.println("Arrêter l'exécution (bouton Stop) pour quitter.");
    }
}
