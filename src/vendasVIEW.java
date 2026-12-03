import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;

/** Tela de consulta dos produtos vendidos. */
public class vendasVIEW extends JFrame {
    private final DefaultTableModel modelo;
    private final JTable tabela;

    public vendasVIEW() {
        setTitle("Produtos Vendidos");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(650, 420);
        setLocationRelativeTo(null);

        JLabel titulo = new JLabel("Historico de Vendas", SwingConstants.CENTER);
        titulo.setFont(new java.awt.Font("Lucida Fax", java.awt.Font.PLAIN, 22));

        modelo = new DefaultTableModel(new Object[]{"ID", "Nome", "Valor", "Status"}, 0) {
            @Override public boolean isCellEditable(int row, int column) { return false; }
        };
        tabela = new JTable(modelo);
        tabela.setRowHeight(24);

        JButton atualizar = new JButton("Atualizar");
        atualizar.addActionListener(e -> carregarVendas());
        JButton voltar = new JButton("Voltar");
        voltar.addActionListener(e -> dispose());

        javax.swing.JPanel botoes = new javax.swing.JPanel();
        botoes.add(atualizar);
        botoes.add(voltar);

        getContentPane().setLayout(new java.awt.BorderLayout(12, 12));
        getContentPane().add(titulo, java.awt.BorderLayout.NORTH);
        getContentPane().add(new JScrollPane(tabela), java.awt.BorderLayout.CENTER);
        getContentPane().add(botoes, java.awt.BorderLayout.SOUTH);

        carregarVendas();
    }

    private void carregarVendas() {
        modelo.setRowCount(0);
        try {
            ArrayList<ProdutosDTO> vendidos = new ProdutosDAO().listarProdutosVendidos();
            for (ProdutosDTO produto : vendidos) {
                modelo.addRow(new Object[]{produto.getId(), produto.getNome(), produto.getValor(), produto.getStatus()});
            }
            if (vendidos.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Ainda nao ha produtos vendidos.",
                        "Historico de vendas", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Nao foi possivel consultar as vendas: " + ex.getMessage(),
                    "Erro de banco de dados", JOptionPane.ERROR_MESSAGE);
        }
    }
}
