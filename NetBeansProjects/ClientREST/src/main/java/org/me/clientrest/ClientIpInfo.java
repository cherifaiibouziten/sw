package org.me.clientrest;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.net.URLEncoder;
import java.util.Map;
import com.google.gson.JsonElement;

/**
 * TP6, activité 1 en Java : service IPInfoDB.
 * Arguments : <cle> [adresse_ip]
 */
public class ClientIpInfo {

    public static void main(String[] args) throws IOException {
        if (args.length < 1) {
            System.out.println("Usage : ClientIpInfo <cle> [ip]");
            return;
        }
        String ip = args.length > 1 ? args[1] : "193.55.95.1";
        String url = "http://api.ipinfodb.com/v3/ip-city/?key="
                + URLEncoder.encode(args[0], "UTF-8")
                + "&ip=" + URLEncoder.encode(ip, "UTF-8")
                + "&format=json";
        JsonObject o = new JsonParser().parse(Http.get(url, "application/json"))
                .getAsJsonObject();
        for (Map.Entry<String, JsonElement> e : o.entrySet()) {
            System.out.println(e.getKey() + " : " + e.getValue().getAsString());
        }
    }
}
