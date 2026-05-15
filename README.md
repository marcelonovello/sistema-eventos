# 🏙 Sistema de Eventos da Cidade

Sistema de console em Java para cadastro, consulta e gerenciamento de eventos urbanos.

## 📁 Estrutura do Projeto

```
SistemaEventos/
├── src/
│   ├── Main.java                        ← Ponto de entrada
│   ├── model/
│   │   ├── Categoria.java               ← Enum de categorias
│   │   ├── Evento.java                  ← Entidade Evento
│   │   └── Usuario.java                 ← Entidade Usuário
│   ├── controller/
│   │   ├── EventoController.java        ← Lógica de negócio de eventos
│   │   └── UsuarioController.java       ← Lógica de negócio do usuário
│   ├── view/
│   │   └── ConsoleView.java             ← Interface com o usuário (console)
│   └── util/
│       └── ArquivoUtil.java             ← Persistência em events.data
├── events.data                          ← Arquivo gerado automaticamente
├── DiagramaDeClasses.md                 ← Diagrama Mermaid
└── README.md
```

## ⚙️ Pré-requisitos

- Java 17+ ([Download](https://www.oracle.com/java/technologies/downloads/))
- Nenhuma dependência externa — projeto vanilla Java

## 🏗 Arquitetura

O projeto segue o padrão **MVC (Model-View-Controller)**:

| Camada | Responsabilidade |
|--------|-----------------|
| **Model** | `Evento`, `Usuario`, `Categoria` — dados e regras básicas |
| **View** | `ConsoleView` — toda interação com o terminal |
| **Controller** | `EventoController`, `UsuarioController` — orquestra a lógica |
| **Util** | `ArquivoUtil` — leitura/escrita do arquivo `events.data` |

## 🗺 Diagrama de Classes

O projeto inclui um [Diagrama de Classes completo](DiagramaDeClasses.md) 
modelado em Mermaid, documentando as relações entre entidades, controllers e utilitários.

## ▶ Como Compilar e Executar

### Via terminal

```bash
# Criar pasta de saída
mkdir -p out

# Compilar todos os .java
find src -name "*.java" | xargs javac -d out -sourcepath src

# Executar
java -cp out Main
```

### Via IntelliJ / Eclipse / NetBeans

1. Abra o projeto como projeto Java simples
2. Marque `src/` como *Sources Root*
3. Execute `Main.java`

## ✅ Funcionalidades

- [x] Cadastro de usuário (nome, e-mail, telefone, cidade, bairro)
- [x] Cadastro de eventos com: nome, endereço, categoria, horário, descrição, capacidade
- [x] 10 categorias de evento disponíveis
- [x] Listagem de todos os eventos ordenados por horário
- [x] Filtro: eventos futuros, ocorrendo agora, encerrados
- [x] Confirmação de participação (com controle de vagas)
- [x] Cancelamento de participação
- [x] Visualização dos meus eventos confirmados
- [x] Indicação em tempo real: 🟢 Agendado / 🔴 Ocorrendo Agora / ⚫ Encerrado
- [x] Persistência automática em `events.data`
- [x] Carregamento dos eventos ao iniciar o programa
- [x] Uso de `LocalDateTime` para controle de horários

## 📋 Formato do arquivo `events.data`

Cada linha representa um evento com campos separados por `|`:

```
ID|nome|endereço|CATEGORIA|dd/MM/yyyy HH:mm|descrição|capacidade|participantes
```

Exemplo:
```
ABC12345|Show de Verão|Parque Ibirapuera|SHOW|20/06/2025 19:00|Show ao ar livre|2000|150
```

- **Marcelo Novello** · [GitHub](https://github.com/marcelonovello) · [LinkedIn](https://www.linkedin.com/in/marcelo-novello/)
