# Sev Company

O Sev Company é um sistema desktop desenvolvido para apoiar a gestão de uma pequena loja de roupas. A aplicação centraliza o gerenciamento de peças e clientes, o registro de vendas e despesas e o acompanhamento do lucro mensal e anual.

## Funcionalidades

| Módulo | Recursos |
| --- | --- |
| Peças | Cadastro, consulta, alteração e exclusão de peças, com marca, categoria, tamanho, cor, condição, data de compra e situação. Cálculo do custo em reais a partir do valor em euros e da cotação informada. |
| Clientes | Cadastro, consulta, alteração e exclusão de clientes, com nome, telefone, CPF, cidade e estado. |
| Vendas | Registro de vendas vinculadas a clientes e peças, com data, valor e forma de pagamento. Consulta, alteração e exclusão dos registros. |
| Despesas | Registro e gerenciamento de despesas por descrição, categoria, data e valor. |
| Relatórios | Consulta e pesquisa dos registros em tabelas, com indicadores de quantidade e totais financeiros. |
| Lucro | Consulta dos resultados por mês e do total anual, considerando vendas, custo das peças vendidas e despesas. |

## Tecnologias e organização

- **Java 21** e programação orientada a objetos.
- **Java Swing** para a interface gráfica.
- **MySQL** para o banco de dados.
- **JDBC**, com o driver **MySQL Connector/J 8.0.33**, para a conexão entre Java e MySQL.
- **MVC** para a separação das responsabilidades entre interface, controle e modelos.
- **DAO e camada de persistência** para organizar as operações de acesso aos dados.
- **Procedures, functions e triggers** para operações, cálculos e validações no banco.

## Estrutura do projeto

| Caminho | Responsabilidade |
| --- | --- |
| `src/Pck_Main/` | Ponto de entrada da aplicação, na classe `Main`. |
| `src/Pck_View/` | Telas Swing: menu inicial, cadastros e relatórios. |
| `src/Pck_Control/` | Coordenação das operações, montagem dos modelos e chamadas à persistência. |
| `src/Pck_Model/` | Representação dos dados de clientes, peças, vendas, despesas e lucro. |
| `src/Pck_DAO/` | Configuração da conexão JDBC, na classe `ConexaoMySql`. |
| `src/Pck_Persistencia/` | Acesso ao banco, execução de procedures e functions e leitura dos resultados. |
| `src/imagem/` | Imagens, logotipo e ícones da interface. |
| `lib/` | Biblioteca do driver JDBC do MySQL. |
| `bd_sevComapny_pi.txt` | Script SQL de criação do banco e de seus objetos. |

## Banco de dados

O banco se chama `bd_sevcompany` e possui quatro tabelas: `Cliente`, `Peca`, `Venda` e `Despesa`.

O script incluído no repositório contém:

- **17 procedures** para operações de cadastro, consulta, alteração, exclusão e relatório de lucro mensal.
- **6 functions** para contagens de registros, conversão do custo das peças para reais e cálculo do lucro anual.
- **7 triggers** para validações, cálculo do custo das peças e atualização de sua situação conforme as vendas.

As restrições do banco incluem chaves primárias e estrangeiras, unicidade de CPF e de peça por venda e verificações de formatos e valores. Cada peça pode estar vinculada a uma única venda.

O lucro é calculado a partir dos registros existentes:

```text
Lucro = total vendido - custo das peças vendidas - despesas
```

## Pré-requisitos

- **JDK 21**, versão configurada no projeto.
- **MySQL 8.0.16 ou superior**, para suporte às restrições `CHECK` utilizadas.
- Uma IDE com suporte a Java, como o **IntelliJ IDEA**.
- **MySQL Workbench** ou outro cliente capaz de executar scripts SQL com `DELIMITER`.

## Configuração e execução

### 1. Abrir o projeto

Baixe os arquivos do repositório, abra a pasta do projeto na IDE e configure o SDK para o JDK 21. A pasta `src` deve ser reconhecida como diretório de código-fonte.

### 2. Executar o script do banco

O script do banco de dados também está disponível no repositório, no arquivo [bd_sevComapny_pi.txt](bd_sevComapny_pi.txt), localizado na raiz do projeto.

Apesar da extensão `.txt`, o arquivo contém comandos SQL. Abra seu conteúdo no MySQL Workbench, ou copie-o para uma nova aba SQL, e execute o script completo para criar o banco, as tabelas, as procedures, as functions e as triggers.

> **Atenção:** o script começa com `DROP DATABASE IF EXISTS bd_sevcompany`. Se já existir um banco com esse nome, ele será excluído e recriado, apagando os dados anteriores. Faça backup antes de executá-lo sobre uma base existente.

Use uma conta MySQL com permissão para criar os objetos definidos no script e mantenha o servidor MySQL em execução.

### 3. Informar suas credenciais do MySQL

Antes de executar a aplicação, é necessário informar **o usuário e a senha da sua própria instalação do MySQL**.

No pacote **`Pck_DAO`**, abra a classe **`ConexaoMySql`**, localizada em:

```text
src/Pck_DAO/ConexaoMySql.java
```

Configure as constantes de conexão:

```java
private static final String URL = "jdbc:mysql://localhost:3306/bd_sevcompany";
private static final String USUARIO = "SEU_USUARIO";
private static final String SENHA = "SUA_SENHA";
```

Substitua `SEU_USUARIO` e `SUA_SENHA` pelas suas credenciais. Ajuste também o endereço, a porta ou o nome do banco na `URL` caso sua instalação utilize configurações diferentes.

Use as credenciais apenas na configuração local e mantenha valores de exemplo na versão publicada do código.

### 4. Conferir o driver JDBC

O driver está incluído na pasta `lib`:

```text
lib/mysql-connector-j-8.0.33.jar
```

Verifique se esse arquivo está adicionado às bibliotecas do módulo na IDE. A aplicação utiliza essa dependência para abrir a conexão JDBC com o MySQL.

### 5. Iniciar a aplicação

Execute o método `main` da classe:

```text
src/Pck_Main/Main.java
```

Com o script executado, as credenciais configuradas e o driver disponível, o menu inicial será aberto e você poderá testar o sistema.

## Como testar

1. Na área **Cadastros**, registre um cliente e uma peça. Para a peça, informe o valor de compra em euros e a cotação correspondente.
2. Cadastre uma venda selecionando o cliente e a peça, com a data, o valor e a forma de pagamento.
3. Registre uma despesa com descrição, categoria, data e valor.
4. Na área **Relatórios**, consulte os registros e utilize o campo de pesquisa. Para testar uma alteração, edite os campos da linha com dois cliques e confirme no botão **Alterar**. Para remover um registro, selecione a linha e use **Excluir**, respeitando os vínculos entre os dados.
5. Na aba **Lucro**, informe o ano dos lançamentos e clique em **Calcular** para acompanhar os resultados mensais e o total do ano.

As datas podem ser informadas no formato `dd/MM/aaaa`. Quando preenchidos, CPF e telefone devem conter apenas números, e o estado deve ser informado pela sigla com duas letras maiúsculas.

