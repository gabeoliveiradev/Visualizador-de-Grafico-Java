package org.example;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class RegistroVenda {

    private LocalDate data;
    private double valor;

    public RegistroVenda(LocalDate data, double valor) {
        this.data = data;
        this.valor = valor;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public static RegistroVenda fromCsv(String linhaCSV) throws Exception {
        String[] partes = linhaCSV.split(",");
        if (partes.length != 2) {
            throw new Exception("Formato de linha CSV inválido. Esperado 'data,valor'.");
        }

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate data = LocalDate.parse(partes[0].trim(), formatter);
        double valor = Double.parseDouble(partes[1].trim());

        return new RegistroVenda(data, valor);
    }

    @Override
    public String toString() {
        return "RegistroVenda{" +
                "data=" + data +
                ", valor=" + valor +
                '}';
    }
}