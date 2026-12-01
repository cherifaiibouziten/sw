package org.me.rest;

import javax.ws.rs.DefaultValue;
import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.QueryParam;

/** Travail à faire : addition d'entiers et multiplication de réels. */
@Path("calcul")
public class CalculResource {

    @GET
    @Path("addition")
    @Produces("text/plain")
    public String addition(@DefaultValue("0") @QueryParam("a") int a,
                           @DefaultValue("0") @QueryParam("b") int b) {
        return String.valueOf(a + b);
    }

    @GET
    @Path("multiplication")
    @Produces("text/plain")
    public String multiplication(@DefaultValue("1") @QueryParam("a") double a,
                                 @DefaultValue("1") @QueryParam("b") double b) {
        return String.valueOf(a * b);
    }
}
