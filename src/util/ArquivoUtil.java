package util;

//LÓGICA: Importação de classes do modelo para manipulação de dados e de classes do Java para entrada e saída (IO).
import model.Categoria;
import model.Evento;

import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

//LÓGICA: Classe utilitária responsável por realizar a persistência de dados (salvar e carregar do disco).
public class ArquivoUtil {

    //LÓGICA: Constante que define o nome do arquivo de texto onde os eventos serão armazenados.
    private static final String ARQUIVO_EVENTOS = "events.data";
    //LÓGICA: Definição do formato de data e hora para garantir que a escrita e a leitura sejam compatíveis.
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    //LÓGICA: Método estático que recebe uma lista de eventos e a grava no arquivo físico.
    public static void salvarEventos(List<Evento> eventos) {
        //LÓGICA: Uso do 'try-with-resources' para garantir que o arquivo seja fechado automaticamente após o uso.
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(ARQUIVO_EVENTOS))) {
            //LÓGICA: Percorre cada objeto do tipo Evento presente na lista.
            for (Evento e : eventos) {
                //LÓGICA: Chama o método toFileString do objeto (que formata os dados) e escreve no arquivo.
                writer.write(e.toFileString());
                //LÓGICA: Adiciona uma quebra de linha para que o próximo evento fique na linha de baixo.
                writer.newLine();
            }
        } catch (IOException ex) {
            //LÓGICA: Tratamento de erro caso ocorra algum problema físico ao acessar o disco.
            System.err.println("Erro ao salvar eventos: " + ex.getMessage());
        }
    }

    //LÓGICA: Método estático que lê o arquivo e transforma as linhas de texto novamente em uma lista de objetos.
    public static List<Evento> carregarEventos() {
        List<Evento> eventos = new ArrayList<>();
        File arquivo = new File(ARQUIVO_EVENTOS);
        
        //LÓGICA: Verifica se o arquivo existe. Se não existir (primeira execução), retorna a lista vazia.
        if (!arquivo.exists()) return eventos;

        //LÓGICA: Abre o arquivo para leitura linha por linha através do BufferedReader.
        try (BufferedReader reader = new BufferedReader(new FileReader(arquivo))) {
            String linha;
            //LÓGICA: Loop que continua enquanto houver linhas para ler no arquivo.
            while ((linha = reader.readLine()) != null) {
                linha = linha.trim();
                //LÓGICA: Ignora linhas que porventura estejam em branco.
                if (linha.isEmpty()) continue;
                
                try {
                    //LÓGICA: Divide a linha em partes usando o caractere '|' como separador (limitado a 8 partes).
                    String[] partes = linha.split("\\|", 8);
                    if (partes.length < 8) continue;
                    
                    //LÓGICA: Extração de cada campo do array de strings resultante do split.
                    String id          = partes[0];
                    String nome        = partes[1];
                    String endereco    = partes[2];
                    //LÓGICA: Converte o texto da categoria de volta para o tipo constante (Enum).
                    Categoria cat      = Categoria.valueOf(partes[3]);
                    //LÓGICA: Converte o texto da data de volta para um objeto LocalDateTime usando o formatador.
                    LocalDateTime dt   = LocalDateTime.parse(partes[4], FORMATTER);
                    String descricao   = partes[5];
                    //LÓGICA: Converte os textos numéricos para o tipo primitivo inteiro (int).
                    int capacidade     = Integer.parseInt(partes[6]);
                    int participantes  = Integer.parseInt(partes[7]);
                    
                    //LÓGICA: Cria uma nova instância de Evento com os dados lidos e a adiciona na lista.
                    eventos.add(new Evento(id, nome, endereco, cat, dt, descricao, capacidade, participantes));
                } catch (Exception ex) {
                    //LÓGICA: Se uma linha específica estiver com formato inválido, ela é ignorada sem travar o programa.
                    System.err.println("Linha inválida ignorada: " + linha);
                }
            }
        } catch (IOException ex) {
            //LÓGICA: Tratamento de erro geral para falhas de leitura no arquivo.
            System.err.println("Erro ao carregar eventos: " + ex.getMessage());
        }
        //LÓGICA: Retorna a lista populada com os objetos reconstruídos.
        return eventos;
    }
}