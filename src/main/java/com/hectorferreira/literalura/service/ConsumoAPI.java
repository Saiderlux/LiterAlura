package com.hectorferreira.literalura.service; // Ajusta el paquete según tu proyecto

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ConsumoAPI {

    public String obtenerDatos(String url) {
        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .build();

        HttpResponse<String> response = null;
        try {
            response = client
                    .send(request, HttpResponse.BodyHandlers.ofString());
        } catch (IOException e) {
            throw new RuntimeException("Error de I/O al consumir la API: " + e.getMessage());
        } catch (InterruptedException e) {
            throw new RuntimeException("La conexión fue interrumpida: " + e.getMessage());
        }

        return response.body();//Respuesta (JSON)
    }
}