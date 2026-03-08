# 🏥 Exercício 01 — Cadastro de Paciente FHIR
### Módulo 2: Sintaxe e Lógica de Programação
**Trilha:** Especialista HL7 FHIR & RNDS — Grade Oficial 2025

---

## 📋 Sobre o exercício

Primeiro exercício prático da trilha de especialização em HL7 FHIR e RNDS.

O objetivo é modelar um cadastro básico de paciente usando os **tipos primitivos Java**,
justificando cada escolha de tipo com base no contexto de integração com sistemas de saúde.

Parece simples — e tecnicamente é. Mas cada tipo exige uma decisão de engenharia que
tem consequência real quando os dados trafegam entre sistemas clínicos.

---

## 🧠 O que este exercício cobre

- Declaração e uso dos 8 tipos primitivos Java (`int`, `long`, `double`, `float`, `boolean`, `char`, `byte`, `short`)
- Diferença entre tipo primitivo e `String`
- Por que a escolha errada de tipo não gera exceção — gera dado clínico incorreto
- Limites de cada tipo (`Integer.MAX_VALUE`, `Long.MAX_VALUE`)
- Sufixos obrigatórios `f` (float) e `L` (long)

---

## ⚕️ Contexto FHIR/RNDS

No padrão **HL7 FHIR R4**, o resource `Patient` armazena dados demográficos de um paciente.
Antes de construir esse objeto com o HAPI FHIR, é necessário entender como cada campo
deve ser representado em Java — e por quê.

Este exercício simula os campos que alimentarão um `Patient` real na RNDS
(Rede Nacional de Dados em Saúde).

---

## 💻 Código

```java
public class CadastroPacienteFHIR {
    public static void main(String[] args) {

        // --- DECLARAÇÃO DE VARIÁVEIS (TIPOS PRIMITIVOS) ---

        String nomeCompleto      = "Pablus Silva";       // Nome do paciente
        String cpf               = "12345678901";        // CPF: 11 dígitos sem formatação
        int    idade             = 28;                   // Idade em anos
        double peso              = 82.5;                 // Peso em kg com casas decimais
        float  altura            = 1.75f;                // Altura em metros
        boolean ativo            = true;                 // Ativo no sistema
        char   sexo              = 'M';                  // Sexo biológico ('M' ou 'F')
        long   timestampCadastro = 1754449200000L;       // ms desde 01/01/1970

        // --- IMPRESSÃO DOS DADOS ---

        System.out.println("### CADASTRO DE PACIENTE FHIR ###");
        System.out.println("Nome:      " + nomeCompleto      + " (String)");
        System.out.println("CPF:       " + cpf               + " (String)");
        System.out.println("Idade:     " + idade             + " (int)");
        System.out.println("Peso:      " + peso   + "kg      (double)");
        System.out.println("Altura:    " + altura + "m       (float)");
        System.out.println("Ativo:     " + ativo             + " (boolean)");
        System.out.println("Sexo:      " + sexo              + " (char)");
        System.out.println("Timestamp: " + timestampCadastro + "ms (long)");

        // --- DESAFIO EXTRA: LIMITES DE TIPOS ---

        System.out.println("\n### LIMITES DE TIPOS ###");
        System.out.println("Integer.MAX_VALUE: " + Integer.MAX_VALUE); // 2.147.483.647
        long cpfNumerico = 12345678901L;
        System.out.println("CPF como long (demonstração): " + cpfNumerico);
    }
}
```

---

## 🔍 Decisões de engenharia — e o que aprendi

### Por que CPF é `String` e não `long`?

Minha lógica inicial era que `long` aguentaria os 11 dígitos. Aguentaria.
Mas CPF pode começar com zero — e tipo numérico descarta zero à esquerda silenciosamente.

```java
// O que parece certo:
long cpf = 01234567890L;

// O que o Java armazena:
// 1234567890  ← o zero sumiu
```

O sistema não daria erro. O código compilaria.
E o paciente simplesmente não seria encontrado na RNDS.

Além disso: no FHIR, identificadores seguem o padrão `System|Value` — sempre `String`.

---

### Por que `double` e não `float` para peso?

`float` ocupa menos memória — parecia razoável. Mas `float` tem 32 bits de precisão
e `double` tem 64. Em cálculos de dosagem de medicamentos baseados em peso corporal,
erros de arredondamento de `float` podem gerar valores incorretos.

Em contexto clínico, isso não é detalhe.

---

### Por que `long` para o timestamp de cadastro?

A RNDS trabalha com instantes no padrão Unix (milissegundos desde 01/01/1970).
O valor atual já passa de **1,7 trilhão**.

`int` suporta no máximo **2,1 bilhões**.
Eu teria colocado `int` sem pensar — e a data de cadastro viraria um número sem sentido,
sem erro, sem aviso.

---

### Por que os sufixos `f` e `L`?

```java
float  altura = 1.75f;          // sem o 'f', Java trata como double → erro de compilação
long   ts     = 1754449200000L; // sem o 'L', Java trata como int   → overflow silencioso
```

---

## ▶️ Como executar

**Pré-requisitos:** Java 17+ instalado

```bash
# Compilar
javac CadastroPacienteFHIR.java

# Executar
java CadastroPacienteFHIR
```

**Saída esperada:**
```
### CADASTRO DE PACIENTE FHIR ###
Nome:      Pablus Silva      (String)
CPF:       12345678901       (String)
Idade:     28                (int)
Peso:      82.5kg            (double)
Altura:    1.75m             (float)
Ativo:     true              (boolean)
Sexo:      M                 (char)
Timestamp: 1754449200000ms   (long)

### LIMITES DE TIPOS ###
Integer.MAX_VALUE: 2147483647
CPF como long (demonstração): 12345678901
```

---

## 📍 Onde este exercício se encaixa na trilha

```
Fase 0 — Base Java
│
├── Módulo 1 — Fundamentos da JVM         ✅
├── Módulo 2 — Sintaxe e Lógica           ✅  ← você está aqui
│   └── Exercício 01 — Cadastro Paciente  ✅
└── Módulo 3 — Orientação a Objetos       🔄 em andamento
```

---

## 🗺️ Grade completa da trilha

| Fase | Módulos | Conteúdo |
|------|---------|----------|
| 0 | 1–9   | Base Java: JVM, sintaxe, OOP, exceções, coleções, generics, lambdas |
| 1 | 10–14 | Java avançado: concorrência, design patterns, banco de dados, testes |
| 2 | 15–20 | Spring Boot, REST APIs, segurança, microsserviços |
| 3 | 21–28 | HAPI FHIR, recursos clínicos, terminologias, SMART on FHIR |
| 4 | 29–33 | RNDS na prática: autenticação ICP-Brasil, envio de documentos |
| 5 | 34–37 | Cloud, circuit breaker, observabilidade |
| 6 | 38–40 | Empreendedorismo em saúde digital |

---

## 📚 Referências

- [HL7 FHIR R4 — Resource Patient](https://hl7.org/fhir/R4/patient.html)
- [RNDS — Documentação oficial](https://rnds-guia.saude.gov.br)
- [Simplifier.net — Profiles brasileiros](https://simplifier.net/redenacionaldedadosemsaude)
- [HAPI FHIR](https://hapifhir.io)

---

> **Nota:** Este repositório documenta minha jornada de especialização em HL7 FHIR e RNDS do zero.
> Os exercícios são contextualizados com casos reais de integração em saúde desde o início da trilha.
