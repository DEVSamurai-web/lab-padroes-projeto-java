
package strategy;

import java.math.BigDecimal;

public class TarifaContaPoupanca implements TarifaStrategy {
    @Override
    public BigDecimal calcular(BigDecimal valorSaque) {
        return BigDecimal.ZERO; // poupança não cobra tarifa
    }
}
