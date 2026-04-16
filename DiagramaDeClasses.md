# Diagrama de Classes — Sistema de Eventos da Cidade

```mermaid
classDiagram
    direction TB

    class Main {
        +main(String[] args)$
        -cadastrarUsuario()$
        -cadastrarEvento()$
        -menuConsulta()$
        -confirmarParticipacao()$
        -menuMeusEventos()$
        -cancelarParticipacao()$
        -verPerfil()$
        -checarLogin() boolean$
    }

    class Evento {
        -String id
        -String nome
        -String endereco
        -Categoria categoria
        -LocalDateTime horario
        -String descricao
        -int capacidade
        -int participantes
        +isOcorrendo() boolean
        +isPassado() boolean
        +isFuturo() boolean
        +temVagas() boolean
        +adicionarParticipante()
        +removerParticipante()
        +getStatusStr() String
        +toFileString() String
        +compareTo(Evento) int
    }

    class Usuario {
        -String nome
        -String email
        -String telefone
        -String cidade
        -String bairro
        -List~String~ eventosConfirmados
        +confirmarEvento(String)
        +cancelarEvento(String)
        +participaDoEvento(String) boolean
        +getEventosConfirmados() List~String~
    }

    class Categoria {
        <<enumeration>>
        FESTA
        SHOW
        ESPORTE
        CULTURA
        GASTRONOMIA
        TEATRO
        FEIRINHA
        RELIGIOSO
        CORPORATIVO
        OUTRO
        -String descricao
        +getDescricao() String
    }

    class EventoController {
        -List~Evento~ eventos
        +cadastrarEvento(...)
        +listarTodos() List~Evento~
        +listarFuturos() List~Evento~
        +listarOcorrendo() List~Evento~
        +listarPassados() List~Evento~
        +buscarPorId(String) Evento
        +confirmarParticipacao(String, Usuario) boolean
        +cancelarParticipacao(String, Usuario) boolean
        +eventosDoUsuario(Usuario) List~Evento~
        -salvar()
    }

    class UsuarioController {
        -Usuario usuarioLogado
        +cadastrar(...) boolean
        +isLogado() boolean
        +getUsuario() Usuario
    }

    class ConsoleView {
        -Scanner sc
        +menuPrincipal(boolean, String) int
        +menuConsultarEventos() int
        +menuMeusEventos() int
        +exibirEventos(List~Evento~, String)
        +exibirPerfil(Usuario)
        +formCadastroUsuario() String[]
        +formCadastroEvento() Object[]
        +lerIdEvento() String
        +sucesso(String)
        +erro(String)
        +info(String)
        +pausar()
    }

    class ArquivoUtil {
        <<utility>>
        -String ARQUIVO_EVENTOS$
        +salvarEventos(List~Evento~)$
        +carregarEventos() List~Evento~$
    }

    Main --> EventoController
    Main --> UsuarioController
    Main --> ConsoleView
    EventoController --> ArquivoUtil
    EventoController "1" o-- "0..*" Evento
    UsuarioController "1" o-- "0..1" Usuario
    Evento --> Categoria
```
