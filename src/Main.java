import projeto.Cliente;
import projeto.ResultadoAnalise;
import politicas.AnaliseCredito;
import util.CsvSaida;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        String arquivoEntrada = "clientes_analise.csv";
        String arquivoSaida = "resultado_analise.csv";

        System.out.println("Início da análise");

        CsvSaida csvSaida = new CsvSaida();
        AnaliseCredito analise = new AnaliseCredito();
        List<ResultadoAnalise> resultados = new ArrayList<>();

        try {
            System.out.println("Lendo o arquivo de entrada");
            List<Cliente> clientes = csvSaida.lerArquivo(arquivoEntrada);
            System.out.println(clientes.size() + " registros carregados");

            System.out.println("Verificando critérios de aprovação");
            for (Cliente cliente : clientes) {
                ResultadoAnalise resultado = analise.analisar(cliente);
                resultados.add(resultado);
            }
            System.out.println("Gerando resultados");
            csvSaida.escreverArquivo(arquivoSaida, resultados);

            System.out.println("Arquivo gerado: " + arquivoSaida);

        } catch (IOException e) {
            System.err.println("Erro ao gerar arquivo: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Erro ao gerar arquivo: " + e.getMessage());
            e.printStackTrace();

        }
    }
}
