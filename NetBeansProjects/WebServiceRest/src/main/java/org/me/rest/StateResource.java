package org.me.rest;

import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;

/**
 * TP6 : imitation LOCALE du format du service "groupkt states",
 * avec quelques données d'exemple, pour tester le client sans Internet.
 */
@Path("state")
public class StateResource {

    @GET
    @Path("get/USA/all")
    @Produces("application/json")
    public String tous() {
        return "{\"RestResponse\":{\"messages\":[\"3 etats (donnees locales d'exemple)\"],\"result\":["
                + etat(1, "Alabama", "AL", "Montgomery") + ","
                + etat(2, "Alaska", "AK", "Juneau") + ","
                + etat(3, "California", "CA", "Sacramento")
                + "]}}";
    }

    private static String etat(int id, String nom, String abbr, String capitale) {
        return "{\"id\":" + id + ",\"country\":\"USA\",\"name\":\"" + nom
                + "\",\"abbr\":\"" + abbr + "\",\"capital\":\"" + capitale + "\"}";
    }
}
