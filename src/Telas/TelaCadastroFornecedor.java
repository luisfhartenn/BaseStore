package Telas;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import Model.BancoSimulado;
import Model.Fornecedor;

public class TelaCadastroFornecedor extends JFrame {

    public TelaCadastroFornecedor(DefaultTableModel modeloTabela) {
        setTitle("Cadastrar Fornecedor");
        setSize(450, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);

        // ID
        JLabel lblId = new JLabel("ID Fornecedor:");
        lblId.setBounds(30, 20, 150, 25);
        add(lblId);
        JTextField txtId = new JTextField();
        txtId.setBounds(150, 20, 100, 25);
        add(txtId);

        // Nome
        JLabel lblNome = new JLabel("Nome Empresa:");
        lblNome.setBounds(30, 60, 150, 25);
        add(lblNome);
        JTextField txtNome = new JTextField();
        txtNome.setBounds(150, 60, 250, 25);
        add(txtNome);

        // CNPJ
        JLabel lblCnpj = new JLabel("CNPJ:");
        lblCnpj.setBounds(30, 100, 150, 25);
        add(lblCnpj);
        JTextField txtCnpj = new JTextField();
        txtCnpj.setBounds(150, 100, 250, 25);
        add(txtCnpj);

        // E-mail
        JLabel lblEmail = new JLabel("E-mail:");
        lblEmail.setBounds(30, 140, 150, 25);
        add(lblEmail);
        JTextField txtEmail = new JTextField();
        txtEmail.setBounds(150, 140, 250, 25);
        add(txtEmail);

        // Endereço
        JLabel lblEndereco = new JLabel("Endereço:");
        lblEndereco.setBounds(30, 180, 150, 25);
        add(lblEndereco);
        JTextField txtEndereco = new JTextField();
        txtEndereco.setBounds(150, 180, 250, 25);
        add(txtEndereco);

        // Telefone
        JLabel lblTelefone = new JLabel("Telefone:");
        lblTelefone.setBounds(30, 220, 150, 25);
        add(lblTelefone);
        JTextField txtTelefone = new JTextField();
        txtTelefone.setBounds(150, 220, 250, 25);
        add(txtTelefone);

        // Botão Salvar
        JButton btnSalvar = new JButton("Salvar");
        btnSalvar.setBackground(new Color(255, 102, 0));
        btnSalvar.setForeground(Color.WHITE);
        btnSalvar.setBounds(150, 280, 100, 35);
        add(btnSalvar);

        btnSalvar.addActionListener(e -> {
            try {
                int id = Integer.parseInt(txtId.getText());
                
                // 1. Cria o Fornecedor usando o método da sua classe
                Fornecedor f = new Fornecedor();
                f.cadastrarFornecedor(id, txtNome.getText(), txtEndereco.getText(), txtEmail.getText(), txtTelefone.getText(), txtCnpj.getText());
                
                // 2. Salva no Banco Simulado
                BancoSimulado.fornecedores.add(f);

                // 3. Atualiza a tabela ("ID", "Nome do Fornecedor", "CNPJ", "E-Mail", "Endereço", "Telefone")
                modeloTabela.addRow(new Object[]{f.idPessoa, f.nomePessoa, f.cnpj, f.emailPessoa, f.enderecoPessoa, f.telefonePessoa});

                JOptionPane.showMessageDialog(null, "Fornecedor salvo com sucesso!");
                dispose(); 
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Erro ao salvar. Verifique se o ID é um número.");
            }
        });
    }
}