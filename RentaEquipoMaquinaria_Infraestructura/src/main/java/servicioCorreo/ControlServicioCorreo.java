/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servicioCorreo;

import DTO_infraestructura.CorreoDTO;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Properties;


class ControlServicioCorreo {

    private static final String URL = "https://api.brevo.com/v3/smtp/email";
    private static final String CORREO = "^[\\w.-]+@([\\w-]+\\.)+[\\w-]{2,}$";
    private static final String CARPETA_SIMULADO = "correos_enviados";

    private final String apiKey;
    private final String correoRemitente;
    private final String url;
    private final String nombreRemitente;
    
    ControlServicioCorreo() {
        Properties config = cargarConfiguracion();
        this.url = valor(config, "correo.url", "CORREO_URL", "http://localhost:8080/v3/smtp/email");
        this.apiKey = valor(config, "correo.apiKey", "BREVO_API_KEY", null);
        this.correoRemitente = valor(config, "correo.remitente", "BREVO_SENDER_EMAIL", null);
        this.nombreRemitente = valor(config, "correo.nombreRemitente", null, "Maquinaria");
    }

    
    private Properties cargarConfiguracion() {
        Properties config = new Properties();
        try (InputStream in = ControlServicioCorreo.class.getResourceAsStream("/config.properties")) {
            if (in != null) {
                config.load(new java.io.InputStreamReader(in, StandardCharsets.UTF_8));
            }
        } catch (IOException e) {
          
        }
        return config;
    }

    private String valor(Properties config, String clave, String variableEntorno, String porDefecto) {
        String entorno = variableEntorno == null ? null : System.getenv(variableEntorno);
        if (!vacio(entorno)) {
            return entorno;
        }
        return config.getProperty(clave, porDefecto);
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
            remitente.addProperty("name", nombreRemitente);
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
                    .uri(URI.create(url.trim()))
                    .header("api-key", apiKey.trim())
                    .header("content-type", "application/json")
                    .header("accept", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(cuerpo.toString()))
                    .build();
            HttpResponse<String> respuesta = HttpClient.newHttpClient().send(peticion, HttpResponse.BodyHandlers.ofString());
            return respuesta.statusCode() >= 200 && respuesta.statusCode() < 300;
        } catch (IOException e) {
            return guardarSimulado(correo);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return false;
        }
    }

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
