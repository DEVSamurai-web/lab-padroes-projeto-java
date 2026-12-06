
package model;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class Conta {
    private final int id;
    private final String titular;
    private final String tipo;
    private BigDecimal saldo;

    public Conta(int id, String titular, String tipo, BigDecimal saldoInicial) {
        this.id = id;
        this.titular = titular;
        this.tipo = tipo;
        this.saldo = saldoInicial;
    }

    public int getId() { return id; }
    public String getTipo() { return tipo; }
    public BigDecimal getSaldo() { return saldo; }

    public void depositar(BigDecimal valor) {
        saldo = saldo.add(valor);
    }

    public void debitar(BigDecimal valor) {
        if (saldo.compareTo(valor) < 0) {
            throw new IllegalArgumentException("Saldo insuficiente");
        }
        saldo = saldo.subtract(valor);
    }

    // JSON montado na mão, sem biblioteca
    public String toJson() {
        return "{\"id\":" + id
            + ",\"titular\":\"" + titular.replace("\"", "\\\"") + "\""
            + ",\"tipo\":\"" + tipo + "\""
            + ",\"saldo\":" + saldo.setScale(2, RoundingMode.HALF_UP).toPlainString() + "}";
    }
}
