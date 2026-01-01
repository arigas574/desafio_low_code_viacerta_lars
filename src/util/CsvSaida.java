package util;

import projeto.Cliente;
import projeto.ResultadoAnalise;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class CsvSaida {

    public List<Cliente> lerArquivo(String caminho) throws IOException {
        List<Cliente> clientes = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(caminho))) {
            String linha = br.readLine();

            while((linha = br.readLine()) != null) {
                if (linha.trim() .isEmpty()) continue;

                String[] dados = linha.split(",");

                if (dados.length < 7) continue;

                String id = dados[0].trim();
                String nome = dados[1].trim();
                int idade = Integer.parseInt(dados[2].trim());
                double renda = Double.parseDouble(dados[3].trim());
                int meses = Integer.parseInt(dados[4].trim());
                int scores = Integer.parseInt(dados[5].trim());
                boolean inadimplente = Boolean.parseBoolean(dados[6].trim());

                clientes.add(new Cliente(id, nome, idade, renda, meses, scores, inadimplente));
            }
        }
        return clientes;
    }
    public void escreverArquivo(String caminho, List<ResultadoAnalise> resultados) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(caminho))) {
            bw.write("id,Nome,Resultado,PoliticaAplicada,Motivo");
            bw.newLine();

            for (ResultadoAnalise res : resultados) {
                bw.write(res.toCsv());
                bw.newLine();
            }
        }
    }
}
