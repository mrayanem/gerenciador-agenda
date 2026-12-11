# Gerenciador de Agenda

API REST desenvolvida em Java com Spring Boot para gerenciar agendamentos de serviços, permitindo criar, consultar agendamentos por data, alterar horários/dados e remover registros com validação de conflito de horário.

## Funcionalidades

- **Criar agendamento (`POST /agendamentos`)**: Registra um novo agendamento e impede conflitos de horário para o mesmo serviço dentro de uma janela de 1 hora a partir do horário solicitado.
- **Buscar agendamentos do dia (`GET /agendamentos`)**: Lista todos os agendamentos de uma data específica (`LocalDate`), do início ao fim do dia (`00:00:00` até `23:59:59`).
- **Alterar agendamento (`PUT /agendamentos`)**: Atualiza os dados de um agendamento existente identificado por `cliente` e `dataHoraAgendamento`.
- **Remover agendamento (`DELETE /agendamentos`)**: Exclui um agendamento com base em `cliente` e `dataHoraAgendamento`.

## Tecnologias e Estrutura

- **Linguagem & Framework**: Java, Spring Boot (Spring Web, Spring Data JPA)
- **Persistência**: Jakarta Persistence (`jakarta.persistence.*`), `JpaRepository`
- **Produtividade**: Lombok (`@Getter`, `@Setter`, `@NoArgsConstructor`, `@AllArgsConstructor`, `@RequiredArgsConstructor`)
- **Build**: Maven (`.mvn`, `pom.xml`)

### Organização do Projeto

```text
gerenciador-agenda/
└── gerenciador-agenda/
    └── src/
        └── main/
            ├── java/com/javaproject/gerenciador_agenda/
            │   ├── controller/
            │   │   └── AgendamentoController.java
            │   ├── infrastructure/repository/
            │   │   ├── entity/
            │   │   │   └── Agendamento.java
            │   │   └── AgendamentoRepository.java
            │   ├── services/
            │   │   └── AgendamentoService.java
            │   └── GerenciadorAgendaApplication.java
            └── resources/
                ├── static/
                ├── templates/
                └── application.properties
