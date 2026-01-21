# Sistema de Agendamento para Barbearia

Aplicação **full stack** para **agendamento online e visualização de agenda de uma barbearia**, permitindo que clientes realizem agendamentos de forma autônoma e que a agenda dos profissionais seja consultada por data.

---

## Tecnologias Utilizadas

### Front-end
- **React**
- **Axios**
- **CSS Modules**

### Back-end
- **Spring Boot**
- **Spring Web**
- **Spring Data JPA / Hibernate**
- **REST API**

### Banco de Dados
- **PostgreSQL**
- **Migrations versionadas (V1, V2, ...)**

---

## Objetivo do Projeto

O projeto foi desenvolvido para resolver dois fluxos principais:

### 1 - Fluxo de Agendamento (Cliente)

O cliente pode:
- Escolher um **serviço**
- Escolher um **profissional**
- Selecionar um **dia disponível**
- Selecionar um **horário disponível**
- Confirmar o agendamento informando seus dados

#### Regras de negócio aplicadas
- Horário de funcionamento: **09:00 às 19:00**
- Agendamentos em intervalos fixos de **30 minutos**
- Consideração de **pausa do profissional**
- Prevenção de **conflitos de horário**
- Bloqueio de **agendamentos no passado**

Todas as regras são validadas no **back-end (Spring)**.

---

### 2 - Visualização da Agenda (Consulta / Administrativo)

Permite:
- Visualizar a agenda dos profissionais
- Consultar agendamentos por **data**
- Acessar informações completas do agendamento:
  - Profissional pelo serviço  
  - Cliente
  - Serviço
  - Valor
  - Contato

Esse fluxo é independente do agendamento do cliente.

---

## Rotas da Aplicação (Front-end)

### Fluxo de Agendamento

| Rota | Descrição |
|----|----|
| `/` | Lista de serviços |
| `/professionals` | Lista de profissionais |
| `/available-days` | Próximos dias disponíveis |
| `/available-times` | Horários disponíveis no dia |
| `/confirm` | Confirmação do agendamento |
| `/agenda` | Visualização da agenda dos profissionais por data |

---
### Comunicação Front-end ↔ Back-end

Consumo de APIs REST

Comunicação via Axios

Navegação entre páginas com state do React Router

---

# Como Rodar a Aplicação Localmente

O projeto é dividido em **front-end (React + Vite)** e **back-end (Spring Boot)**, que devem ser executados separadamente.

---

## Pré-requisitos

Antes de iniciar, certifique-se de ter instalado:

- **Node.js** (versão 18 ou superior)
- **NPM** ou **Yarn**
- **Java 17+**
- **Maven**
- **PostgreSQL**

---

## Banco de Dados (PostgreSQL)

1. Crie um banco de dados no PostgreSQL:
```sql
CREATE DATABASE agendamento_barbearia_db;
```
2. Configure as credenciais no application.yml ou application.properties do Spring:
**datasource**: url: jdbc:postgresql://localhost:5432/agendamento_barbearia_db

**username**: postgres

**password**: senha da base de dados

As migrations serão executadas automaticamente ao iniciar o back-end.

---
## Rodando o Back-end (Spring Boot)

1. Acesse a pasta do back-end:
**cd backend/agendamentobarbearia**

2. Execute a aplicação:
**mvn spring-boot:run**

---
## Rodando o Front-end (React + Vite)

1. Acesse a pasta do front-end:
**cd frontend**

2. Instale as dependências:
**npm install**

3. Inicie o servidor de desenvolvimento:
**npm run dev**


### Autor

Desenvolvido por **Bruno Pimenta**

Foco em desenvolvimento web e arquitetura de software