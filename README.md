# 🌍 GreenFleet: Logística Sustentável e Otimização de Rotas

**FATEC Arthur De Azevedo | Trabalho Prático 2: Modelagem de Padrões de Projeto**

---

## 👥 Equipe de Desenvolvimento

* Nossa equipe é composta por quatro integrantes com responsabilidades definidas para garantir o sucesso do projeto **GreenFleet**.

---

### Integrantes e Foco Técnico

1.  **Integrante 1:**
    * **Nome:** Beatriz Queiroz
    * **Foco Principal:** Padrão **Template Method** e **Modelagem UML**.

2.  **Integrante 2:**
    * **Nome:** João Pedro Cavenaghi Candido
    * **Foco Principal:** Padrão **Strategy** e Entidades de **Modelo**.

3.  **Integrante 3:**
    * **Nome:** Laís Biazotto Pereira
    * **Foco Principal:** Padrão **Adapter** e Implementação da **Integração de APIs**.

4.  **Integrante 4:**
    * **Nome:** Pedro Doneti
    * **Foco Principal:** Padrão **Chain of Responsibility** e **Orquestração** (`App.java` e Apresentação).

---

## 🎯 Objetivo do Projeto

O **GreenFleet** é uma plataforma de backend (simulada em Java) desenvolvida com o objetivo principal de demonstrar a aplicação correta e justificada de **quatro Padrões de Projeto** para resolver problemas de flexibilidade, integração e processamento de negócios em um sistema de logística sustentável.

O sistema foca em adaptar diferentes APIs de transporte e aplicar estratégias de rotas com foco na **menor emissão de $CO_2$** ou na **maior eficiência** (tempo).

## 🧑‍💻 Padrões de Projeto Aplicados

Este projeto utiliza os quatro padrões recomendados pelo trabalho prático, todos trabalhando de forma orquestrada:

| Padrão | Tipo | Aplicação no GreenFleet | Benefício |
| :--- | :--- | :--- | :--- |
| **Strategy** | Comportamental | Define algoritmos de otimização de rota (`RotaMenorCO2Strategy`, `RotaMaisRapidaStrategy`). | Permite trocar o algoritmo de cálculo de rota (priorizar CO2 ou Tempo) sem alterar a classe principal (`CalculadorDeRota`). |
| **Adapter** | Estrutural | Integra APIs de transporte externas (`GoogleMapsAdapter`, `WazeAdapter`) a uma interface única (`IServicoDeMapas`). | Resolve a **incompatibilidade de interfaces**, isolando o sistema de mudanças em APIs externas. |
| **Template Method** | Comportamental | Define a sequência fixa do processamento de uma entrega (`ProcessadorDeEntrega`). | Garante que todo pedido siga os mesmos passos obrigatórios (validação, cálculo), enquanto permite que subclasses (Ex: `EntregaRefrigeradaProcessador`) definam a lógica interna e as estratégias. |
| **Chain of Responsibility** | Comportamental | Cria uma cadeia de validações (`ValidarEnderecoHandler`, `ValidarDisponibilidade...`) que um pedido deve passar antes de ser aprovado. | Desacopla o remetente do pedido dos validadores, permitindo adicionar novas regras de forma fácil e sequencial. |

## 🏗️ Estrutura de Diretórios e Pacotes

A arquitetura do código foi organizada por **Domínio de Negócio/Funcionalidade** e não por Padrão de Projeto, o que reflete uma prática profissional de alta coesão:

---

GreenFleet/
├── build.gradle  <-- Arquivo de configuração (Gradle)
├── settings.gradle
└── src/
    └── main/
        └── java/
            └── com/
                └── greenfleet/
                    └── logistica/
                        ├── adapters/       <-- PASTA 1: Classes do Adapter
                        ├── modelo/         <-- PASTA 2: Classes de Dados
                        ├── processamento/  <-- PASTA 3: Classes do Template Method
                        ├── rota/           <-- PASTA 4: Classes do Strategy
                        └── validacao/      <-- PASTA 5: Classes do Chain of Responsibility

---

### Requisitos

* **JDK** (Java Development Kit) instalado (Recomendado Java 17 ou superior).
* **Gradle** (Para compilação, ou execute via IDE).

---

### 1. Compilação (Via Terminal)

Abra o terminal no diretório raiz do projeto (`GreenFleet`) e execute o Gradle Wrapper:

```bash
.\gradlew build
