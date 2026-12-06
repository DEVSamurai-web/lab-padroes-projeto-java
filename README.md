# API de Banco em Java puro

Fiz este projeto no Lab de Padrões de Projeto da DIO. É uma API de banco simples, sem framework, só com o que vem no Java.

## Padrões usados

- **Singleton** no repositório, para ter uma única lista de contas
- **Strategy** na tarifa de saque, que muda conforme o tipo da conta
- **Facade** para centralizar as operações (abrir conta, depositar, sacar e transferir)

## Como rodar

Precisa do JDK 17 ou superior.

```
mkdir out
javac -encoding UTF-8 -d out $(find src -name "*.java")
java -cp out Main
```

A API sobe em http://localhost:8080/contas

## Endpoints

- `GET /contas` lista as contas
- `GET /contas/{id}` consulta uma conta
- `POST /contas` abre uma conta (tipo `corrente` ou `poupanca`)
- `POST /contas/{id}/deposito` deposita
- `POST /contas/{id}/saque` saca (a conta corrente paga R$ 2,50 de tarifa)
- `POST /contas/{id}/transferencia` transfere para outra conta

Exemplo:

```
curl -X POST localhost:8080/contas -d '{"titular":"Neto","tipo":"corrente","saldoInicial":100}'
```

## O que aprendi

O Singleton foi o mais simples de entender: o construtor é privado, então só existe uma instância do repositório. O Strategy me fez entender que dá para trocar uma regra (a tarifa de cada tipo de conta) sem mexer no resto do código.

obs:. ## Sobre o desenvolvimento

O código deste projeto teve partes  geradas com ajuda do Claude (IA), e eu montei o repositório e estudei a estrutura dos padrões Singleton, Strategy e Facade.
