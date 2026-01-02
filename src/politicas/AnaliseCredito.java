package politicas;

import projeto.Cliente;
import projeto.ResultadoAnalise;
import projeto.StatusAnalise;
import projeto.PoliticaCredito;
import projeto.MotivoAnalise;

public class AnaliseCredito {

    //renda minima decidi colocar aqui para caso tenha que mudar o minimo, saber onde está
    private static final double Renda_Minima = 3000.00;

    public ResultadoAnalise analisar(Cliente cliente) {

        //ifs para verificação do cliente para saber se foi aprovado ou não, a politica verificada e o motivo
        if (cliente.isInadimplente()) {
            return new ResultadoAnalise(
                    cliente.getId(),
                    cliente.getNome(),
                    cliente.getIdade(),
                    StatusAnalise.Reprovado,
                    PoliticaCredito.Politica_1,
                    MotivoAnalise.Inadimplencia
            );
        }

        if (cliente.getScore() < 500) {
            return new ResultadoAnalise(
                    cliente.getId(),
                    cliente.getNome(),
                    cliente.getIdade(),
                    StatusAnalise.Reprovado,
                    PoliticaCredito.Politica_2,
                    MotivoAnalise.scoreBaixo
            );
        }

        if (cliente.getRenda() < Renda_Minima) {
            return new ResultadoAnalise(
                    cliente.getId(),
                    cliente.getNome(),
                    cliente.getIdade(),
                    StatusAnalise.Reprovado,
                    PoliticaCredito.Politica_3,
                    MotivoAnalise.rendaInsuficiente
            );
        }

        if (cliente.getMesesRelacionamento() < 6) {
            return new ResultadoAnalise(
                    cliente.getId(),
                    cliente.getNome(),
                    cliente.getIdade(),
                    StatusAnalise.Reprovado,
                    PoliticaCredito.Politica_4,
                    MotivoAnalise.relacionamentoCurto
            );
        }

        return new ResultadoAnalise(
                cliente.getId(),
                cliente.getNome(),
                cliente.getIdade(),
                StatusAnalise.Aprovado,
                PoliticaCredito.Politica_5,
                MotivoAnalise.aprovado
        );
    }
}