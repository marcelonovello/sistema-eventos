//LÓGICA: Importação das camadas do sistema (Controller, Model e View) para integrar a lógica de negócios com a interface.
import controller.EventoController;
import controller.UsuarioController;
import model.Categoria;
import model.Evento;
import model.Usuario;
import view.ConsoleView;

import java.time.LocalDateTime;
import java.util.List;

//LÓGICA: Classe principal que orquestra o fluxo de execução do programa e une as peças do sistema.
public class Main {

    //LÓGICA: Definição dos objetos globais (estáticos) para que todos os métodos da Main possam acessar a interface e os controladores.
    private static final ConsoleView view = new ConsoleView();
    private static final UsuarioController usuarioCtrl = new UsuarioController();
    private static final EventoController eventoCtrl = new EventoController();

    //LÓGICA: O ponto de partida do sistema, onde os dados são carregados e o menu principal é ativado.
    public static void main(String[] args) {
        //LÓGICA: Exibe o cabeçalho inicial e informa quantos eventos foram recuperados do arquivo de persistência.
        view.cabecalho("🏙  SISTEMA DE EVENTOS DA CIDADE  —  Carregando dados...");
        System.out.printf("  %d evento(s) carregado(s) de events.data%n", eventoCtrl.total());

        //LÓGICA: Variável de controle para manter o programa em execução.
        boolean rodando = true;
        while (rodando) {
            //LÓGICA: Chama o menu da View passando o estado do login para exibir as opções corretas.
            int opcao = view.menuPrincipal(
                    usuarioCtrl.isLogado(),
                    usuarioCtrl.isLogado() ? usuarioCtrl.getUsuario().getNome() : ""
            );

            //LÓGICA: Direciona o fluxo do programa com base na escolha numérica do usuário.
            switch (opcao) {
                case 1 -> cadastrarUsuario();
                case 2 -> { if (checarLogin()) cadastrarEvento(); }
                case 3 -> { if (checarLogin()) menuConsulta(); }
                case 4 -> { if (checarLogin()) menuMeusEventos(); }
                case 5 -> { if (checarLogin()) verPerfil(); }
                case 0 -> rodando = false; //LÓGICA: Encerra o laço e finaliza o programa.
            }
        }

        view.sucesso("Até logo!");
    }

    // ─────────────────────────────────────────────────────────────────

    //LÓGICA: Função auxiliar para validar se existe um usuário logado antes de permitir o acesso a certas áreas.
    private static boolean checarLogin() {
        if (!usuarioCtrl.isLogado()) {
            view.erro("Faça o cadastro/login primeiro (opção 1).");
            view.pausar();
            return false;
        }
        return true;
    }

    //LÓGICA: Gerencia o fluxo de criação de um usuário, capturando dados da tela e enviando para o controlador.
    private static void cadastrarUsuario() {
        String[] dados = view.formCadastroUsuario();
        boolean ok = usuarioCtrl.cadastrar(dados[0], dados[1], dados[2], dados[3], dados[4]);
        if (ok) view.sucesso("Usuário cadastrado com sucesso!");
        else    view.erro("Nome e e-mail são obrigatórios.");
        view.pausar();
    }

    //LÓGICA: Coleta as informações de um novo evento via formulário e solicita ao controlador que o salve.
    private static void cadastrarEvento() {
        Object[] dados = view.formCadastroEvento();
        eventoCtrl.cadastrarEvento(
                (String) dados[0],
                (String) dados[1],
                (Categoria) dados[2],
                (LocalDateTime) dados[3],
                (String) dados[4],
                (int) dados[5]
        );
        view.sucesso("Evento cadastrado e salvo em events.data!");
        view.pausar();
    }

    //LÓGICA: Submenu de consultas que permite ao usuário filtrar eventos por status sem sair da tela de busca.
    private static void menuConsulta() {
        boolean voltar = false;
        while (!voltar) {
            int opcao = view.menuConsultarEventos();
            switch (opcao) {
                case 1 -> { view.exibirEventos(eventoCtrl.listarTodos(), "📅  TODOS OS EVENTOS"); view.pausar(); }
                case 2 -> { view.exibirEventos(eventoCtrl.listarFuturos(), "🟢  EVENTOS FUTUROS"); view.pausar(); }
                case 3 -> { view.exibirEventos(eventoCtrl.listarOcorrendo(), "🔴  OCORRENDO AGORA"); view.pausar(); }
                case 4 -> { view.exibirEventos(eventoCtrl.listarPassados(), "⚫  EVENTOS ENCERRADOS"); view.pausar(); }
                case 5 -> confirmarParticipacao();
                case 0 -> voltar = true;
            }
        }
    }

    //LÓGICA: Fluxo para inscrever o usuário logado em um evento específico através do ID.
    private static void confirmarParticipacao() {
        view.exibirEventos(eventoCtrl.listarFuturos(), "🟢  EVENTOS DISPONÍVEIS");
        String id = view.lerIdEvento();
        Usuario u = usuarioCtrl.getUsuario();
        boolean ok = eventoCtrl.confirmarParticipacao(id, u);
        if (ok) view.sucesso("Presença confirmada!");
        else    view.erro("Não foi possível confirmar a participação.");
        view.pausar();
    }

    //LÓGICA: Submenu para que o usuário gerencie apenas os eventos nos quais ele já confirmou presença.
    private static void menuMeusEventos() {
        boolean voltar = false;
        while (!voltar) {
            int opcao = view.menuMeusEventos();
            switch (opcao) {
                case 1 -> {
                    //LÓGICA: Recupera apenas os eventos vinculados ao usuário logado para exibição.
                    List<Evento> meus = eventoCtrl.eventosDoUsuario(usuarioCtrl.getUsuario());
                    view.exibirEventos(meus, "⭐  MEUS EVENTOS");
                    view.pausar();
                }
                case 2 -> cancelarParticipacao();
                case 0 -> voltar = true;
            }
        }
    }

    //LÓGICA: Fluxo para remover a inscrição de um usuário em um evento da sua lista pessoal.
    private static void cancelarParticipacao() {
        List<Evento> meus = eventoCtrl.eventosDoUsuario(usuarioCtrl.getUsuario());
        view.exibirEventos(meus, "⭐  MEUS EVENTOS");
        if (meus.isEmpty()) { view.pausar(); return; }
        String id = view.lerIdEvento();
        boolean ok = eventoCtrl.cancelarParticipacao(id, usuarioCtrl.getUsuario());
        if (ok) view.sucesso("Participação cancelada.");
        else    view.erro("Não foi possível cancelar.");
        view.pausar();
    }

    //LÓGICA: Simplesmente solicita à View que imprima os dados do usuário que está atualmente logado.
    private static void verPerfil() {
        view.exibirPerfil(usuarioCtrl.getUsuario());
        view.pausar();
    }
}