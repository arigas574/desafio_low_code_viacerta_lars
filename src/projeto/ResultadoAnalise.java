package projeto;

public class ResultadoAnalise {
    private String id;
    private String nome;
    private int idade;
    private StatusAnalise resultado;
    private PoliticaCredito politica;
    private MotivoAnalise motivo;

    public ResultadoAnalise(String id, String nome, int idade, StatusAnalise resultado, PoliticaCredito politica, MotivoAnalise motivo) {
        this.id = id;
        this.nome = nome;
        this.idade = idade;
        this.resultado = resultado;
        this.politica = politica;
        this.motivo = motivo;
    }

    //formato que vai sair no csv
    public String toCsv() {
        return id + "," + nome + "," + idade + "," + resultado.name() + "," + politica.getCodigo() + "," + motivo.getDescricao();
    }
}
