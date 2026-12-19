import com.sun.net.httpserver.HttpServer;

import java.net.InetSocketAddress;


public class AppServer {

    public void server() {
        try {
            HttpServer server = HttpServer.create(new InetSocketAddress(9090), 0);
            server.createContext("/", new RootHandler());
            server.createContext("/create-act", new ActHandler());
            server.createContext("/style.css", new StyleHandler("style.css", "text/css"));
            server.createContext("/Animations.js", new StyleHandler("Animations.js", "application/javascript"));
            server.createContext("/api/positions" , new PositionsHandler());
            server.createContext("/api/molpositions" , new MolPositionsHandler());
            server.start();
            IO.println("=== Веб-сервер: успешное включение на порту 9090! ===");
        } catch (Exception e) {
            IO.println("Ошибка: " + e.getMessage());
        }
    }
}