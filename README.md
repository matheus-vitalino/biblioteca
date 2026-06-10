# Gerenciador de Livros

Projeto desenvolvido em Java utilizando o padrão **MVC** e **DAO**, com integração ao banco de dados **MySQL**.
O sistema permite cadastrar, listar e remover livros de uma base de dados.

Este projeto foi desenvolvido como uma prova proposta pelo professor Alexandre na matéria de Desenvolvimento de Sistemas.

## Sobre o Projeto

O **Gerenciador de Livros** é uma aplicação simples para gerenciamento de livros, feita com foco em organização de código, separação de responsabilidades e persistência de dados em banco MySQL.

O projeto segue a estrutura MVC:

* **Model**: representa os dados do livro.
* **View**: responsável pela interface gráfica.
* **Controller**: controla as regras entre a interface e o banco.
* **DAO**: responsável pela comunicação direta com o banco de dados.

## Funcionalidades

* Cadastro de livros
* Validação dos dados informados
* Listagem dos livros cadastrados em uma JTable
* Remoção de livros pelo ID
* Conexão com banco de dados MySQL
* Organização utilizando MVC e DAO

## Regras de Validação

A classe `Livro` possui validações para garantir que os dados sejam cadastrados corretamente.

### Título

O título deve ter entre **3 e 100 caracteres**.

### Gênero

O gênero deve ter entre **3 e 50 caracteres**.

### Autor

O autor deve ter entre **3 e 100 caracteres**.

### Páginas

O livro deve ter no mínimo **20 páginas**.

Caso alguma informação seja inválida, o sistema exibe uma mensagem de erro usando `JOptionPane`.

## Tecnologias Utilizadas

* Java
* Java Swing
* JTable
* MySQL
* JDBC
* XAMPP
* MVC
* DAO

## Banco de Dados

Antes de executar o projeto, é necessário criar o banco de dados no MySQL.

Você pode usar o phpMyAdmin ou outro gerenciador de banco de dados.

Execute o seguinte script SQL:

```sql
CREATE DATABASE IF NOT EXISTS biblioteca;
USE biblioteca;

CREATE TABLE IF NOT EXISTS livros (
    Id INT NOT NULL AUTO_INCREMENT,
    Titulo VARCHAR(100) NOT NULL,
    Genero VARCHAR(50) NOT NULL,
    Autor VARCHAR(100) NOT NULL,
    Paginas INT NOT NULL,
    PRIMARY KEY (Id)
);
```

## Configuração da Conexão

Verifique se o MySQL está ligado no XAMPP.

A conexão normalmente utiliza:

```java
jdbc:mysql://localhost:3306/biblioteca
```

Caso seu usuário ou senha do MySQL sejam diferentes, altere no arquivo responsável pela conexão com o banco.

Exemplo comum:

```java
private static final String URL = "jdbc:mysql://localhost:3306/biblioteca";
private static final String USER = "root";
private static final String PASSWORD = "";
```

## Como Executar o Projeto

1. Baixe ou clone este repositório.

```bash
git clone https://github.com/seu-usuario/nome-do-repositorio.git
```

2. Abra o projeto em uma IDE Java, como NetBeans, Eclipse ou IntelliJ IDEA.

3. Ligue o MySQL pelo XAMPP.

4. Crie o banco de dados usando o script SQL informado acima.

5. Verifique se o driver JDBC do MySQL está adicionado ao projeto.

6. Execute a classe principal do projeto.

## Exemplo de Uso

Ao abrir o sistema, o usuário pode:

1. Informar o título do livro.
2. Informar o gênero.
3. Informar o autor.
4. Informar a quantidade de páginas.
5. Cadastrar o livro no banco.
6. Visualizar os livros cadastrados na tabela.
7. Remover um livro usando seu ID.

## Objetivo do Projeto

Este projeto foi criado com objetivo de praticar:

* Programação orientada a objetos
* Encapsulamento
* Validação de dados
* Conexão com banco de dados
* CRUD básico
* Organização em MVC
* Uso do padrão DAO
