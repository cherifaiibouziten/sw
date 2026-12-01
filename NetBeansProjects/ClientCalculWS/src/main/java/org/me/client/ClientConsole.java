package org.me.client;

import org.me.client.ws.CalculWS;
import org.me.client.ws.CalculWS_Service;

/** TP4 : client console. Le service CreationCalculWS doit être déployé. */
public class ClientConsole {

    public static void main(String[] args) {
        System.out.println("addition(2, 3) = " + addition(2, 3));
    }

    private static int addition(int a, int b) {
        CalculWS_Service service = new CalculWS_Service();
        CalculWS port = service.getCalculWSPort();
        return port.addition(a, b);
    }
}
