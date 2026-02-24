# 📱 Sistema de Gerenciamento de Clientes — Frontend Mobile

![Java](https://img.shields.io/badge/Java-8-orange)
![TotalCross](https://img.shields.io/badge/TotalCross-7.1.0-blue)
![SQLite](https://img.shields.io/badge/SQLite-local-lightgrey)

Aplicativo mobile para gerenciamento de clientes pessoa física e jurídica, desenvolvido com TotalCross. O app opera totalmente offline com armazenamento local em SQLite, sincronizando os dados com a API REST quando há conexão disponível.

> 🔗 **Backend:** [API REST Spring Boot](https://github.com/LirouVictor/API-Rest-Spring) — Java 8 + Spring Boot 2.1.4

## ✨ Funcionalidades

- ✅ Cadastro de clientes pessoa física (CPF) e jurídica (CNPJ)
- ✅ Listagem e busca de clientes
- ✅ Edição de telefone e email
- ✅ Remoção de clientes
- ✅ Operação 100% offline com SQLite local
- ✅ Sincronização bidirecional com o servidor
- ✅ Validação de CPF/CNPJ com algoritmo verificador
- ✅ Validação de email e telefone brasileiro
- ✅ Rastreamento de status para controle de sincronização
- ✅ Interface Material Design adaptada para TotalCross

## 🚀 Tecnologias

- **Java 8**
- **TotalCross 7.1.0**
- **SQLite** (armazenamento local via API nativa TotalCross)
- **Maven** (gerenciamento de dependências)
- **JUnit 4** (testes unitários)
- **Mockito** (mocks para testes)

## 📦 Pré-requisitos

- [Java JDK 8+](https://www.oracle.com/java/technologies/javase-downloads.html)
- [Maven 3.6+](https://maven.apache.org/download.cgi)
- [TotalCross SDK 7.1.0](https://totalcross.com/)
- IDE de sua preferência (Eclipse, IntelliJ IDEA, VS Code)

## 🔄 Sincronização Offline

O app foi projetado para vendedores que trabalham sem conexão de internet. Os dados são armazenados localmente e sincronizados com o servidor quando a conexão está disponível.

### Fluxo de Sincronização

```
Upload  →  PUT  (clientes modificados)
        →  POST (clientes novos)
        →  DELETE (clientes removidos)
Download → GET  (clientes do servidor)
```

### Status de Sincronização

| Status | Descrição |
|--------|-----------|
| `NOVO` | Cadastrado localmente, ainda não enviado |
| `SINCRONIZADO` | Em sincronia com o servidor |
| `MODIFICADO` | Alterado localmente após última sincronização |
| `DELETADO` | Marcado para remoção no próximo ciclo |

> A sincronização preserva o progresso parcial: mesmo que a conexão caia durante o processo, os registros já sincronizados não são reprocessados.

## 🖥️ Telas do Aplicativo

| Tela | Descrição |
|------|-----------|
| `SplashScreen` | Inicialização e verificação do banco de dados |
| `HomeScreen` | Menu principal de navegação |
| `ListaClientesScreen` | Listagem com busca de clientes |
| `CadastroClienteScreen` | Formulário de cadastro (PF/PJ dinâmico) |
| `DetalhesClienteScreen` | Visualização e edição de cliente |
| `SincronizacaoScreen` | Painel de controle da sincronização |

## 📁 Estrutura do Projeto

```
projeto-integrador-front/
│
├── src/
│   ├── main/
│   │   ├── java/br/com/wmw/integradorfront/
│   │   │   ├── dao/
│   │   │   │   ├── ClienteDao.java
│   │   │   │   └── ConfiguracaoDao.java
│   │   │   ├── http/
│   │   │   │   ├── dto/
│   │   │   │   │   └── ClienteDto.java
│   │   │   │   ├── ClienteHttpClient.java
│   │   │   │   └── HttpResposta.java
│   │   │   ├── model/
│   │   │   │   ├── Cliente.java
│   │   │   │   ├── StatusCliente.java
│   │   │   │   └── TipoPessoa.java
│   │   │   ├── service/
│   │   │   │   ├── ClienteService.java
│   │   │   │   ├── ResultadoSincronizacao.java
│   │   │   │   └── SincronizacaoService.java
│   │   │   ├── ui/
│   │   │   │   ├── cliente/
│   │   │   │   │   ├── CadastroClienteScreen.java
│   │   │   │   │   ├── DetalhesClienteScreen.java
│   │   │   │   │   ├── ListaClientesScreen.java
│   │   │   │   │   └── SincronizacaoScreen.java
│   │   │   │   ├── componentes/
│   │   │   │   │   ├── BotaoVoltar.java
│   │   │   │   │   ├── Card.java
│   │   │   │   │   ├── ClienteItem.java
│   │   │   │   │   └── Header.java
│   │   │   │   ├── HomeScreen.java
│   │   │   │   └── SplashScreen.java
│   │   │   ├── util/
│   │   │   │   ├── Colors.java
│   │   │   │   ├── DatabaseManager.java
│   │   │   │   ├── Fonts.java
│   │   │   │   ├── Images.java
│   │   │   │   ├── MaterialConstants.java
│   │   │   │   ├── MessageBoxHelper.java
│   │   │   │   └── Validador.java
│   │   │   ├── FrontIntegradorMainWindow.java
│   │   │   └── RunIntegradorFrontApplication.java
│   │   └── resources/
│   │       └── images/
│   │           └── (arquivos .png de ícones e logo)
│   └── test/
│       └── java/br/com/wmw/integradorfront/
│           ├── model/
│           │   └── ClienteTest.java
│           ├── service/
│           │   ├── ClienteServiceTest.java
│           │   └── SincronizacaoServiceTest.java
│           └── util/
│               └── ValidadorTest.java
│
├── pom.xml
└── README.md
```

## ✔️ Validações

### CPF/CNPJ

- ✅ Algoritmo de dígitos verificadores
- ✅ Rejeita sequências repetidas (ex: `111.111.111-11`)
- ✅ Pessoa Física exige CPF (11 dígitos)
- ✅ Pessoa Jurídica exige CNPJ (14 dígitos)
- ✅ Aceita formatação com pontos e traços ou apenas números
- ✅ Impede duplicatas no banco local

### Telefone

- ✅ Formato brasileiro: `(XX) XXXXX-XXXX` ou `(XX) XXXX-XXXX`
- ✅ Aceita com ou sem formatação

### Email

- ✅ Deve conter `@` e domínio válido

### Campos Obrigatórios

- Nome, Tipo de Pessoa, CPF/CNPJ, Telefone

## 🧪 Testes

O projeto possui **45 testes automatizados** organizados em módulo Maven separado, cobrindo lógica de negócio independente de interface gráfica.

### Distribuição

| Classe | Testes | O que cobre |
|--------|--------|-------------|
| `ValidadorTest` | 12 | CPF, CNPJ, email, telefone — formatos válidos e inválidos |
| `ClienteTest` | 13 | Getters/setters, criação de PF e PJ, campos opcionais |
| `ClienteServiceTest` | 9 | CRUD via mocks do DAO, lógica de status |
| `SincronizacaoServiceTest` | 11 | Fluxo de sincronização via mocks do DAO e HTTP client |

## 💾 Banco de Dados Local

O app usa SQLite via API nativa do TotalCross (`totalcross.sql.*`).

### Esquema da Tabela de Clientes

```sql
CREATE TABLE cliente (
    id               INTEGER PRIMARY KEY AUTOINCREMENT,
    nome             TEXT NOT NULL,
    tipo_pessoa      TEXT NOT NULL,
    cpf_cnpj         TEXT NOT NULL UNIQUE,
    telefone         TEXT NOT NULL,
    email            TEXT,
    status           TEXT NOT NULL DEFAULT 'NOVO',
    servidor_id      INTEGER,
    visto_na_sincronizacao INTEGER DEFAULT 0
);
```

### Campos de Sincronização

- `status` — rastreia o ciclo de vida do registro para a sincronização
- `servidor_id` — ID correspondente no banco do servidor
- `visto_na_sincronizacao` — flag de "chamada de presença" para detectar registros deletados no servidor

---

<div align="center">
  <sub>Projeto desenvolvido como trabalho acadêmico</sub>
</div>
