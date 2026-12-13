# Serviço de Contratos com TDD

Atividade do curso Desenvolvedor Back-End Java (EBAC), Módulo 24: as operações salvar, buscar, excluir e atualizar de um contrato, desenvolvidas com TDD e testadas com JUnit 4, sem precisar de um banco de dados.

**Autora:** Clarisse Montenegro

## Objetivo

Continuar o exemplo da aula, que só tinha o método `salvar`:

1. Criar `buscar`, `excluir` e `atualizar` no DAO e no serviço.
2. Criar os testes desses métodos usando TDD.
3. Deixar todos os testes passando.

O projeto foi escrito do zero, inclusive o `salvar`, e não tem um programa para executar: o resultado dele são os testes.

## O ciclo do TDD

No TDD (desenvolvimento guiado por testes), o teste é escrito antes do código:

```mermaid
flowchart LR
    A["Vermelho: escrever um teste que falha"] --> B["Verde: escrever o mínimo para passar"]
    B --> C["Refatorar: melhorar o código com os testes passando"]
    C --> A
```

Exemplo com o método `excluir`:

| Passo | O que foi feito | Resultado |
|---|---|---|
| Vermelho | Escrever `excluirTest` | Não compila, porque `excluir` ainda não existe |
| Vermelho | Criar o método no serviço com `return null;` | `expected:<Sucesso> but was:<null>` |
| Verde | Chamar `contratoDao.excluir()` e devolver `"Sucesso"` | O teste passa |
| Refatorar | Criar o serviço em um só lugar, no método com `@Before` | Os testes continuam passando |

Ver o teste falhar é parte do método: um teste que nunca falhou pode não estar verificando nada.

## Como as classes se relacionam

```mermaid
classDiagram
    class IContratoService {
        <<interface>>
        +salvar() String
        +buscar() String
        +excluir() String
        +atualizar() String
    }
    class IContratoDao {
        <<interface>>
        +salvar() void
        +buscar() String
        +excluir() void
        +atualizar() void
    }
    IContratoService <|.. ContratoService
    IContratoDao <|.. ContratoDao
    IContratoDao <|.. ContratoDaoMock
    ContratoService --> IContratoDao
```

| Classe | Comportamento |
|---|---|
| [ContratoService](src/br/com/cmontenegro/service/ContratoService.java) | Chama o DAO e devolve `"Sucesso"`. O `buscar` devolve o que o DAO responder |
| [ContratoDao](src/br/com/cmontenegro/dao/ContratoDao.java) | Representa o acesso ao banco. Como ainda não há banco, todos os métodos lançam `UnsupportedOperationException` |
| [ContratoDaoMock](test/br/com/cmontenegro/dao/mocks/ContratoDaoMock.java) | Substitui o banco nos testes. Não grava nada, e o `buscar` devolve `"Contrato 1"` |

### Por que o serviço recebe o DAO pelo construtor

```java
public ContratoService(IContratoDao dao)
```

Se o serviço criasse o próprio `new ContratoDao()`, ele só funcionaria com o banco, e seria impossível testá-lo sem um. Ao receber o DAO pronto, quem cria o serviço escolhe qual usar:

| Situação | Como o serviço é criado |
|---|---|
| Teste | `new ContratoService(new ContratoDaoMock())` |
| Uso com o banco | `new ContratoService(new ContratoDao())` |

O código de `ContratoService` é o mesmo nos dois casos, porque ele só conhece a interface `IContratoDao`. Essa técnica se chama **injeção de dependência**.

## Os testes

Todos estão em [ContratoServiceTest](test/br/com/cmontenegro/ContratoServiceTest.java). Cada operação tem dois testes, um com o mock e um com o `ContratoDao`:

| Operação | Com o mock | Com o `ContratoDao` |
|---|---|---|
| `salvar` | `salvarTest`: devolve `"Sucesso"` | `esperadoErroNoSalvarComBancoDeDadosTest`: exceção esperada |
| `excluir` | `excluirTest`: devolve `"Sucesso"` | `esperadoErroNoExcluirComBancoDeDadosTest`: exceção esperada |
| `atualizar` | `atualizarTest`: devolve `"Sucesso"` | `esperadoErroNoAtualizarComBancoDeDadosTest`: exceção esperada |
| `buscar` | `buscarTest`: devolve `"Contrato 1"` | `esperadoErroNoBuscarComBancoDeDadosTest`: exceção esperada |

O nono teste, `esperadoErroAoCriarServicoSemDaoTest`, verifica que o serviço não pode ser criado sem um DAO.

Os testes com o mock também conferem qual operação do DAO foi chamada.

### Os testes encontram erros?

Para conferir, alterei o serviço de propósito e desfiz cada alteração depois:

| Alteração em `ContratoService` | Testes que falham |
|---|---|
| Apagar a chamada `contratoDao.excluir()` | `excluirTest` e `esperadoErroNoExcluirComBancoDeDadosTest` |
| Chamar `contratoDao.atualizar()` dentro de `excluir()` | `excluirTest` |
| Devolver um texto fixo em `buscar()` | `buscarTest` e `esperadoErroNoBuscarComBancoDeDadosTest` |

A cobertura de `ContratoService` é de 100%.

## Melhorias aplicadas

Além do que o enunciado pede, o projeto tem:

| Melhoria | Antes | Agora |
|---|---|---|
| Operação certa do DAO | Se `excluir()` chamasse `atualizar()` por engano, todos os testes passavam | O mock anota as operações chamadas, e os testes conferem |
| Serviço sem DAO | `new ContratoService(null)` era aceito, e o erro só aparecia na primeira operação | `IllegalArgumentException` com a mensagem `O serviço precisa de um DAO`, já na criação |
| Lugar do mock | No exemplo da aula, fica em `src`, junto com o código do sistema | Fica em `test`, porque só os testes o usam |

## Ambiente

| Item | Versão |
|---|---|
| Java (JDK) | 11 ou superior |
| JDK usado nos testes | 21.0.13, com o código compilado também em modo de compatibilidade com o Java 11 (`--release 11`) |
| JUnit | 4.13.2 |
| Hamcrest Core | 1.3, exigido pelo JUnit 4 |

As duas bibliotecas já estão na pasta `lib/`, então não é preciso baixar nada.

## Instalação

```powershell
git clone https://github.com/MontenegroEngComp/Tarefa_Mod24.git
cd Tarefa_Mod24
```

## Como rodar os testes

**No VS Code**, com a extensão Extension Pack for Java: abra a pasta do projeto, clique na aba **Testing** (ícone de béquer) e execute `AllTests`. As pastas e as bibliotecas já estão configuradas em `.vscode/settings.json`.

**No terminal**, na raiz do projeto:

```powershell
javac -encoding UTF-8 -cp "lib/*" -d out -sourcepath "src;test" test/br/com/cmontenegro/AllTests.java
java -cp "out;lib/*" org.junit.runner.JUnitCore br.com.cmontenegro.AllTests
```

No Linux ou no macOS, troque `;` por `:` nos dois comandos. O resultado esperado termina com:

```text
OK (9 tests)
```

## Organização do código

```text
src/br/com/cmontenegro/
├── dao/        IContratoDao e ContratoDao
└── service/    IContratoService e ContratoService
test/br/com/cmontenegro/
├── AllTests.java               suíte que reúne as classes de teste
├── ContratoServiceTest.java    testes do serviço
└── dao/mocks/                  ContratoDaoMock
```

## Limites do projeto

- Não há banco de dados. `ContratoDao` lança a exceção de propósito, até que o acesso ao banco seja implementado.
- Não há uma classe `Contrato`. Como no exemplo da aula, os métodos não recebem dados, e o `buscar` devolve um texto.
