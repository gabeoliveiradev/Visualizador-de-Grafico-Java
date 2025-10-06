package org.example;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;


public class LeitorCSV {

    public List<RegistroVenda> ler(File arquivo) {
        List<RegistroVenda> registros = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(arquivo))) {
            String linha;
            br.readLine();

            while ((linha = br.readLine()) != null) {
                try {
                    registros.add(RegistroVenda.fromCsv(linha));
                } catch (Exception e) {
                    System.err.println("Erro ao fazer o parsing da linha: " + linha + " - " + e.getMessage());
                }
            }
        } catch (IOException e) {
            System.err.println("Erro ao ler o arquivo: " + e.getMessage());
        }
        return registros;
    }
}