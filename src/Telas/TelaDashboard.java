package Telas;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import Model.BancoSimulado;
import Model.Cliente;
import Model.Fornecedor;
import Model.Produto;
import Model.Venda;

public class TelaDashboard extends JFrame {

    private JPanel painelCentral;

    public TelaDashboard() {
        setTitle("BaseStore - Dashboard");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // --- Menu Lateral ---
        JPanel painelLateral = new JPanel();
        painelLateral.setLayout(new GridLayout(8, 1, 5, 15));
        painelLateral.setBackground(new Color(0, 0, 153));
        painelLateral.setPreferredSize(new Dimension(200, 600));

        JLabel lblLogo = new JLabel("BaseStore", SwingConstants.CENTER);
        lblLogo.setForeground(new Color(255, 102, 0));
        lblLogo.setFont(new Font("Segoe UI", Font.BOLD, 20));
        painelLateral.add(lblLogo);

        JButton btnDashboard = criarBotaoMenu("Dashboard");
        JButton btnProdutos = criarBotaoMenu("Produtos");
        JButton btnFornecedores = criarBotaoMenu("Fornecedores");
        JButton btnClientes = criarBotaoMenu("Clientes");
        JButton btnVendas = criarBotaoMenu("Vendas");
        JButton btnSair = criarBotaoMenu("Sair");

        painelLateral.add(btnDashboard);
        painelLateral.add(btnProdutos);
        painelLateral.add(btnFornecedores);
        painelLateral.add(btnClientes);
        painelLateral.add(btnVendas);
        painelLateral.add(btnSair);

        add(painelLateral, BorderLayout.WEST);

        // --- Área Central Dinâmica ---
        painelCentral = new JPanel(new BorderLayout());
        painelCentral.setBackground(Color.WHITE);
        painelCentral.add(new JLabel("Bem-vindo ao BaseStore! Selecione uma opção ao lado.", SwingConstants.CENTER), BorderLayout.CENTER);
        add(painelCentral, BorderLayout.CENTER);

        // --- Ações do Menu ---
        btnDashboard.addActionListener(e -> mostrarPainelHome());
        btnProdutos.addActionListener(e -> mostrarPainelProdutos());
        btnClientes.addActionListener(e -> mostrarPainelClientes());
        btnFornecedores.addActionListener(e -> mostrarPainelFornecedores());
        btnVendas.addActionListener(e -> mostrarPainelVendas());
        
        btnSair.addActionListener(e -> {
            new TelaLogin().setVisible(true);
            dispose();
        });
    }
    
    private void mostrarPainelHome() {
        painelCentral.removeAll(); // Limpa o centro
        
        // Restaura a mensagem inicial
        painelCentral.add(new JLabel("Bem-vindo ao BaseStore! Selecione uma opção ao lado.", SwingConstants.CENTER), BorderLayout.CENTER);
        
        // Atualiza a tela
        painelCentral.revalidate();
        painelCentral.repaint();
    }

    private void mostrarPainelProdutos() {
        painelCentral.removeAll(); // Limpa o centro

        // Topo com Título e Botão de Adicionar
        JPanel painelTopo = new JPanel(new BorderLayout());
        painelTopo.setBackground(Color.WHITE);
        painelTopo.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JLabel lblTitulo = new JLabel("Lista de Produtos");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 18));
        painelTopo.add(lblTitulo, BorderLayout.WEST);

        JButton btnNovoProduto = new JButton("+ Novo Produto");
        btnNovoProduto.setBackground(new Color(255, 102, 0));
        btnNovoProduto.setForeground(Color.WHITE);
        painelTopo.add(btnNovoProduto, BorderLayout.EAST);

        // Tabela de Produtos
        String[] colunas = {"ID", "Nome do Produto", "Preço (R$)"};
        DefaultTableModel modeloTabela = new DefaultTableModel(colunas, 0);

        // Carrega os dados salvos no BancoSimulado
        for (Produto p : BancoSimulado.produtos) {
            modeloTabela.addRow(new Object[]{p.idProduto, p.nomeProduto, p.preco});
        }

        JTable tabela = new JTable(modeloTabela);
        JScrollPane scroll = new JScrollPane(tabela);

        painelCentral.add(painelTopo, BorderLayout.NORTH);
        painelCentral.add(scroll, BorderLayout.CENTER);

        // Ação para abrir a tela de cadastro enviando a tabela junto
        btnNovoProduto.addActionListener(e -> {
            new TelaCadastroProduto(modeloTabela).setVisible(true);
        });

        // Atualiza a tela
        painelCentral.revalidate();
        painelCentral.repaint();
    }
    
        private void mostrarPainelClientes() {
        painelCentral.removeAll(); // Limpa o centro

        // Topo com Título e Botão de Adicionar
        JPanel painelTopo = new JPanel(new BorderLayout());
        painelTopo.setBackground(Color.WHITE);
        painelTopo.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JLabel lblTitulo = new JLabel("Lista de Clientes");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 18));
        painelTopo.add(lblTitulo, BorderLayout.WEST);

        JButton btnNovoCliente = new JButton("+ Novo Cliente");
        btnNovoCliente.setBackground(new Color(255, 102, 0));
        btnNovoCliente.setForeground(Color.WHITE);
        painelTopo.add(btnNovoCliente, BorderLayout.EAST);

        // Tabela de Produtos
        String[] colunas = {"ID", "Nome do Cliente", "CPF", "E-Mail", "Endereço", "Telefone"};
        DefaultTableModel modeloTabela = new DefaultTableModel(colunas, 0);

        // Carrega os dados salvos no BancoSimulado
        for (Cliente c : BancoSimulado.clientes) {
            modeloTabela.addRow(new Object[]{c.idPessoa, c.nomePessoa, c.cpf, c.emailPessoa, c.enderecoPessoa, c.telefonePessoa});
        }

        JTable tabela = new JTable(modeloTabela);
        JScrollPane scroll = new JScrollPane(tabela);

        painelCentral.add(painelTopo, BorderLayout.NORTH);
        painelCentral.add(scroll, BorderLayout.CENTER);

        // Ação para abrir a tela de cadastro enviando a tabela junto
        btnNovoCliente.addActionListener(e -> {
            new TelaCadastroCliente(modeloTabela).setVisible(true);
        });

        // Atualiza a tela
        painelCentral.revalidate();
        painelCentral.repaint();
    }
        
        private void mostrarPainelFornecedores() {
        painelCentral.removeAll(); // Limpa o centro

        // Topo com Título e Botão de Adicionar
        JPanel painelTopo = new JPanel(new BorderLayout());
        painelTopo.setBackground(Color.WHITE);
        painelTopo.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JLabel lblTitulo = new JLabel("Lista de Fornecedores");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 18));
        painelTopo.add(lblTitulo, BorderLayout.WEST);

        JButton btnNovoCliente = new JButton("+ Novo Fornecedor");
        btnNovoCliente.setBackground(new Color(255, 102, 0));
        btnNovoCliente.setForeground(Color.WHITE);
        painelTopo.add(btnNovoCliente, BorderLayout.EAST);

        // Tabela de Produtos
        String[] colunas = {"ID", "Nome do Fornecedor", "CNPJ", "E-Mail", "Endereço", "Telefone"};
        DefaultTableModel modeloTabela = new DefaultTableModel(colunas, 0);

        // Carrega os dados salvos no BancoSimulado
        for (Fornecedor f : BancoSimulado.fornecedores) {
            modeloTabela.addRow(new Object[]{f.idPessoa, f.nomePessoa, f.cnpj, f.emailPessoa, f.enderecoPessoa, f.telefonePessoa});
        }

        JTable tabela = new JTable(modeloTabela);
        JScrollPane scroll = new JScrollPane(tabela);

        painelCentral.add(painelTopo, BorderLayout.NORTH);
        painelCentral.add(scroll, BorderLayout.CENTER);

        // Ação para abrir a tela de cadastro enviando a tabela junto
        btnNovoCliente.addActionListener(e -> {
            new TelaCadastroFornecedor(modeloTabela).setVisible(true);
        });

        // Atualiza a tela
        painelCentral.revalidate();
        painelCentral.repaint();
    }
        
        private void mostrarPainelVendas() {
        painelCentral.removeAll(); // Limpa o centro

        // Topo com Título e Botão de Adicionar
        JPanel painelTopo = new JPanel(new BorderLayout());
        painelTopo.setBackground(Color.WHITE);
        painelTopo.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JLabel lblTitulo = new JLabel("Lista de Vendas");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 18));
        painelTopo.add(lblTitulo, BorderLayout.WEST);

        JButton btnNovoCliente = new JButton("+ Nova Venda");
        btnNovoCliente.setBackground(new Color(255, 102, 0));
        btnNovoCliente.setForeground(Color.WHITE);
        painelTopo.add(btnNovoCliente, BorderLayout.EAST);

        // Tabela de Produtos
        String[] colunas = {"ID", "Data", "Valor Total"};
        DefaultTableModel modeloTabela = new DefaultTableModel(colunas, 0);

        // Carrega os dados salvos no BancoSimulado
        for (Venda v : BancoSimulado.vendas) {
            modeloTabela.addRow(new Object[]{v.idVenda, v.dataVenda, v.valorTotal});
        }

        JTable tabela = new JTable(modeloTabela);
        JScrollPane scroll = new JScrollPane(tabela);

        painelCentral.add(painelTopo, BorderLayout.NORTH);
        painelCentral.add(scroll, BorderLayout.CENTER);

        // Ação para abrir a tela de cadastro enviando a tabela junto
        btnNovoCliente.addActionListener(e -> {
            new TelaRegistroVenda(modeloTabela).setVisible(true);
        });

        // Atualiza a tela
        painelCentral.revalidate();
        painelCentral.repaint();
    }

    private JButton criarBotaoMenu(String texto) {
        JButton botao = new JButton(texto);
        botao.setForeground(Color.WHITE);
        botao.setBackground(new Color(0, 0, 153));
        botao.setFocusPainted(false);
        botao.setBorderPainted(false);
        botao.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        return botao;
    }
}