package projeto;

public class ResultadoAnalise {
    private String id;
    private String nome;
    private StatusAnalise resultado;
    private PoliticaCredito politica;
    private MotivoAnalise motivo;

    public ResultadoAnalise(String id, String nome) {
        this.id = id;
        this.nome = nome;
        this.resultado = resultado;
        this.politica = politica;
        this.motivo = motivo;
    }

    public String toCsv() {
        return String.format("%s,%s,%s,%s,%s",
                id,
                nome,
                resultado.name(),
                politica.getCodigo(),
                motivo.getDescricao()
        );
    }

}
