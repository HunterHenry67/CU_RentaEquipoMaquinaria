/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package ServidorFake;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 *
 * @author BALAMRUSH
 */
public class ServidorCorreoFake {

    private static final String CARPETA = "correos_recibidos";
    private static int contador = 0;

    // Prueba prueba
    public static void main(String[] args) throws IOException {
        int puerto = args.length > 0 ? Integer.parseInt(args[0]) : 8080;
        HttpServer servidor = HttpServer.create(new InetSocketAddress(puerto), 0);
        servidor.createContext("/v3/smtp/email", ServidorCorreoFake::atender);
        servidor.start();
        System.out.println("API Fake de correo escuchando en http://localhost:" + puerto + "/v3/smtp/email");
        System.out.println("Ctrl+C para detenerla.");
    }

    private static void atender(HttpExchange ex) throws IOException {
        if (!"POST".equals(ex.getRequestMethod())) {
            responder(ex, 405, "{\"message\":\"Metodo no permitido\"}");
            return;
        }
        String json = new String(ex.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);
        String llave = ex.getRequestHeaders().getFirst("api-key");
        String para = campo(json, "\"to\"\\s*:\\s*\\[\\s*\\{\\s*\"email\"\\s*:\\s*\"(.*?)\"");
        String asunto = campo(json, "\"subject\"\\s*:\\s*\"(.*?)\"\\s*[,}]");
        String cuerpo = campo(json, "\"textContent\"\\s*:\\s*\"(.*?)\"\\s*[,}]");
        if (llave == null || llave.isBlank()) {
            responder(ex, 401, "{\"message\":\"Falta api-key\"}");
            return;
        }
        if (para == null || asunto == null || cuerpo == null) {
            responder(ex, 400, "{\"message\":\"Correo incompleto\"}");
            return;
        }
        guardar(para, asunto, cuerpo);
        responder(ex, 201, "{\"messageId\":\"<fake-" + contador + "@apifake>\"}");
    }

    private static String campo(String json, String patron) {
        Matcher m = Pattern.compile(patron, Pattern.DOTALL).matcher(json);
        return m.find() ? m.group(1).replace("\\n", "\n").replace("\\\"", "\"").replace("\\\\", "\\") : null;
    }

    private static synchronized void guardar(String para, String asunto, String cuerpo) throws IOException {
        contador++;
        String texto = "Para: " + para + "\nAsunto: " + asunto + "\n\n" + cuerpo;
        System.out.println("---- Correo recibido #" + contador + " ----\n" + texto + "\n");
        Files.createDirectories(Path.of(CARPETA));
        String hora = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        Files.writeString(Path.of(CARPETA, "correo_" + hora + "_" + contador + ".txt"), texto, StandardCharsets.UTF_8);
    }

    private static void responder(HttpExchange ex, int codigo, String cuerpo) throws IOException {
        byte[] datos = cuerpo.getBytes(StandardCharsets.UTF_8);
        ex.getResponseHeaders().set("Content-Type", "application/json");
        ex.sendResponseHeaders(codigo, datos.length);
        ex.getResponseBody().write(datos);
        ex.close();

    }
}
