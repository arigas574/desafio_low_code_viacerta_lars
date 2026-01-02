package projeto;

//enum das politicas de credito
public enum PoliticaCredito {
    Politica_1("Inadimplência"),
    Politica_2("Score Insuficiente"),
    Politica_3("Renda Mínima"),
    Politica_4("Relacionamento Insuficiente"),
    Politica_5("Aprovado");

    private final String codigo;

    PoliticaCredito(String codigo) {
        this.codigo = codigo;
    }

    public String getCodigo() {
        return codigo;
    }
}
