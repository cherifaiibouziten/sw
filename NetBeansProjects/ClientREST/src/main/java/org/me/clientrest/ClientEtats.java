package org.me.clientrest;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;

/**
 * TP6, activité 2 : consommer un service REST "liste des états".
 * Par défaut : le service local du projet WebServiceRest (à déployer avant).
 * Une autre adresse peut être passée en argument.
 */
public class ClientEtats {

    private static final String LOCAL =
            "http://localhost:8080/WebServiceRest/webresources/state/get/USA/all";

    public static void main(String[] args) {
        String adresse = args.length > 0 ? args[0] : LOCAL;
        try {
            String json = Http.get(adresse, "application/json");
            JsonObject reponse = new JsonParser().parse(json).getAsJsonObject()
                    .getAsJsonObject("RestResponse");
            JsonArray etats = reponse.getAsJsonArray("result");
            System.out.println(etats.size() + " états reçus :");
            for (JsonElement e : etats) {
                JsonObject o = e.getAsJsonObject();
                System.out.println(" - " + texte(o, "name") + " (" + texte(o, "abbr")
                        + "), capitale : " + texte(o, "capital"));
            }
        } catch (IOException ex) {
            System.err.println("Service inaccessible : " + ex.getMessage());
        }
    }

    private static String texte(JsonObject o, String cle) {
        return o.has(cle) && !o.get(cle).isJsonNull() ? o.get(cle).getAsString() : "?";
    }
}
