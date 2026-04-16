package model;

//LÓGICA: Importações necessárias para manipular datas, formatar textos e gerar identificadores únicos.
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

//LÓGICA: A classe implementa 'Comparable' para permitir que uma lista de eventos seja organizada automaticamente por data.
public class Evento implements Comparable<Evento> {

    //LÓGICA: Constante que define como as datas serão transformadas em texto (dia/mês/ano horas:minutos).
    public static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    //LÓGICA: Atributos que definem as características de um evento.
    private String id;
    private String nome;
    private String endereco;
    private Categoria categoria;
    private LocalDateTime horario;
    private String descricao;
    private int capacidade;
    private int participantes;

    //LÓGICA: Construtor usado para criar um evento novo. Ele gera um ID aleatório de 8 caracteres.
    public Evento(String nome, String endereco, Categoria categoria,
                  LocalDateTime horario, String descricao, int capacidade) {
        this.id = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        this.nome = nome;
        this.endereco = endereco;
        this.categoria = categoria;
        this.horario = horario;
        this.descricao = descricao;
        this.capacidade = capacidade;
        this.participantes = 0;
    }

    //LÓGICA: Construtor alternativo usado para carregar eventos que já existem no banco de dados ou arquivo.
    public Evento(String id, String nome, String endereco, Categoria categoria,
                  LocalDateTime horario, String descricao, int capacity, int participantes) {
        this.id = id;
        this.nome = nome;
        this.endereco = endereco;
        this.categoria = categoria;
        this.horario = horario;
        this.descricao = descricao;
        this.capacidade = capacity;
        this.participantes = participantes;
    }

    //LÓGICA: Métodos 'Getters' e 'Setters' para acessar e modificar as informações do evento com segurança.
    public String getId() { return id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getEndereco() { return endereco; }
    public void setEndereco(String endereco) { this.endereco = endereco; }

    public Categoria getCategoria() { return categoria; }
    public void setCategoria(Categoria categoria) { this.categoria = categoria; }

    public LocalDateTime getHorario() { return horario; }
    public void setHorario(LocalDateTime horario) { this.horario = horario; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public int getCapacidade() { return capacidade; }
    public void setCapacidade(int capacidade) { this.capacidade = capacidade; }

    public int getParticipantes() { return participantes; }

    //LÓGICA: Adiciona um participante verificando se o limite (capacidade) ainda não foi atingido.
    public void adicionarParticipante() {
        if (participantes < capacidade) participantes++;
    }

    //LÓGICA: Remove um participante garantindo que o número nunca seja menor que zero.
    public void removerParticipante() {
        if (participantes > 0) participantes--;
    }

    //LÓGICA: Verifica se a data atual está entre o início do evento e até 2 horas depois do início.
    public boolean isOcorrendo() {
        LocalDateTime agora = LocalDateTime.now();
        return !agora.isBefore(horario) && agora.isBefore(horario.plusHours(2));
    }

    //LÓGICA: Define que o evento passou se o horário atual for posterior a 2 horas após o início dele.
    public boolean isPassado() {
        return LocalDateTime.now().isAfter(horario.plusHours(2));
    }

    //LÓGICA: Define que o evento é futuro se a data/hora atual for anterior ao início marcado.
    public boolean isFuturo() {
        return LocalDateTime.now().isBefore(horario);
    }

    //LÓGICA: Compara o número de inscritos com a capacidade para saber se há disponibilidade.
    public boolean temVagas() {
        return participantes < capacidade;
    }

    //LÓGICA: Regra que ensina ao Java como comparar dois eventos (usado para ordenar por horário).
    @Override
    public int compareTo(Evento outro) {
        return this.horario.compareTo(outro.horario);
    }

    //LÓGICA: Retorna um texto visual para indicar o estado atual do evento no sistema.
    public String getStatusStr() {
        if (isOcorrendo()) return "🔴 OCORRENDO AGORA";
        if (isPassado())   return "⚫ ENCERRADO";
        return "🟢 AGENDADO";
    }

    //LÓGICA: Organiza todos os dados do evento em uma única linha separada por '|' para gravação em texto.
    public String toFileString() {
        return id + "|" + nome + "|" + endereco + "|" + categoria.name() + "|"
                + horario.format(FORMATTER) + "|" + descricao + "|" + capacidade + "|" + participantes;
    }

    //LÓGICA: Cria uma representação visual formatada do evento para ser mostrada ao usuário no terminal.
    @Override
    public String toString() {
        return String.format(
                "[%s] %s  %s\n" +
                "    Categoria : %s\n" +
                "    Endereço  : %s\n" +
                "    Horário   : %s\n" +
                "    Vagas     : %d/%d\n" +
                "    Descrição : %s",
                id, nome, getStatusStr(),
                categoria.getDescricao(),
                endereco,
                horario.format(FORMATTER),
                participantes, capacidade,
                descricao
        );
    }
}