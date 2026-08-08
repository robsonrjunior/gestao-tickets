# Kanban Board

## Purpose

Quadro Kanban para gestores visualizarem tickets em colunas por status e moverem tickets entre colunas por drag & drop, persistindo a mudança de status.

## Requirements

### Requirement: Quadro Kanban com colunas por status
O sistema SHALL exibir um quadro Kanban com três colunas — Aberto, Em Andamento e Concluído — cada uma listando os tickets do período filtrado cujo status corresponde à coluna.

#### Scenario: Colunas preenchidas conforme status
- **WHEN** um gestor abre o quadro Kanban com tickets de status OPEN, IN_PROGRESS e CLOSED no período
- **THEN** cada coluna lista apenas os tickets com o status correspondente

#### Scenario: Contagem de tickets por coluna
- **WHEN** o quadro Kanban é exibido
- **THEN** cada coluna mostra a contagem de tickets listados

### Requirement: Arrastar e soltar tickets entre colunas
O sistema SHALL permitir arrastar qualquer card de ticket e soltá-lo em outra coluna para alterar seu status.

#### Scenario: Card é arrastável
- **WHEN** o usuário pressiona e segura o botão do mouse sobre um card e o move
- **THEN** o card é arrastado (um clone segue o cursor) em vez de selecionar texto

#### Scenario: Soltar em outra coluna move o ticket
- **WHEN** o usuário solta um card arrastado sobre a coluna Em Andamento
- **THEN** o status do ticket é atualizado para IN_PROGRESS e o quadro é re-renderizado com o card na coluna correta

#### Scenario: Soltar na mesma coluna mantém o status
- **WHEN** o usuário solta um card na coluna de origem
- **THEN** o status do ticket permanece inalterado

### Requirement: Feedback visual durante o arraste
O sistema SHALL fornecer feedback visual durante o arraste e SHALL evitar a seleção de texto dos cards enquanto o usuário arrasta.

#### Scenario: Sem seleção de texto ao arrastar
- **WHEN** o usuário mantém o botão do mouse pressionado e arrasta um card
- **THEN** o texto do card não é selecionado e um clone do card acompanha o cursor

### Requirement: Persistência da mudança de status
O sistema SHALL persistir a nova situação do ticket no repositório quando um card é solto em uma coluna diferente.

#### Scenario: Status salvo após drop
- **WHEN** um ticket é solto em uma coluna diferente
- **THEN** o novo status fica gravado e permanece após recarregar o quadro
