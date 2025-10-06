package org.example;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.data.category.DefaultCategoryDataset;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.io.File;
import java.util.List;

public class VisualizadorGrafico extends JFrame {

    private LeitorCSV leitorCSV;
    private JPanel painelGrafico;

    public VisualizadorGrafico() {
        super("Visualizador de Dados CSV");
        this.leitorCSV = new LeitorCSV();

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        painelGrafico = new JPanel(new BorderLayout());
        painelGrafico.setBorder(BorderFactory.createTitledBorder("Gráfico"));
        add(painelGrafico, BorderLayout.CENTER);

        JButton botaoCarregar = new JButton("Carregar Arquivo CSV");
        botaoCarregar.addActionListener(e -> carregarDadosCSV());

        JPanel painelBotoes = new JPanel();
        painelBotoes.add(botaoCarregar);
        add(painelBotoes, BorderLayout.SOUTH);
    }

    private void carregarDadosCSV() {
        JFileChooser seletorArquivo = new JFileChooser();
        seletorArquivo.setDialogTitle("Selecione um arquivo CSV");
        seletorArquivo.setFileFilter(new FileNameExtensionFilter("Arquivos CSV", "csv"));

        int resultado = seletorArquivo.showOpenDialog(this);
        if (resultado == JFileChooser.APPROVE_OPTION) {
            File arquivoSelecionado = seletorArquivo.getSelectedFile();
            List<RegistroVenda> dados = leitorCSV.ler(arquivoSelecionado);
            if (!dados.isEmpty()) {
                gerarGrafico(dados);
            } else {
                JOptionPane.showMessageDialog(this, "Nenhum dado válido encontrado no arquivo.", "Aviso", JOptionPane.WARNING_MESSAGE);
            }
        }
    }

    private void gerarGrafico(List<RegistroVenda> dados) {
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
        for (RegistroVenda registro : dados) {
            dataset.addValue(registro.getValor(), "Vendas", registro.getData().toString());
        }

        JFreeChart graficoDeLinhas = ChartFactory.createLineChart(
                "Vendas ao Longo do Tempo",
                "Data",
                "Valor da Venda (R$)",
                dataset,
                PlotOrientation.VERTICAL,
                true, true, false
        );

        ChartPanel chartPanel = new ChartPanel(graficoDeLinhas);
        painelGrafico.removeAll();
        painelGrafico.add(chartPanel, BorderLayout.CENTER);
        painelGrafico.revalidate();
        painelGrafico.repaint();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            VisualizadorGrafico visualizador = new VisualizadorGrafico();
            visualizador.setVisible(true);
        });
    }
}