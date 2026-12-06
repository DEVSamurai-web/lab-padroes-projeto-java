
import com.sun.net.httpserver.HttpServer;
import http.ContaHandler;
import java.net.InetSocketAddress;

public class Main {
    public static void main(String[] args) throws Exception {
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);
        server.createContext("/contas", new ContaHandler());
        server.start();
        System.out.println("API do banco rodando em http://localhost:8080/contas");
    }
}
