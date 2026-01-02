import politicas.AnaliseCredito;
import projeto.Cliente;
import projeto.ResultadoAnalise;
import util.CsvSaida;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        //definição dos arquivos de entrada e saída
        String arquivoEntrada = "clientes_analise.csv";
        String arquivoSaida = "resultado_analise.csv";

        System.out.println("Iniciando processo");

        //leitor do arquivo
        CsvSaida leitorCsv = new CsvSaida();
        AnaliseCredito analise = new AnaliseCredito();

        List<ResultadoAnalise> resultados = new ArrayList<>();

        //execução
        try {
            List<Cliente> clientes = leitorCsv.lerArquivo(arquivoEntrada);
            System.out.println("Clientes lidos: " + clientes.size());

            for (Cliente cliente : clientes) {
                ResultadoAnalise resultado = analise.analisar(cliente);
                resultados.add(resultado);
            }

            leitorCsv.escreverArquivo(arquivoSaida, resultados);
            System.out.println("Arquivo gerado: " + arquivoSaida);

        //caso de erro
        } catch (Exception e) {
            System.err.println("Erro: " + e.getMessage());
            e.printStackTrace();
        }
    }
}