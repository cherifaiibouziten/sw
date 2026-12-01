package org.me.clientrest;

import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Scanner;

/** Requête HTTP GET avec les classes standard de Java. */
public final class Http {

    private Http() { }

    public static String get(String adresse, String accept) throws IOException {
        HttpURLConnection cx = (HttpURLConnection) new URL(adresse).openConnection();
        cx.setRequestMethod("GET");
        cx.setRequestProperty("Accept", accept);
        cx.setConnectTimeout(10000);
        cx.setReadTimeout(10000);
        try {
            int code = cx.getResponseCode();
            if (code != 200) {
                throw new IOException("Erreur HTTP " + code + " pour " + cx.getURL().getPath());
            }
            try (InputStream in = cx.getInputStream();
                 Scanner s = new Scanner(in, "UTF-8").useDelimiter("\\A")) {
                return s.hasNext() ? s.next() : "";
            }
        } finally {
            cx.disconnect();
        }
    }
}
