# Sistema de Biblioteca - POO em Java

Projeto Integrador desenvolvido para a disciplina de **Programação Orientada a Objetos em Java**, aplicando de forma integrada os pilares da orientação a objetos: encapsulamento, abstração, herança, polimorfismo, relacionamentos, coleções, enums e tratamento de exceções próprias.

## Estrutura do Projeto

O código-fonte está organizado em três pacotes dentro de `src`:

```text
src/
├── app/
│   ├── Main.java               # Interface de console com menu interativo
│   └── JanelaBiblioteca.java   # Interface gráfica (Swing) com abas
├── excecoes/
│   ├── ItemIndisponivelException.java
│   ├── LimiteDeEmprestimosException.java
│   └── NaoEncontradoException.java
└── modelo/
    ├── Biblioteca.java         # Gerenciamento central do acervo, usuários e empréstimos
    ├── DVD.java                # Subclasse de ItemAcervo (prazo: 3 dias)
    ├── Emprestimo.java         # Associação entre Usuario e ItemAcervo
    ├── ItemAcervo.java         # Superclasse abstrata dos itens do acervo
    ├── Livro.java              # Subclasse de ItemAcervo (prazo: 14 dias)
    ├── Revista.java            # Subclasse de ItemAcervo (prazo: 7 dias)
    ├── TipoUsuario.java        # Enum de perfis e limites (ALUNO: 3, PROFESSOR: 10)
    └── Usuario.java            # Cadastro e controle de empréstimos do usuário
```

## Funcionalidades Implementadas

* **Cadastro de itens no acervo:** Suporte a `Livro` (autor, ISBN), `Revista` (edição) e `DVD` (duração em minutos), com bloqueio de códigos duplicados.
* **Cadastro de usuários:** Registro com nome, matrícula numérica e perfil (`ALUNO` ou `PROFESSOR`), impedindo matrículas duplicadas ou dados inválidos.
* **Empréstimos e devoluções:** Controle de disponibilidade do item, verificação do limite de empréstimos por perfil e cálculo automático da data prevista de devolução conforme o tipo de item.
* **Consultas:** Listagem completa do acervo (disponíveis e emprestados), listagem de usuários com contagem de empréstimos ativos e listagem de empréstimos em andamento.
* **Tratamento de exceções:** Exceções próprias (`ItemIndisponivelException`, `LimiteDeEmprestimosException` e `NaoEncontradoException`) e validação de entradas inválidas sem encerramento abrupto do programa.
* **Interface Gráfica (Bônus Swing):** Janela dividida em abas (*Acervo*, *Usuarios* e *Emprestimos*) reutilizando diretamente as classes do pacote `modelo`.

## Como Compilar e Executar

### Pelo Eclipse

1. Importe ou abra o projeto no Eclipse (`File > Open Projects from File System...`).
2. Para rodar no console: clique com o botão direito em `src/app/Main.java` > **Run As > Java Application**.
3. Para rodar a interface gráfica: clique com o botão direito em `src/app/JanelaBiblioteca.java` > **Run As > Java Application**.
