package Telas;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import Model.BancoSimulado;
import Model.Venda;

public class TelaRegistroVenda extends JFrame {

    public TelaRegistroVenda(DefaultTableModel modeloTabela) {
        setTitle("Registrar Venda");
        setSize(450, 320); 
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);

        // ID da Venda
        JLabel lblId = new JLabel("ID da Venda:");
        lblId.setBounds(30, 30, 150, 25);
        add(lblId);
        
        JTextField txtId = new JTextField();
        txtId.setBounds(180, 30, 100, 25);
        add(txtId);

        // Data da Venda
        JLabel lblData = new JLabel("Data (DD/MM/AAAA):");
        lblData.setBounds(30, 70, 150, 25);
        add(lblData);
        
        // Puxa a data de hoje para facilitar os testes, mas permite edição
        JTextField txtData = new JTextField(LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
        txtData.setBounds(180, 70, 150, 25);
        add(txtData);

        // Valor Total
        JLabel lblValor = new JLabel("Valor Total (R$):");
        lblValor.setBounds(30, 110, 150, 25);
        add(lblValor);
        
        JTextField txtValor = new JTextField();
        txtValor.setBounds(180, 110, 100, 25);
        add(txtValor);

        // Botão Salvar
        JButton btnSalvar = new JButton("Registrar");
        btnSalvar.setBackground(new Color(255, 102, 0));
        btnSalvar.setForeground(Color.WHITE);
        btnSalvar.setBounds(150, 170, 100, 35);
        add(btnSalvar);

        btnSalvar.addActionListener(e -> {
            try {
                int id = Integer.parseInt(txtId.getText());
                
                // Converte a string digitada no formato brasileiro para o formato LocalDate do Java
                DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                LocalDate data = LocalDate.parse(txtData.getText(), formato);
                
                // Lê o valor digitado (substituindo vírgula por ponto para evitar erros no Java)
                double valor = Double.parseDouble(txtValor.getText().replace(",", "."));
                
                // 1. Cria a venda
                Venda v = new Venda();
                v.cadastrarVenda(id, data);
                v.valorTotal = valor; 
                
                // 2. Salva no Banco Simulado
                BancoSimulado.vendas.add(v);

                // 3. Atualiza a tabela ("ID", "Data", "Valor Total")
                modeloTabela.addRow(new Object[]{v.idVenda, v.dataVenda, v.valorTotal});

                JOptionPane.showMessageDialog(null, "Venda registrada com sucesso!");
                dispose(); 
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Erro ao registrar. Verifique se o ID/Valor são números e se a data está no formato DD/MM/AAAA.");
            }
        });
    }
}