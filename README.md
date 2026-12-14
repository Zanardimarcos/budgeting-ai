# Budgeting AI

![Java](https://img.shields.io/badge/Java-25-orange) ![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.0.1-6DB33F) ![Spring AI](https://img.shields.io/badge/Spring%20AI-2.0.2-6DB33F) ![GroqCloud](https://img.shields.io/badge/GroqCloud-AI-F55036) ![H2](https://img.shields.io/badge/Database-H2-blue)

Assistente financeiro inteligente com comandos por texto e voz, desenvolvido como desafio prático da DIO.

## Funcionalidades

- Cadastro, consulta e exclusão de receitas e despesas.
- Cálculo automático do saldo financeiro.
- Inteligência artificial com Tool Calling para executar operações Java.
- Transcrição de áudio com Whisper e resposta falada com Web Speech API.
- Interface web, validação de dados e armazenamento local com H2.


## Demonstração

### Interface e assistente financeiro

Dashboard com saldo, receitas, despesas, chat e controles de voz.

![Interface do Budgeting AI](./docs/images/dashboard.png)

### Cadastro de receita via API

![Cadastro de salario](./docs/images/receita.png)

### Cadastro de despesa via API

![Cadastro de aluguel](./docs/images/despesa.png)

### Resumo financeiro

![Resumo financeiro](./docs/images/resumo.png)

### Testes automatizados

Cinco testes executados, sem falhas ou erros, com BUILD SUCCESS.

![testes.png](docs/images/testes.png)


## Tecnologias

Java 25, Spring Boot 4.0.1, Spring AI 2.0.2, Spring Data JPA, Hibernate, Maven, H2, GroqCloud, GPT-OSS 20B, Whisper Large V3 Turbo, HTML, CSS, JavaScript, JUnit e Mockito.

## Arquitetura

`Controller → Service → Repository → H2`

O assistente utiliza Spring AI e ferramentas Java para consultar e registrar transações. O áudio é transcrito pela GroqCloud antes de ser encaminhado ao assistente.

## Endpoints

| Método | Rota | Descrição |
|---|---|---|
| GET | `/api/status` | Status |
| POST | `/api/transactions` | Cadastro |
| GET | `/api/transactions` | Listagem |
| GET | `/api/transactions/{id}` | Consulta por ID |
| DELETE | `/api/transactions/{id}` | Exclusão |
| GET | `/api/transactions/summary` | Resumo financeiro |
| POST | `/api/ai/chat` | Chat com IA |
| POST | `/api/voice` | Comando por áudio (multipart, campo `audio`) |

## Como executar

Pré-requisitos: Java 25, Maven e uma chave da GroqCloud.

Configure a variável de ambiente `GROQ_API_KEY`. No PowerShell, por exemplo:

```powershell
$env:GROQ_API_KEY = "sua_chave"
mvn spring-boot:run
```

Abra http://localhost:8080 e permita o acesso ao microfone para usar comandos de voz.

## Exemplos de comandos

- Recebi 3500 reais de salário hoje.
- Gastei 200 reais no mercado.
- Qual meu saldo atual?

## Testes

```powershell
mvn "-Dtest=TransactionServiceTest" test
```

## Histórico de desenvolvimento

<details>
<summary>Diagnóstico de uma requisição com erro HTTP 500</summary>

Registro de uma tentativa de integração durante o desenvolvimento. A captura mostra uma falha em `/api/assistant/text`, não uma demonstração de sucesso da rota de chat documentada acima.

![Diagnóstico HTTP 500](docs/images/diagnostico.png)

</details>

## Segurança e limitações

Projeto educacional para uso local, sem autenticação. Não publique a chave da API nem arquivos do banco de dados. As solicitações de IA e áudio são processadas pela GroqCloud e estão sujeitas aos limites do serviço. As capturas representam diferentes momentos de teste.

## Autor

Marcos Zanardi
