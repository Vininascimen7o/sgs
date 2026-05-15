Sistema de Gestão de Solicitações (SGS)

Descrição

Aplicação desenvolvida para gerenciamento de solicitações, permitindo:

Cadastro de solicitações
Controle de status com regras de negócio
Consulta com filtros
Exclusão de registros
Interface simples integrada ao backend
Regras de Negócio

O fluxo de status segue as regras:

SOLICITADO → LIBERADO
LIBERADO → APROVADO
SOLICITADO ou LIBERADO → REJEITADO
APROVADO → CANCELADO
REJEITADO e CANCELADO são estados finais


Tecnologias Utilizadas

Java 17
Spring Boot
Spring Data JPA
PostgreSQL
HTML, CSS e JavaScript
Maven


Estrutura do Projeto

controller → entrada das requisições
service → regras de negócio
repository → acesso ao banco
entity → entidades do sistema
enums → status das solicitações
exception → tratamento global de erros


API Endpoints

Criar solicitação
POST /solicitacoes
Listar solicitações
GET /solicitacoes
Atualizar status
PUT /solicitacoes/{id}/status?status=LIBERADO
Consultar com filtros
GET /solicitacoes/filtros?status=LIBERADO&categoriaId=2&dataInicio=2026-05-01&dataFim=2026-05-12
Excluir solicitação
DELETE /solicitacoes/{id}


Testes

A API pode ser testada via: Postman, Insomnia, Interface web (index.html)

Interface Web
A aplicação possui uma interface simples localizada em: http://localhost:8080/index.html


Funcionalidades:
Cadastro de solicitação
Listagem
Atualização de status
Exclusão


Tratamento de Erros
A aplicação possui tratamento global de exceções, retornando mensagens amigáveis, como:

{
  "status": 400,
  "message": "Solicitante não encontrado."
}

Como Executar
Clonar o repositório
Configurar o banco PostgreSQL
Ajustar o application.properties
Executar o projeto:
mvn spring-boot:run
Acessar: http://localhost:8080/index.html


Considerações Finais

Este projeto demonstra:
Desenvolvimento de API REST
Aplicação de regras de negócio
Integração com banco de dados
Uso de SQL nativo com JOIN
Criação de interface web simples