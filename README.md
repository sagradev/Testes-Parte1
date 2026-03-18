# 🧪 Testes Unitários com JUnit 5

## 📝 Descrição

Projeto de testes unitários para validar a lógica de filtragem de mulheres do projeto **Tarefa-Streams**. Utiliza **JUnit 5** para garantir que o filtro por gênero funciona corretamente em diferentes cenários.

---

## 🔗 Projeto Relacionado

Este repositório testa a lógica do projeto [https://github.com/sagradev/Tarefa-Streams.git), que lê uma lista de pessoas no formato `Nome,Sexo` e filtra apenas as mulheres usando Java Streams e Lambdas.

---

## 🎯 O que é testado

A lógica de filtragem abaixo é o foco dos testes:

```java
pessoas.stream()
    .filter(p -> p.split(",")[1].trim().equalsIgnoreCase("F"))
    .map(p -> p.split(",")[0].trim())
    .collect(Collectors.toList());
```

> ⚠️ O `Scanner` (leitura do console) **não é testado** intencionalmente — testes unitários devem ser automáticos e repetíveis, sem depender de interação humana.

---

## 🧪 Casos de Teste

### `deveConterApenasNomesDeMulheres`
Valida que, em uma lista mista, apenas os nomes femininos passam pelo filtro.

```
Entrada:  Carlos,M / Ana,F / Roberto,M / Fernanda,F / Lucas,M / Julia,F
Esperado: [Ana, Fernanda, Julia]
```

### `deveRetornarListaVaziaSeNaoHouverMulheres`
Valida que o resultado é uma lista vazia quando não há nenhuma mulher na entrada.

```
Entrada:  Carlos,M / Roberto,M / Lucas,M
Esperado: []
```

### `deveIgnorarEspacosECaseDoGenero`
Valida que espaços extras e letras minúsculas no gênero são tratados corretamente.

```
Entrada:  Ana, F / Carlos, m / Julia, f
Esperado: [Ana, Julia]
```

---

## 🚀 Como Executar

### Pré-requisitos

- Java JDK 8 ou superior
- Maven 3.6 ou superior

### Rodando os testes

```bash
mvn test
```

### Resultado esperado

```
[INFO] Tests run: 3, Failures: 0, Errors: 0, Skipped: 0
```

---

## 📦 Dependência

Adicione no `pom.xml`:

```xml
<dependency>
    <groupId>org.junit.jupiter</groupId>
    <artifactId>junit-jupiter</artifactId>
    <version>5.10.0</version>
    <scope>test</scope>
</dependency>
```

---

## 📁 Estrutura do Projeto

```
src/
└── test/
    └── java/
        └── br/
            └── com/
                └── ggutierrez/
                    └── TesteMain.java
```