
package strategy;

import java.math.BigDecimal;

// STRATEGY: cada tipo de conta tem sua própria regra de tarifa de saque.
// Para criar um novo tipo de conta, basta criar uma nova classe que implemente esta interface.
public interface TarifaStrategy {
    BigDecimal calcular(BigDecimal valorSaque);
}
