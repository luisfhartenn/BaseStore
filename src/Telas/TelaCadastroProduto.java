package Telas;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import Model.BancoSimulado;
import Model.Produto;

public class TelaCadastroProduto extends JFrame {

    public TelaCadastroProduto(DefaultTableModel modeloTabela) {
        setTitle("Cadastrar Produto");
        setSize(450, 300);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // Fecha só ela mesma
        setLocationRelativeTo(null);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);

        JLabel lblId = new JLabel("ID do Produto:");
        lblId.setBounds(30, 30, 150, 25);
        add(lblId);

        JTextField txtId = new JTextField();
        txtId.setBounds(150, 30, 100, 25);
        add(txtId);

        JLabel lblNome = new JLabel("Nome do Produto:");
        lblNome.setBounds(30, 70, 150, 25);
        add(lblNome);

        JTextField txtNome = new JTextField();
        txtNome.setBounds(150, 70, 250, 25);
        add(txtNome);

        JLabel lblPreco = new JLabel("Preço (R$):");
        lblPreco.setBounds(30, 110, 150, 25);
        add(lblPreco);

        JTextField txtPreco = new JTextField();
        txtPreco.setBounds(150, 110, 100, 25);
        add(txtPreco);

        JButton btnSalvar = new JButton("Salvar");
        btnSalvar.setBackground(new Color(255, 102, 0));
        btnSalvar.setForeground(Color.WHITE);
        btnSalvar.setBounds(150, 180, 100, 35);
        add(btnSalvar);

        btnSalvar.addActionListener(e -> {
            try {
                // 1. Cria o objeto e salva no Banco Simulado
                Produto p = new Produto();
                p.idProduto = Integer.parseInt(txtId.getText());
                p.nomeProduto = txtNome.getText();
                p.preco = Double.parseDouble(txtPreco.getText());
                
                BancoSimulado.produtos.add(p);

                // 2. Atualiza a tabela na tela do Dashboard imediatamente
                modeloTabela.addRow(new Object[]{p.idProduto, p.nomeProduto, p.preco});

                JOptionPane.showMessageDialog(null, "Produto salvo com sucesso!");
                dispose(); // Fecha esta janelinha após salvar

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Erro ao salvar. Verifique se digitou números corretamente no ID e Preço.");
            }
        });
    }
}