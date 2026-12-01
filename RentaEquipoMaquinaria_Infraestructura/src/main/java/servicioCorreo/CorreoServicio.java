/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servicioCorreo;

import DTO_infraestructura.CorreoDTO;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

/**
 *
 * @author BALAMRUSH
 */
public class CorreoServicio implements ICorreoServicio{
    
    private static final String URL = "https://api.brevo.com/v3/smtp/email";
    private final String apiKey;
    private final String correoRemitente;  
    private final String nombreRemitente;

    public CorreoServicio(String apiKey, String correoRemitente, String nombreRemitente) {
        this.apiKey = apiKey;
        this.correoRemitente = correoRemitente;
        this.nombreRemitente = nombreRemitente;
    }

    @Override
    public boolean enviar(CorreoDTO correo) {
        try {
            JsonObject remitente = new JsonObject();
            remitente.addProperty("email", correoRemitente);
            remitente.addProperty("name", nombreRemitente);
            JsonObject destinatario = new JsonObject();
            destinatario.addProperty("email", correo.getDestinatario());
            JsonArray destinatarios = new JsonArray();
            destinatarios.add(destinatario);
            JsonObject cuerpo = new JsonObject();
            cuerpo.add("sender", remitente);
            cuerpo.add("to", destinatarios);
            cuerpo.addProperty("subject", correo.getAsunto());
            cuerpo.addProperty("textContent", correo.getCuerpo());
            HttpRequest peticion = HttpRequest.newBuilder()
                    .uri(URI.create(URL))
                    .header("api-key", apiKey)
                    .header("content-type", "application/json")
                    .header("accept", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(cuerpo.toString()))
                    .build();
            HttpResponse<String> respuesta = HttpClient.newHttpClient().send(peticion, HttpResponse.BodyHandlers.ofString());
            return respuesta.statusCode() >= 200 && respuesta.statusCode() < 300;
        } catch (Exception e) {
            return false;
        }
    }   
}
