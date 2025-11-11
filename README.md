# 📚 Sistema de Gerenciamento de Biblioteca (Java)

Projeto acadêmico desenvolvido para a disciplina de Programação Orientada a Objetos do curso de Análise e Desenvolvimento de Sistemas (UNINASSAU).

O objetivo é demonstrar a aplicação prática dos pilares da POO para criar a lógica de um sistema de empréstimo de livros.

---

### ✨ Conceitos Aplicados

* **Programação Orientada a Objetos (POO):**
    * **Herança:** As classes `Aluno` e `Professor` herdam da superclasse `Usuario`.
    * **Polimorfismo:** O método `calcularPrazoDevolucao()` é sobrescrito (`@Override`) para retornar prazos diferentes (7 dias para Aluno, 30 para Professor).
    * **Encapsulamento:** Proteção dos atributos com `private` e métodos `get/set` (ex: `Livro.java`).
* **Estruturas de Dados:** Uso de `ArrayList` para gerenciar os catálogos de livros, usuários e empréstimos.
* **Tratamento de Exceções:** Uso de `try-catch` e `throw new Exception` para validar regras de negócio (ex: "Livro já emprestado").

---

### 🚀 Tecnologias Utilizadas

* **Java (JDK 21)**
* IntelliJ IDEA

---

### ▶️ Como Executar

O projeto é uma aplicação de console. Para rodar a simulação:

1.  Clone o repositório.
2.  Abra o projeto no IntelliJ.
3.  Execute o arquivo `br/com/biblioteca/main/Main.java`.
4.  A saída no console demonstrará todos os testes de lógica.