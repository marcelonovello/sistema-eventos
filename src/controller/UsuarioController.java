package controller;

//LÓGICA: Importação da classe Usuario que reside no pacote model, permitindo que o controlador a utilize.
import model.Usuario;

//LÓGICA: Definição da classe UsuarioController, responsável por gerenciar os dados do usuário na sessão atual.
public class UsuarioController {

    //LÓGICA: Atributo privado que armazena a instância do usuário que realizou o cadastro ou login no sistema.
    private Usuario usuarioLogado;

    //LÓGICA: Método para registrar um novo usuário, recebendo seus dados básicos como parâmetros.
    public boolean cadastrar(String nome, String email, String telefone,
                             String cidade, String bairro) {
        //LÓGICA: Verificação de segurança para impedir o cadastro caso o nome ou o e-mail estejam vazios ou apenas com espaços.
        if (nome.isBlank() || email.isBlank()) return false;
        
        //LÓGICA: Criação de um novo objeto da classe Usuario e atribuição à variável usuarioLogado, efetivando o "login".
        this.usuarioLogado = new Usuario(nome, email, telefone, cidade, bairro);
        
        //LÓGICA: Retorna verdadeiro indicando que o processo de cadastro e login inicial foi bem-sucedido.
        return true;
    }

    //LÓGICA: Método que verifica se existe algum usuário ativo no sistema, checando se o objeto não é nulo.
    public boolean isLogado() {
        return usuarioLogado != null;
    }

    //LÓGICA: Método que fornece o acesso ao objeto do usuário logado para que outras partes do sistema consultem seus dados.
    public Usuario getUsuario() {
        return usuarioLogado;
    }
}