/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servicioCorreo;

import DTO_infraestructura.CorreoDTO;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Valida el correo y lo manda al Servicio de Correo (Brevo). Si no están las variables BREVO_API_KEY y
 * BREVO_SENDER_EMAIL, trabaja en modo simulado: el correo se guarda como texto en la carpeta correos_enviados.
 */
class ControlServicioCorreo {

    private static final String URL = "https://api.brevo.com/v3/smtp/email";
    private static final String CORREO = "^[\\w.-]+@([\\w-]+\\.)+[\\w-]{2,}$";
    private static final String CARPETA_SIMULADO = "correos_enviados";

    private final String apiKey;
    private final String correoRemitente;

    ControlServicioCorreo() {
        this.apiKey = System.getenv("BREVO_API_KEY");
        this.correoRemitente = System.getenv("BREVO_SENDER_EMAIL");
    }

    boolean enviarCorreo(CorreoDTO correo) {
        if (!validarCorreo(correo)) {
            return false;
        }
        if (vacio(apiKey) || vacio(correoRemitente)) {
            return guardarSimulado(correo);
        }
        return enviar(correo);
    }

    private boolean validarCorreo(CorreoDTO correo) {
        return correo != null && correo.getDestinatario() != null && correo.getDestinatario().trim().matches(CORREO)
                && !vacio(correo.getAsunto()) && !vacio(correo.getCuerpo());
    }

    private boolean enviar(CorreoDTO correo) {
        try {
            JsonObject remitente = new JsonObject();
            remitente.addProperty("email", correoRemitente.trim());
            remitente.addProperty("name", "Maquinaria");
            JsonObject destinatario = new JsonObject();
            destinatario.addProperty("email", correo.getDestinatario().trim());
            JsonArray destinatarios = new JsonArray();
            destinatarios.add(destinatario);
            JsonObject cuerpo = new JsonObject();
            cuerpo.add("sender", remitente);
            cuerpo.add("to", destinatarios);
            cuerpo.addProperty("subject", correo.getAsunto());
            cuerpo.addProperty("textContent", correo.getCuerpo());
            HttpRequest peticion = HttpRequest.newBuilder()
                    .uri(URI.create(URL))
                    .header("api-key", apiKey.trim())
                    .header("content-type", "application/json")
                    .header("accept", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(cuerpo.toString()))
                    .build();
            HttpResponse<String> respuesta = HttpClient.newHttpClient().send(peticion, HttpResponse.BodyHandlers.ofString());
            return respuesta.statusCode() >= 200 && respuesta.statusCode() < 300;
        } catch (IOException e) {
            return false;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return false;
        }
    }

    // Modo simulado: deja el correo en un archivo para poder revisarlo
    private boolean guardarSimulado(CorreoDTO correo) {
        try {
            Path carpeta = Path.of(CARPETA_SIMULADO);
            Files.createDirectories(carpeta);
            String hora = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
            String texto = "Para: " + correo.getDestinatario().trim() + "\nAsunto: " + correo.getAsunto() + "\n\n" + correo.getCuerpo();
            Path archivo = carpeta.resolve("correo_" + hora + ".txt");
            for (int n = 2; Files.exists(archivo); n++) {
                archivo = carpeta.resolve("correo_" + hora + "_" + n + ".txt");
            }
            Files.writeString(archivo, texto, StandardCharsets.UTF_8);
            return true;
        } catch (IOException e) {
            return false;
        }
    }

    private boolean vacio(String texto) {
        return texto == null || texto.isBlank();
    }
}
