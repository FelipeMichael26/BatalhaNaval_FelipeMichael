package cliente;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TelaJogo extends JFrame {

    private JButton[][] botoes = new JButton[10][10];

    private boolean colocandoNavios = true;
    private int naviosColocados = 0;
    private final int NAVIOS_POR_JOGADOR = 12;

    private int[][] tabuleiroMeu = new int[10][10];

    private JLabel status = new JLabel("Posicione seus navios (" + NAVIOS_POR_JOGADOR + ")");

    public TelaJogo() {

        setTitle("Batalha Naval - Jogador " + ClienteMain.meuNumero);
        setSize(520, 580);
        setLayout(new BorderLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel painelTabuleiro = new JPanel(new GridLayout(10, 10));

        // Cria botões
        for (int x = 0; x < 10; x++) {
            for (int y = 0; y < 10; y++) {

                JButton botao = new JButton();
                botoes[x][y] = botao;

                final int fx = x;
                final int fy = y;

                botao.addActionListener(e -> cliqueNoTabuleiro(fx, fy));

                painelTabuleiro.add(botao);
            }
        }

        // Botão PRONTO
        JButton btnPronto = new JButton("PRONTO");
        btnPronto.addActionListener(e -> clicarPronto());

        JPanel painelSul = new JPanel();
        painelSul.add(btnPronto);

        add(status, BorderLayout.NORTH);
        add(painelTabuleiro, BorderLayout.CENTER);
        add(painelSul, BorderLayout.SOUTH);

        setVisible(true);
    }

    // ===================================================
    // → QUANDO O JOGADOR CLICA EM UMA CÉLULA
    // ===================================================
    private void cliqueNoTabuleiro(int x, int y) {

        // =======================
        // 1. MODO DE POSICIONAR NAVIOS
        // =======================
        if (colocandoNavios) {

            try {

                boolean ok = ClienteMain.jogo.posicionarNavio(ClienteMain.meuNumero, x, y);

                if (ok) {

                    tabuleiroMeu[x][y] = 1; // marca local
                    botoes[x][y].setBackground(Color.GRAY);

                    naviosColocados++;

                    if (naviosColocados == NAVIOS_POR_JOGADOR) {
                        status.setText("Navios posicionados. Clique em PRONTO!");
                    }

                } else {
                    JOptionPane.showMessageDialog(this, "Essa posição já tem navio.");
                }

            } catch (Exception ex) {
                ex.printStackTrace();
            }

            return; // não ataca enquanto estiver colocando navios
        }

        // =======================
        // 2. MODO DE ATAQUE
        // =======================
        realizarAtaque(x, y);
    }

    // ===================================================
    // → QUANDO O JOGADOR CLICA NO BOTÃO PRONTO
    // ===================================================
    private void clicarPronto() {

        if (naviosColocados < NAVIOS_POR_JOGADOR) {
            JOptionPane.showMessageDialog(this, "Coloque todos os navios primeiro!");
            return;
        }

        try {

            ClienteMain.jogo.marcarPronto(ClienteMain.meuNumero);
            colocandoNavios = false;

            status.setText("Aguardando o outro jogador...");

            // Thread para esperar ambos ficarem prontos
            new Thread(() -> {
                try {
                    while (!ClienteMain.jogo.ambosProntos()) {
                        Thread.sleep(500);
                    }

                    SwingUtilities.invokeLater(() -> {
                        JOptionPane.showMessageDialog(this, "Ambos prontos! O jogo começou!");
                        atualizarTurno();
                    });

                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }).start();

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    // ===================================================
    // → ATAQUE
    // ===================================================
    private void realizarAtaque(int x, int y) {
        try {
            String resposta = ClienteMain.jogo.realizarAtaque(ClienteMain.meuNumero, x, y);

            JOptionPane.showMessageDialog(this, resposta);

            atualizarTabuleiro();
            atualizarTurno();

            int vencedor = ClienteMain.jogo.verificarVencedor();
            if (vencedor != 0) {
                JOptionPane.showMessageDialog(this, "Jogador " + vencedor + " venceu!");
                System.exit(0);
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    // ===================================================
    // → EXIBE EMBATES NO TABULEIRO DO INIMIGO
    // ===================================================
    private void atualizarTabuleiro() {
        try {
            int[][] t = ClienteMain.jogo.getTabuleiroInimigo(ClienteMain.meuNumero);

            for (int x = 0; x < 10; x++) {
                for (int y = 0; y < 10; y++) {

                    if (t[x][y] == 2) botoes[x][y].setBackground(Color.RED);     // acerto
                    if (t[x][y] == 3) botoes[x][y].setBackground(Color.BLUE);    // erro
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ===================================================
    // → ATUALIZA DE QUEM É O TURNO
    // ===================================================
    private void atualizarTurno() {
        try {
            int turno = ClienteMain.jogo.getTurnoAtual();
            if (turno == ClienteMain.meuNumero) {
                status.setText("Seu turno!");
            } else {
                status.setText("Turno do inimigo...");
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
