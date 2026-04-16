package controller;

//LÓGICA: Importação de classes de modelo e utilitários necessários para gerenciar eventos e arquivos.
import model.Categoria;
import model.Evento;
import util.ArquivoUtil;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

//LÓGICA: Definição da classe controladora que gerencia a lógica de negócio dos eventos.
public class EventoController {

    //LÓGICA: Lista privada que armazena todos os eventos carregados na memória.
    private List<Evento> eventos;

    //LÓGICA: Construtor da classe que inicializa a lista carregando os dados persistidos via ArquivoUtil.
    public EventoController() {
        this.eventos = ArquivoUtil.carregarEventos();
    }

    //LÓGICA: Método para criar um novo objeto Evento e adicioná-lo à lista e ao arquivo físico.
    public void cadastrarEvento(String nome, String endereco, Categoria categoria,
                                LocalDateTime horario, String descricao, int capacidade) {
        //LÓGICA: Instanciação de um novo evento com os parâmetros fornecidos.
        Evento e = new Evento(nome, endereco, categoria, horario, descricao, capacidade);
        //LÓGICA: Adição do novo evento à lista principal.
        eventos.add(e);
        //LÓGICA: Chamada do método interno para persistir a alteração no arquivo.
        salvar();
    }

    //LÓGICA: Retorna todos os eventos ordenados, utilizando uma cópia para preservar a lista original.
    public List<Evento> listarTodos() {
        List<Evento> copia = new ArrayList<>(eventos);
        //LÓGICA: Ordena a lista com base na implementação da interface Comparable na classe Evento.
        Collections.sort(copia);
        return copia;
    }

    //LÓGICA: Filtra a lista para retornar apenas eventos cuja data/hora é posterior ao momento atual.
    public List<Evento> listarFuturos() {
        return eventos.stream()
                .filter(Evento::isFuturo)
                .sorted()
                .collect(Collectors.toList());
    }

    //LÓGICA: Filtra a lista para retornar eventos que estão acontecendo no momento.
    public List<Evento> listarOcorrendo() {
        return eventos.stream()
                .filter(Evento::isOcorrendo)
                .collect(Collectors.toList());
    }

    //LÓGICA: Filtra a lista para retornar eventos que já foram encerrados.
    public List<Evento> listarPassados() {
        return eventos.stream()
                .filter(Evento::isPassado)
                .sorted()
                .collect(Collectors.toList());
    }

    //LÓGICA: Percorre a lista para encontrar um evento específico através do seu identificador único (ID).
    public Evento buscarPorId(String id) {
        return eventos.stream()
                .filter(e -> e.getId().equalsIgnoreCase(id))
                .findFirst()
                .orElse(null);
    }

    //LÓGICA: Gerencia o processo de inscrição de um usuário em um evento, verificando regras de negócio.
    public boolean confirmarParticipacao(String eventoId, model.Usuario usuario) {
        Evento e = buscarPorId(eventoId);
        //LÓGICA: Verifica se o evento existe.
        if (e == null) return false;
        //LÓGICA: Verifica se ainda há vagas disponíveis no evento.
        if (!e.temVagas()) {
            System.out.println("  ⚠  Evento sem vagas disponíveis!");
            return false;
        }
        //LÓGICA: Verifica se o usuário já está inscrito para evitar duplicidade.
        if (usuario.participaDoEvento(eventoId)) {
            System.out.println("  ⚠  Você já está inscrito neste evento.");
            return false;
        }
        //LÓGICA: Incrementa o contador de participantes no evento e vincula o ID do evento ao usuário.
        e.adicionarParticipante();
        usuario.confirmarEvento(eventoId);
        //LÓGICA: Salva o estado atualizado dos dados.
        salvar();
        return true;
    }

    //LÓGICA: Gerencia o cancelamento da inscrição de um usuário em um evento.
    public boolean cancelarParticipacao(String eventoId, model.Usuario usuario) {
        Evento e = buscarPorId(eventoId);
        //LÓGICA: Valida a existência do evento e se o usuário realmente estava inscrito.
        if (e == null) return false;
        if (!usuario.participaDoEvento(eventoId)) {
            System.out.println("  ⚠  Você não está inscrito neste evento.");
            return false;
        }
        //LÓGICA: Decrementa o contador de participantes e remove o vínculo do ID no cadastro do usuário.
        e.removerParticipante();
        usuario.cancelarEvento(eventoId);
        //LÓGICA: Persiste as alterações.
        salvar();
        return true;
    }

    //LÓGICA: Filtra a lista global de eventos para mostrar apenas aqueles em que o usuário está inscrito.
    public List<Evento> eventosDoUsuario(model.Usuario usuario) {
        List<String> ids = usuario.getEventosConfirmados();
        return eventos.stream()
                .filter(e -> ids.contains(e.getId()))
                .sorted()
                .collect(Collectors.toList());
    }

    //LÓGICA: Método auxiliar privado para gravar a lista de eventos atual no armazenamento persistente.
    private void salvar() {
        ArquivoUtil.salvarEventos(eventos);
    }

    //LÓGICA: Retorna a quantidade total de eventos cadastrados no sistema.
    public int total() { return eventos.size(); }
}