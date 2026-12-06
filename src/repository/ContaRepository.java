package repository;

import model.Conta;
import java.util.*;

// SINGLETON: só existe UMA instância do repositório em todo o programa,
// então todo mundo enxerga as mesmas contas.
public class ContaRepository {

    private static final ContaRepository INSTANCIA = new ContaRepository();

    private final Map<Integer, Conta> contas = new LinkedHashMap<>();
    private int ultimoId = 0;

    // construtor privado: ninguém de fora consegue fazer "new ContaRepository()"
    private ContaRepository() {}

    public static ContaRepository getInstance() {
        return INSTANCIA;
    }

    public synchronized int proximoId() {
        return ++ultimoId;
    }

    public synchronized void salvar(Conta conta) {
        contas.put(conta.getId(), conta);
    }

    public synchronized List<Conta> listar() {
        return new ArrayList<>(contas.values());
    }

    public synchronized Optional<Conta> buscar(int id) {
        return Optional.ofNullable(contas.get(id));
    }
}
