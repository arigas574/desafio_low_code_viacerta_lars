package projeto;

//enum para os motivos da aprovação ou rejeição
public enum MotivoAnalise {
    Inadimplencia("Cliente atualmente está com inadimplência"),
    scoreBaixo("Cliente está com um score de crédito insuficiente"),
    rendaInsuficiente("Cliente possui uma renda mensal abaixo do mínimo exigido"),
    relacionamentoCurto("Cliente possui menos de 6 meses de relacionamento"),
    aprovado("Cliente aprovado!");

    private final String descricao;

    MotivoAnalise(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}
