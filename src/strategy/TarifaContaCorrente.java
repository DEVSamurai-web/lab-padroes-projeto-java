
package strategy;

import java.math.BigDecimal;

public class TarifaContaCorrente implements TarifaStrategy {
    @Override
    public BigDecimal calcular(BigDecimal valorSaque) {
        return new BigDecimal("2.50"); // tarifa fixa por saque
    }
}
