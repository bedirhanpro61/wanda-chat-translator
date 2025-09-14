package com.wanda.translator;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import org.json.JSONObject;

public class TranslatorAPI {
    public static String translate(String text, String targetLang) {
        try {
            HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://libretranslate.com/translate"))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(
                    "{\"q\":\"" + text + "\",\"source\":\"auto\",\"target\":\"" + targetLang + "\"}"
                ))
                .build();

            HttpResponse<String> response = HttpClient.newHttpClient()
                .send(request, HttpResponse.BodyHandlers.ofString());

            JSONObject json = new JSONObject(response.body());
            return json.getString("translatedText");

        } catch (Exception e) {
            e.printStackTrace();
            return text;
        }
    }
}
