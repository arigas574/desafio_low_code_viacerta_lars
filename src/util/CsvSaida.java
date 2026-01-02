package util;

import projeto.Cliente;
import projeto.ResultadoAnalise;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class CsvSaida {

    public List<Cliente> lerArquivo(String caminho) throws IOException {
        List<Cliente> clientes = new ArrayList<>();

        //leitor de arquivos grandes
        try (BufferedReader br = new BufferedReader(new FileReader(caminho))) {
            String linha = br.readLine(); //pula cabeçalho

            //le todas as linhas
            while ((linha = br.readLine()) != null) {
                if (linha.trim().isEmpty()) continue; //ignora linhas em branco

                String[] dados = linha.split(","); //separa as virgulas para ler o csv

                if (dados.length < 7) continue; //validação de colunas

                //trim apaga espaços em branco caso tenha antes
                String id = dados[0].trim();
                String nome = dados[1].trim();
                int idade = Integer.parseInt(dados[2].trim());
                double renda = Double.parseDouble(dados[3].trim());
                int meses = Integer.parseInt(dados[4].trim());
                int score = Integer.parseInt(dados[5].trim());
                boolean inadimplente = Boolean.parseBoolean(dados[6].trim());

                clientes.add(new Cliente(id, nome, idade, renda, meses, score, inadimplente));
            }
        }
        return clientes;
    }

    //escritor do novo arquivo de saida
    public void escreverArquivo(String caminho, List<ResultadoAnalise> resultados) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(caminho))) {
            bw.write("id,Nome,Idade,Resultado,PoliticaAplicada,Motivo"); //cabeçalho novo do arquivo de saida
            bw.newLine();

            for (ResultadoAnalise res : resultados) {
                bw.write(res.toCsv());
                bw.newLine();
            }
        }
    }
}