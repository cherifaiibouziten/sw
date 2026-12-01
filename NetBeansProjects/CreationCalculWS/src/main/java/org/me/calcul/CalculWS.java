package org.me.calcul;

import javax.ejb.Stateless;
import javax.jws.WebMethod;
import javax.jws.WebParam;
import javax.jws.WebService;

/**
 * Service web SOAP de calcul (TP2, utilisé par le TP4).
 */
@WebService(serviceName = "CalculWS")
@Stateless
public class CalculWS {

    /** TP2 : somme de deux entiers. */
    @WebMethod(operationName = "somme")
    public int somme(@WebParam(name = "a") int a,
                     @WebParam(name = "b") int b) {
        return a + b;
    }

    /** TP4 : addition de deux entiers. */
    @WebMethod(operationName = "addition")
    public int addition(@WebParam(name = "a") int a,
                        @WebParam(name = "b") int b) {
        return a + b;
    }

    /** TP4 (plusieurs opérations) : soustraction de deux entiers. */
    @WebMethod(operationName = "soustraction")
    public int soustraction(@WebParam(name = "a") int a,
                            @WebParam(name = "b") int b) {
        return a - b;
    }
}
