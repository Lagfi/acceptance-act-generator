import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

    class RootHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            InputStream webForm = getClass().getClassLoader().getResourceAsStream("ProgramFace.html");
            byte[] webFormByte = webForm.readAllBytes();
            webForm.close();
            exchange.getResponseHeaders().set("Content-Type", "text/html; charset=UTF-8");
            exchange.sendResponseHeaders(200, webFormByte.length);
            exchange.getResponseBody().write(webFormByte);
            exchange.getResponseBody().flush();
            exchange.close();
        }
    }
