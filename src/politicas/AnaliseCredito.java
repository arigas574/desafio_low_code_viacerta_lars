package politicas;

import projeto.Cliente;
import projeto.ResultadoAnalise;
import projeto.StatusAnalise;
import projeto.PoliticaCredito;
import projeto.MotivoAnalise;

public class AnaliseCredito {
    private static final double Renda_Minima = 3000.00;

    public ResultadoAnalise analisar(Cliente cliente) {

        if (cliente.isInadimplente()) {
            return new ResultadoAnalise(
                    cliente.getId(),
                    cliente.getNome(),
                    StatusAnalise.Reprovado,
                    PoliticaCredito.Politica_1,
                    MotivoAnalise.Inadimplencia
            );
        }

        if (cliente.getScore() < 500) {
            return new ResultadoAnalise(
                    cliente.getId(),
                    cliente.getNome(),
                    StatusAnalise.Reprovado,
                    PoliticaCredito.Politica_2,
                    MotivoAnalise.scoreBaixo
            );
        if (cliente.getRenda() < Renda_Minima) {
            return new ResultadoAnalise(
                    cliente.getId(),
                    cliente.getNome(),
                    StatusAnalise.Reprovado,
                    PoliticaCredito.Politica_3,
                    MotivoAnalise.rendaInsuficiente
            );

            if (cliente.getMesesRelacionamento() < 6) {
                return new ResultadoAnalise(
                        cliente.getId(),
                        cliente.getNome(),
                        StatusAnalise.Reprovado,
                        PoliticaCredito.Politica_4,
                        MotivoAnalise.relacionamentoCurto
                );
            }

            return new ResultadoAnalise(
                    cliente.getId(),
                    cliente.getNome(),
                    StatusAnalise.Aprovado,
                    PoliticaCredito.Politica_5,
                    MotivoAnalise.aprovado
            );
            }
        }
    }
}
