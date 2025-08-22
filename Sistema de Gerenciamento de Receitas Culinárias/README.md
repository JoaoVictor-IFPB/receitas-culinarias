# 🍽️ Projeto Receitas em Java

Este projeto é uma aplicação Java desenvolvida com foco em boas práticas de programação e aplicação de padrões de projeto. Ele simula um sistema de gerenciamento de receitas culinárias, permitindo a criação, listagem e manipulação de receitas por meio de uma estrutura orientada a objetos.

---

## 🧠 Padrões de Projeto Utilizados

- **Factory** – Criação de objetos de forma flexível
- **Repository** – Abstração da camada de persistência
- **Command** – Encapsulamento de comandos executáveis
- **State** – Gerenciamento de estados das receitas

---

## 🛠️ Tecnologias e Ferramentas

- **Java 17**
- **Maven** – Gerenciador de dependências e build
- **IDE recomendada**: IntelliJ IDEA ou Eclipse

---

## 📁 Estrutura de Diretórios

receitas-projeto/ ├── pom.xml ├── README.md └── src/ └── main/ └── java/ └── br/ └── com/ └── receitas/ ├── factory/ ├── model/ ├── repository/ ├── command/ ├── state/ └── App.java

---

## ▶️ Como Executar

1. Clone o repositório:
   ```bash
   git clone https://github.com/seu-usuario/receitas-projeto
   cd receitas-projeto

- Compile o projeto com Maven:
  mvn clean install
- Execute a classe principal:
  mvn exec:java -Dexec.mainClass="br.com.receitas.App"
- 
  💡 Alternativamente, você pode executar diretamente pela sua IDE.

## 🧪 Testes
Caso existam testes unitários, você pode executá-los com: mvn test

## 📌 Observações
- Projeto acadêmico com foco em arquitetura e padrões de projeto.
- Não utiliza banco de dados; os dados são mantidos em memória.
- Interface gráfica não implementada, mas pode ser adicionada com JavaFX.
- Código modularizado para facilitar manutenção e expansão.

## 👨‍💻 Autor
João Victor de Lucena Silva
Estudante de Análise e Desenvolvimento de Sistemas - IFPB Esperança
GitHub: https://github.com/JoaoVictor-IFPB

## 📄 Licença
Este projeto está sob a licença MIT. Veja o arquivo LICENSE para mais detalhes.