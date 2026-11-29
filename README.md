# 🛒 Loja de Eletrônicos

## 📌 Sobre o projeto

Este projeto foi desenvolvido como atividade prática de **Programação Orientada a Objetos (POO)**, utilizando a linguagem Java.

O sistema tem como objetivo simular o gerenciamento de uma loja de eletrônicos, permitindo cadastrar produtos, listar os produtos disponíveis, realizar buscas por nome e categoria e controlar as regras de cadastro.

A aplicação utiliza conceitos fundamentais da orientação a objetos, além de estruturas de dados da linguagem Java.

## 🎯 Objetivos

- Aplicar os principais conceitos de Programação Orientada a Objetos.
- Trabalhar com classes abstratas, herança e polimorfismo.
- Utilizar interfaces e enums.
- Implementar coleções como `List`, `ArrayList`, `Set` e `HashSet`.
- Realizar validações para evitar cadastros duplicados e respeitar os limites de cada categoria.
- Desenvolver testes automatizados utilizando JUnit.

## ⚙️ Funcionalidades

- **Cadastro de produtos:** permite adicionar novos eletrônicos à loja.
- **Identificação automática:** cada produto recebe um ID gerado automaticamente.
- **Validação de códigos:** impede o cadastro de produtos com códigos duplicados.
- **Controle por categoria:** limita a quantidade de produtos cadastrados em cada categoria.
- **Listagem:** exibe todos os produtos cadastrados.
- **Busca por categoria:** retorna os produtos pertencentes a uma categoria específica.
- **Busca por nome:** permite localizar um produto pelo nome.
- **Informações dos produtos:** apresenta informações em formato simples ou detalhado.

## 📦 Categorias de produtos

O sistema trabalha com três categorias:

| Categoria | Limite de produtos |
|---|---:|
| SMARTPHONE | 3 |
| NOTEBOOK | 2 |
| PERIFERICO | 5 |

## 🧩 Estrutura do projeto

O projeto está organizado no pacote `br.senai.poo.avaliacao`.

| Classe / Interface | Responsabilidade |
|---|---|
| `Produto` | Classe abstrata que representa um produto. |
| `Eletronico` | Herda de Produto e representa os produtos eletrônicos. |
| `CategoriaProdutoEnum` | Define as categorias e seus respectivos limites. |
| `Loja` | Gerencia os produtos e aplica as regras de cadastro e busca. |
| `IRegraLoja` | Define os métodos que a classe Loja deve implementar. |
| `Exemplo` | Contém o método principal para demonstrar o funcionamento do sistema. |
| `LojaTest` | Contém os testes automatizados da aplicação. |

## 💻 Conceitos de POO aplicados

- **Abstração:** utilização da classe abstrata `Produto`, que define características e comportamentos comuns.
- **Herança:** a classe `Eletronico` herda atributos e métodos da classe `Produto`.
- **Encapsulamento:** utilização de atributos privados e métodos getters e setters para controlar o acesso aos dados.
- **Polimorfismo:** implementação dos métodos abstratos na classe `Eletronico`, apresentando comportamentos específicos.
- **Sobrecarga:** utilização de métodos com o mesmo nome e diferentes parâmetros para exibir informações dos produtos.
- **Interface:** utilização de `IRegraLoja` para estabelecer os métodos que a classe `Loja` deve implementar.
- **Enum:** utilização de `CategoriaProdutoEnum` para representar as categorias e seus limites.

## 🧪 Testes automatizados

Foram desenvolvidos testes utilizando **JUnit 5** para verificar o funcionamento das principais operações:

- Cadastro de produtos.
- Impedimento de códigos duplicados.
- Busca por produtos existentes.
- Busca por produtos inexistentes.

## 🛠️ Tecnologias utilizadas

- Java
- Programação Orientada a Objetos (POO)
- Collections Framework
- JUnit 5
- Eclipse / Visual Studio Code

## ▶️ Como executar

1. Clone o repositório:
   ```bash
   git clone URL_DO_REPOSITORIO
   ```

2. Abra o projeto na IDE de sua preferência.

3. Certifique-se de que o JDK e a dependência JUnit 5 estejam configurados.

4. Execute a classe `Exemplo` para visualizar o funcionamento do sistema.

5. Execute a classe `LojaTest` para realizar os testes automatizados.

---

**Atividade acadêmica – Programação Orientada a Objetos**

Desenvolvido com o objetivo de praticar e consolidar os fundamentos da Programação Orientada a Objetos em Java.
