import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class GameStoreApp extends JFrame {
    private Usuario usuario;
    private JLabel lblSaldo, lblTotal;
    private DefaultListModel<Jogo> model;

    public GameStoreApp(Usuario usuario) {
        this.usuario = usuario;
        setTitle("Loja de Games");
        setSize(600, 450);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new BorderLayout());

        // Lista de jogos
        model = new DefaultListModel<>();
        List<Jogo> jogos = new ArrayList<>();
        jogos.add(new Jogo("The Witcher 3", 99.90, "RPG"));
        jogos.add(new Jogo("Cyberpunk 2077", 199.90, "RPG"));
        jogos.add(new Jogo("Minecraft", 79.90, "Aventura"));
        jogos.add(new Jogo("GTA V", 89.90, "Acao"));
        jogos.forEach(model::addElement);

        JList<Jogo> listaJogos = new JList<>(model);
        panel.add(new JScrollPane(listaJogos), BorderLayout.CENTER);

        // Botões
        JButton btnAdicionar = new JButton("Adicionar ao Carrinho");
        JButton btnFinalizar = new JButton("Finalizar Compra");
        JButton btnAdicionarFundos = new JButton("Adicionar Fundos");

        JPanel botoes = new JPanel();
        botoes.add(btnAdicionar);
        botoes.add(btnFinalizar);
        botoes.add(btnAdicionarFundos);
        panel.add(botoes, BorderLayout.SOUTH);

        // Labels
        lblTotal = new JLabel("Total do Carrinho: R$ 0.00");
        lblTotal.setFont(new Font("Arial", Font.BOLD, 16));
        lblSaldo = new JLabel("Saldo: R$ " + usuario.getSaldo());
        lblSaldo.setFont(new Font("Arial", Font.BOLD, 16));

        JPanel topo = new JPanel(new GridLayout(2,1));
        topo.add(lblSaldo);
        topo.add(lblTotal);
        panel.add(topo, BorderLayout.NORTH);

        // Timer para atualizar total
        Timer t = new Timer(500, e -> lblTotal.setText(
            String.format("Total do Carrinho: R$ %.2f", usuario.getCarrinho().getTotal())
        ));
        t.start();

        // Ações
        btnAdicionar.addActionListener(e -> {
            Jogo jogoSelecionado = listaJogos.getSelectedValue();
            if (jogoSelecionado != null) {
                usuario.getCarrinho().adicionarJogo(jogoSelecionado);
                JOptionPane.showMessageDialog(this,
                    jogoSelecionado.getNome() + " adicionado ao carrinho!");
            } else {
                JOptionPane.showMessageDialog(this,
                    "Selecione um jogo para adicionar.");
            }
        });

        btnFinalizar.addActionListener(e -> {
            try {
                double total = usuario.getCarrinho().getTotal();
                usuario.debitarSaldo(total);
                usuario.getCarrinho().limpar();
                lblSaldo.setText("Saldo: R$ " + usuario.getSaldo());
                JOptionPane.showMessageDialog(this,
                    "Compra finalizada! Total: R$ " + total);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        });

        btnAdicionarFundos.addActionListener(e -> {
            String valorStr = JOptionPane.showInputDialog(this, "Digite o valor para adicionar:");
            try {
                double valor = Double.parseDouble(valorStr);
                usuario.adicionarSaldo(valor);
                lblSaldo.setText("Saldo: R$ " + usuario.getSaldo());
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Valor inválido!");
            }
        });

        add(panel);
    }

    public static void main(String[] args) {
        Usuario usuario = new Usuario("Jogador", 500.00);
        SwingUtilities.invokeLater(() -> new GameStoreApp(usuario).setVisible(true));
    }
}
