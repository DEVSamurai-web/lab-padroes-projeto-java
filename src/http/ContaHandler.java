
package http;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import facade.BancoFacade;
import facade.NaoEncontradoException;
import model.Conta;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class ContaHandler implements HttpHandler {

    private final BancoFacade banco = new BancoFacade();

    @Override
    public void handle(HttpExchange exchange) throws IOException {
        try {
            String metodo = exchange.getRequestMethod();
            // "/contas" -> ["", "contas"] | "/contas/1" -> [..., "1"] | "/contas/1/saque" -> [..., "1", "saque"]
            String[] p = exchange.getRequestURI().getPath().split("/");
            Integer id = p.length > 2 ? Integer.parseInt(p[2]) : null;
            String acao = p.length > 3 ? p[3] : null;

            if (metodo.equals("GET") && id == null) {
                String json = banco.listar().stream().map(Conta::toJson)
                    .collect(Collectors.joining(",", "[", "]"));
                responder(exchange, 200, json);
            } else if (metodo.equals("GET") && acao == null) {
                responder(exchange, 200, banco.buscar(id).toJson());
            } else if (metodo.equals("POST") && id == null) {
                abrirConta(exchange);
            } else if (metodo.equals("POST") && "deposito".equals(acao)) {
                String corpo = lerCorpo(exc
