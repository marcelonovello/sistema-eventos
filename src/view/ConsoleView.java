package view;

import model.Categoria;
import model.Evento;
import model.Usuario;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class ConsoleView {

    private final Scanner sc = new Scanner(System.in);

    // ─────────────────────────── helpers ────────────────────────────

    private void linha() {
        System.out.println("═══════════════════════════════════════════════════════════");
    }

    private void linhaFina() {
        System.out.println("───────────────────────────────────────────────────────────");
    }

    public void cabecalho(String titulo) {
        linha();
        System.out.printf("   %s%n", titulo);
        linha();
    }

    public void pausar() {
        System.out.print("\n  Pressione ENTER para continuar...");
        sc.nextLine();
    }

    public String lerString(String prompt) {
        System.out.print("  " + prompt + ": ");
        return sc.nextLine().trim();
    }

    public int lerInt(String prompt, int min, int max) {
        while (true) {
            try {
                System.out.print("  " + prompt + ": ");
                int val = Integer.parseInt(sc.nextLine().trim());
                if (val >= min && val <= max) return val;
                System.out.printf("  ⚠  Digite um número entre %d e %d.%n", min, max);
            } catch (NumberFormatException e) {
                System.out.println("  ⚠  Entrada inválida. Tente novamente.");
            }
        }
    }

    public LocalDateTime lerDataHora(String prompt) {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        while (true) {
            System.out.print("  " + prompt + " (dd/MM/yyyy HH:mm): ");
            String entrada = sc.nextLine().trim();
            try {
                return LocalDateTime.parse(entrada, fmt);
            } catch (DateTimeParseException e) {
                System.out.println("  ⚠  Formato inválido. Use: dd/MM/yyyy HH:mm");
            }
        }
    }

    // ─────────────────────────── menus ──────────────────────────────

    public int menuPrincipal(boolean logado, String nomeUsuario) {
        cabecalho("🏙  SISTEMA DE EVENTOS DA CIDADE");
        if (logado) System.out.printf("  Bem-vindo(a), %s!%n%n", nomeUsuario);
        System.out.println("  1. Cadastrar usuário");
        if (logado) {
            System.out.println("  2. Cadastrar novo evento");
            System.out.println("  3. Consultar eventos");
            System.out.println("  4. Meus eventos confirmados");
            System.out.println("  5. Informações do meu perfil");
        }
        System.out.println("  0. Sair");
        return lerInt("Opção", 0, 5);
    }

    public int menuConsultarEventos() {
        cabecalho("📅  CONSULTAR EVENTOS");
        System.out.println("  1. Todos os eventos (ordenados por horário)");
        System.out.println("  2. Eventos futuros");
        System.out.println("  3. Ocorrendo agora");
        System.out.println("  4. Eventos já encerrados");
        System.out.println("  5. Confirmar participação em um evento");
        System.out.println("  0. Voltar");
        return lerInt("Opção", 0, 5);
    }

    public int menuMeusEventos() {
        cabecalho("⭐  MEUS EVENTOS");
        System.out.println("  1. Ver eventos confirmados");
        System.out.println("  2. Cancelar participação");
        System.out.println("  0. Voltar");
        return lerInt("Opção", 0, 2);
    }

    // ─────────────────────────── exibição ───────────────────────────

    public void exibirEventos(List<Evento> eventos, String titulo) {
        cabecalho(titulo);
        if (eventos.isEmpty()) {
            System.out.println("  Nenhum evento encontrado.");
        } else {
            for (Evento e : eventos) {
                System.out.println(e);
                linhaFina();
            }
        }
    }

    public void exibirPerfil(Usuario u) {
        cabecalho("👤  MEU PERFIL");
        System.out.println("  " + u);
        System.out.println("  Eventos confirmados: " + u.getEventosConfirmados().size());
    }

    // ─────────────────────────── formulários ────────────────────────

    public String[] formCadastroUsuario() {
        cabecalho("👤  CADASTRO DE USUÁRIO");
        String nome     = lerString("Nome completo");
        String email    = lerString("E-mail");
        String telefone = lerString("Telefone");
        String cidade   = lerString("Cidade");
        String bairro   = lerString("Bairro");
        return new String[]{nome, email, telefone, cidade, bairro};
    }

    public Object[] formCadastroEvento() {
        cabecalho("📌  CADASTRAR EVENTO");

        String nome = lerString("Nome do evento");
        String endereco = lerString("Endereço completo");

        System.out.println("\n  Categorias disponíveis:");
        Categoria[] cats = Categoria.values();
        for (int i = 0; i < cats.length; i++) {
            System.out.printf("   %2d. %s%n", i + 1, cats[i].getDescricao());
        }
        int catIdx = lerInt("Escolha a categoria", 1, cats.length) - 1;
        Categoria categoria = cats[catIdx];

        LocalDateTime horario = lerDataHora("Data e hora do evento");
        String descricao = lerString("Descrição do evento");
        int capacidade = lerInt("Capacidade máxima de participantes", 1, 100000);

        return new Object[]{nome, endereco, categoria, horario, descricao, capacidade};
    }

    public String lerIdEvento() {
        return lerString("Digite o ID do evento");
    }

    public void sucesso(String msg) {
        System.out.println("  ✅  " + msg);
    }

    public void erro(String msg) {
        System.out.println("  ❌  " + msg);
    }

    public void info(String msg) {
        System.out.println("  ℹ️   " + msg);
    }
}
