package org.me.tp3;

import javax.jws.WebMethod;
import javax.jws.WebParam;
import javax.jws.WebResult;
import javax.jws.WebService;

/** Implémentation du contrat décrit dans wsdl/Operations.wsdl. */
@WebService(serviceName = "OperationsWS",
            portName = "OperationsPort",
            name = "Operations",
            targetNamespace = "http://tp3.me.org/",
            wsdlLocation = "wsdl/Operations.wsdl")
public class OperationsImpl {

    @WebMethod
    @WebResult(name = "return")
    public int addition(@WebParam(name = "a") int a, @WebParam(name = "b") int b) {
        return a + b;
    }

    @WebMethod
    @WebResult(name = "return")
    public int soustraction(@WebParam(name = "a") int a, @WebParam(name = "b") int b) {
        return a - b;
    }
}
