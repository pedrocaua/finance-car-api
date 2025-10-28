# 🚗 FinanceCar API

API REST desenvolvida em **Java + Spring Boot** para **simulação e análise de financiamentos para veículos**, permitindo calcular a viabilidade de crédito com base em dados de renda, veículo e condições de pagamento.

---

## 💡 Visão Geral

A **Finance Car API** possibilita simular financiamentos de veículos, calcular o valor das parcelas e avaliar se o financiamento é **viável ou não**, considerando critérios como:
- Valor total do carro 
- Número de parcelas  
- Taxa de juros  
- Renda mensal do cliente  

Com base nesses parâmetros, a API realiza o cálculo financeiro e retorna:
- Valor da parcela mensal;  
- Valor total financiado;  
- Juros totais;  
- Status da simulação (**aprovado** ou **reprovado**).

---

## 🧠 Lógica de Negócio

A principal regra de negócio do sistema é **determinar se o cliente pode ou não financiar o veículo**.  

Após o cálculo, o sistema verifica se a parcela representa **até 30% da renda mensal do cliente**.  
Se estiver dentro do limite, o financiamento é aprovado; caso contrário, é reprovado.

---

## 🧰 Tecnologias Utilizadas
- **Java 17**
- **Spring Boot**
- **Spring Data JPA / Hibernate**
- **MySQL**
- **Maven**
- Swagger para documentação dos endpoints

---

## ⚙️ Endpoints Principais

| Método | Endpoint | Descrição |
|--------|-----------|-----------|
| `POST` | `/api/financiamentos/simular` | Realiza a simulação de um financiamento |
| `GET`  | `/api/financiamentos` | Retorna todas as simulações realizadas |
| `GET`  | `/api/financiamentos/{id}` | Retorna os detalhes de uma simulação específica |
| `DELETE` | `/api/financiamentos/{id}` | Remove uma simulação existente |

---

## 🧮 Exemplo de Requisição

```json
POST /api/financiamentos/simular
{
  "valorCarro": 80000,
  "valorEntrada": 20000,
  "taxaJuros": 1.2,
  "parcelas": 48,
  "rendaMensal": 6000
}
```

## ✅ Resposta
```
{
  "valorParcela": 1732.45,
  "valorTotalFinanciado": 83157.60,
  "jurosTotais": 23157.60,
  "aprovado": true
}
 ```

---

## 🧭 Como Executar o Projeto
-> Clonar o repositório
```git clone https://github.com/pedrocaua/finance-car-api.git```

-> Entrar na pasta
```cd finance-car-api```

-> Configurar o banco de dados no arquivo application.properties

-> Rodar via Maven
```mvn spring-boot:run```

---

## 📁 Estrutura de Pacotes
```
com.financecar.api
 ┣ 📂 controller   → Define os endpoints da API
 ┣ 📂 model        → Entidades JPA (Cliente, Financiamento, Veículo)
 ┣ 📂 repository   → Interfaces de persistência
 ┗ 📂 service      → Lógica de cálculo e validação de financiamento
```


---

## 📊 Exemplo de Regra de Aprovação
| Renda Mensal | Valor do Carro | Entrada   | Parcela     | Resultado   |
| ------------ | -------------- | --------- | ----------- | ----------- |
| R$ 6.000     | R$ 80.000      | R$ 20.000 | R$ 1.732,45 | ✅ Aprovado  |
| R$ 4.000     | R$ 80.000      | R$ 10.000 | R$ 2.100,90 | ❌ Reprovado |

---

## 👤 Autor

Pedro Cauã
🎓 Estudante de Engenharia de Software
💻 Desenvolvedor Backend Java | Spring Boot


🚀 Projeto criado com foco em aprendizado e aplicação prática de regras de negócio, APIs REST e cálculos financeiros em Java.
