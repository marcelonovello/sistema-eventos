package model;

//LÓGICA: Importação das classes necessárias para trabalhar com listas dinâmicas de dados.
import java.util.ArrayList;
import java.util.List;

//LÓGICA: Definição da classe Usuario, que representa a entidade de uma pessoa no sistema.
public class Usuario {
    //LÓGICA: Atributos privados para garantir o encapsulamento dos dados pessoais do usuário.
    private String nome;
    private String email;
    private String telefone;
    private String cidade;
    private String bairro;
    //LÓGICA: Lista que armazena apenas os identificadores (IDs) dos eventos em que o usuário se inscreveu.
    private List<String> eventosConfirmados; // IDs dos eventos

    //LÓGICA: Construtor que recebe as informações iniciais e inicializa a lista de eventos para evitar erros de valor nulo.
    public Usuario(String nome, String email, String telefone, String cidade, String bairro) {
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
        this.cidade = cidade;
        this.bairro = bairro;
        this.eventosConfirmados = new ArrayList<>();
    }

    //LÓGICA: Métodos acessores (getters e setters) para ler ou modificar os atributos privados de forma controlada.
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }

    public String getCidade() { return cidade; }
    public void setCidade(String cidade) { this.cidade = cidade; }

    public String getBairro() { return bairro; }
    public void setBairro(String bairro) { this.bairro = bairro; }

    public List<String> getEventosConfirmados() { return eventosConfirmados; }

    //LÓGICA: Adiciona o ID de um evento à lista do usuário, verificando antes se ele já não está inscrito para evitar duplicatas.
    public void confirmarEvento(String eventoId) {
        if (!eventosConfirmados.contains(eventoId)) {
            eventosConfirmados.add(eventoId);
        }
    }

    //LÓGICA: Remove o ID de um evento da lista, cancelando a participação do usuário.
    public void cancelarEvento(String eventoId) {
        eventosConfirmados.remove(eventoId);
    }

    //LÓGICA: Verifica se um determinado ID de evento consta na lista de confirmações do usuário.
    public boolean participaDoEvento(String eventoId) {
        return eventosConfirmados.contains(eventoId);
    }

    //LÓGICA: Sobrescreve o método padrão para retornar uma string formatada com os dados principais do usuário.
    @Override
    public String toString() {
        return String.format("Nome: %s | Email: %s | Tel: %s | Cidade: %s | Bairro: %s",
                nome, email, telefone, cidade, bairro);
    }
}