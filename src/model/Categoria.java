package model;

//LÓGICA: Definição de um Enum, um tipo especial de classe usado para definir um conjunto fixo de constantes (categorias de eventos).
public enum Categoria {
    //LÓGICA: Lista de constantes disponíveis. 
    FESTA("Festa"),
    SHOW("Show / Concerto"),
    ESPORTE("Evento Esportivo"),
    CULTURA("Evento Cultural"),
    GASTRONOMIA("Festival Gastronômico"),
    TEATRO("Teatro / Cinema"),
    FEIRINHA("Feira / Exposição"),
    RELIGIOSO("Evento Religioso"),
    CORPORATIVO("Evento Corporativo"),
    OUTRO("Outro");

    //LÓGICA: Atributo final que armazena a descrição textual de cada constante da enumeração.
    private final String descricao;

    //LÓGICA: Construtor privado do Enum que associa o nome técnico (ex: FESTA) à sua descrição legível (ex: "Festa").
    Categoria(String descricao) {
        this.descricao = descricao;
    }

    //LÓGICA: Método para recuperar o valor da descrição quando for necessário exibir o nome da categoria na interface.
    public String getDescricao() {
        return descricao;
    }

    //LÓGICA: Sobrescrita do método padrão toString para que, ao imprimir o objeto, apareça a descrição e não o nome da constante.
    @Override
    public String toString() {
        return descricao;
    }
}