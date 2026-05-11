<h1>Desafio Java — Tratamento de Exceções</h1> 

## Desenvolvimento do projeto 

Desenvolvimento deste projeto foi realizado *JAVA PURO*, com foco em praticar conceitos fundamentais de programação orientada a objetos,
tramento de execução e persistência de dados utilizando JDBC e bando H2.
---

O projeto foi estruturado em pacotes para manter a organização e separação de responsabilidades da aplicação.
Durante o desenvolvimento, a aplicação foi dividida nas seguintes etapas.

---

<h4>1 - Estrutura do Projeto</h4>

Inicialmente foi criado a estrutura base do projeto, separando os pacotes em:

* `app`
* `model`
* `exceptions`
* `database`
* `repository`<br>
Essa organização permitiu manter o código mais limpo, reutilizável e de fácil manutenção.
---

<h4>2 - Implementação das Exceções Personalizadas</h4>

Foram desenvolvidas exceções específicas para representar erros de negócio da aplicação:

* `SaldoInsuficienteException`
* `ValorInvalidoException`
* `ContaInvalidaException`<br>
Essas exceções tornam o tratamento de erros mais claro e profissional.

---

<h4>3 - Desenvolvimento da Classe ContaBancaria</h4>
A classe ´ContaBancaria´ foi criada para representar o modelo principal do sistema.<br>
* validação do nome do titular;
* validação do número da conta;
* validação do saldo inicial;
* regras de depósito;
* regras de saque.

---

<h4>4 - Implementação do Menu Interativo</h4>

Foi desenvolvido um menu vai terminal utilizando `Scanner`, permitindo ao usuário interagir com o sistema bancãrio.<br>
As operações disponíveis são:<br>
* criar conta;
* realizar depósito;
* realizar saque;
* consultar saldo;
* listar contas;
* encerrar aplicação.

---

<h4>5 - Tratamento de Exceções</h4>
A aplicação utiliza:<br>

* `try`
* `catch`
* `finally`
* `throw`
* `throws`<br>
Para evitar que o sistema seja encerrado ao ocorrer erros.<br>
Todas as mensagens são exibidas de forma amigável no terminal.
---
<h4>6 - Persistência de Dados com ´H2´</h4>
Posteriormente foi implementada a persistência de dados utilizando ´banco H2 e JDBC.´<br>
Foram criadas:
* classe de conexão;
* criação automática da tabela;
* repository para salvar e listar contas.<br>
Isso permitiu transformar o projeto em uma aplicação com armazenamento persistente de dados.
---

<h4>7 - Integração com ´Git e GitHub´</h4>
Ao final do desenvolvimento, o projeto foi integrado ao ´GitHub´ utilizando branch própria para versionamento e envio da solução do desafio.

