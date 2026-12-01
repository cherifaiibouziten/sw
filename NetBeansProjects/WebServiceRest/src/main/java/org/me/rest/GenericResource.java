package org.me.rest;

import javax.ws.rs.DefaultValue;
import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.QueryParam;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.UriInfo;

@Path("Mypath")
public class GenericResource {

    /** Étape 3 : premier service, réponse en texte brut. */
    @GET
    @Produces("text/plain")
    public String getText() {
        return "Mon premier service REST";
    }

    /** Même message au format XML. */
    @GET
    @Path("xml")
    @Produces("application/xml")
    public String getXml() {
        return "<?xml version=\"1.0\" encoding=\"UTF-8\"?>"
                + "<message>Mon premier service REST</message>";
    }

    /** Produit avec @QueryParam et @DefaultValue : /produit?a=6&b=7 */
    @GET
    @Path("produit")
    @Produces({"application/xml", "application/json"})
    public Resultat produit(@DefaultValue("2") @QueryParam("a") int a,
                            @DefaultValue("3") @QueryParam("b") int b) {
        return new Resultat("Le produit de deux entiers est", a * b);
    }

    /** Produit avec @PathParam : /produit/6/7 */
    @GET
    @Path("produit/{a}/{b}")
    @Produces({"application/xml", "application/json"})
    public Resultat produitChemin(@PathParam("a") int a,
                                  @PathParam("b") int b) {
        return new Resultat("Le produit de deux entiers est", a * b);
    }

    /** Exemple de l'énoncé : @Context et UriInfo. */
    @GET
    @Path("param")
    @Produces("text/plain")
    public String getResource(@Context UriInfo uriInfo) {
        return "The client used this URI to reach this resource method: "
                + uriInfo.getAbsolutePath().toASCIIString();
    }
}
