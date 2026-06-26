# Calculadora de IMC via CLI

Projeto de Sistematização — **Programação Orientada a Objetos**  
Disciplina: POO | CEUB EAD  
Autor: *(seu nome)*

---

## 📋 Descrição

Sistema de linha de comando (CLI) que calcula e classifica o **Índice de Massa Corporal (IMC)** de pessoas e atletas, demonstrando na prática todos os pilares do paradigma orientado a objetos: herança, polimorfismo, encapsulamento, composição, interfaces, classes abstratas, recursão e tratamento de exceções.

**Fórmula:** `IMC = peso (kg) ÷ altura² (m)`

---

## ✅ Pré-requisitos

- Java 17 ou superior → [https://adoptium.net](https://adoptium.net)
- Maven 3.8 ou superior → [https://maven.apache.org](https://maven.apache.org)

Verifique as versões instaladas:
```bash
java -version
mvn -version
```

---

## 🔨 Como Compilar

Na pasta raiz do projeto (onde está o `pom.xml`):

```bash
mvn clean package
```

Isso gera o arquivo executável em:
```
target/calculadora-imc-1.0.0-jar-with-dependencies.jar
```

---

## ▶️ Como Executar

```bash
java -jar target/calculadora-imc-1.0.0-jar-with-dependencies.jar
```

---

## 🖥️ Demonstração do Menu

```
╔══════════════════════════════════════╗
║   Calculadora de IMC — Estúdio POO   ║
╚══════════════════════════════════════╝

┌─ MENU ──────────────────────────────┐
│ 1. Cadastrar Pessoa                  │
│ 2. Cadastrar Atleta                  │
│ 3. Calcular e exibir IMC             │
│ 4. Exibir histórico de cálculos      │
│ 0. Encerrar                          │
└──────────────────────────────────────┘
Opção: 1
Nome: Maria
Idade: 30
Peso (kg): 70
Altura (m): 1.75
[Recursão] potencia(1,75, 2) = 3,0625
✔ Pessoa cadastrada com sucesso!

Opção: 3
Pessoa: Maria | Idade: 30 | Peso: 70.0 kg | Altura: 1.75 m
IMC calculado: 22,86 → Peso normal
```

---

## 📁 Estrutura do Projeto

```
calculadora-imc/
├── src/main/java/
│   ├── CalculadoraIMC.java          – interface (contrato)
│   ├── PessoaBase.java              – classe abstrata
│   ├── Pessoa.java                  – herança + encapsulamento + interface
│   ├── Atleta.java                  – herança multinível + polimorfismo
│   ├── Historico.java               – composição (parte 1)
│   ├── SistemaIMC.java              – composição (parte 2) + orquestração
│   ├── CalculadoraRecursiva.java    – funções + recursão
│   ├── EntradaInvalidaException.java – exceção personalizada
│   └── Main.java                    – ponto de entrada + menu CLI
├── pom.xml                          – gerenciamento de dependências (Maven)
└── README.md                        – este arquivo
```

---

## 🎓 Conceitos de POO Aplicados

| Conceito | Onde aparece |
|---|---|
| Interface | `CalculadoraIMC.java` |
| Classe abstrata | `PessoaBase.java` |
| Herança | `Pessoa extends PessoaBase` |
| Herança multinível | `Atleta → Pessoa → PessoaBase` |
| Encapsulamento | Atributos `private` + getters/setters com validação em `Pessoa` |
| Polimorfismo | `classificarIMC()` sobrescrito em `Atleta`; referência `Pessoa` aponta para `Atleta` em `Main` |
| Composição | `SistemaIMC` possui `Historico` (relação "tem-um") |
| Recursão | `CalculadoraRecursiva.potencia()` |
| Exceção personalizada | `EntradaInvalidaException extends RuntimeException` |
| Tipos de dados | `double`, `int`, `String`, `boolean` em toda a base de código |
| Controles de fluxo | `do-while` no menu, `if/else if` nas classificações, `for-each` no histórico |

---

## 📦 Dependência Externa

**JUnit 5** (`junit-jupiter 5.10.2`) — biblioteca para testes unitários,  
declarada no `pom.xml` e gerenciada pelo Maven automaticamente.
