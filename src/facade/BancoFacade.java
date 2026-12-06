
package facade;

import model.Conta;
import repository.ContaRepository;
import strategy.*;

import java.math.BigDecimal;
import java.util.List;

// FACADE: uma porta de entrada simples para as operações do banco.
// Quem usa (o handler HTTP) só chama "sacar", "depositar"... e não precisa saber
// que por trás existem repositório, tarifas e validações.
public class BancoFacade {

    private final ContaRepository repositorio = ContaRepository.getInstance();

    public synchronized Conta abrirConta(String titular, String tipo, BigDecimal saldoInicial) {
        if (titular == null || titular.isBlank()) {
            throw new IllegalArgumentException("O titular é obrigatório");
        }
        escolherTarifa(tipo); // só para validar o tipo
        if (saldoInicial.signum() < 0) {
            throw new IllegalArgu
