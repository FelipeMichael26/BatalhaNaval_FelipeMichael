package servidor;

import comum.IJogo;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class JogoServidor extends UnicastRemoteObject implements IJogo {

    private int[][] tabuleiro1 = new int[10][10];
    private int[][] tabuleiro2 = new int[10][10];

    private boolean pronto1 = false;
    private boolean pronto2 = false;

    private int jogadoresConectados = 0;

    private int turnoAtual = 1; // jogador 1 sempre começa

    public JogoServidor() throws RemoteException {
        super();
    }

    // ================================
    // CONEXÃO DE JOGADORES
    // ================================
    @Override
    public int conectarJogador() throws RemoteException {
        if (jogadoresConectados < 2) {
            jogadoresConectados++;
            return jogadoresConectados;
        }
        return -1; // sala cheia
    }

    // ================================
    // POSICIONAMENTO DE NAVIOS
    // ================================
    @Override
    public boolean posicionarNavio(int jogador, int x, int y) throws RemoteException {
        int[][] tab = (jogador == 1 ? tabuleiro1 : tabuleiro2);

        // só pode colocar navio em célula vazia
        if (tab[x][y] == 0) {
            tab[x][y] = 1; // navio
            return true;
        }
        return false;
    }

    // ================================
    // JOGADOR CLICA EM PRONTO
    // ================================
    @Override
    public void marcarPronto(int jogador) throws RemoteException {
        if (jogador == 1) pronto1 = true;
        else pronto2 = true;
    }

    @Override
    public boolean ambosProntos() throws RemoteException {
        return (pronto1 && pronto2);
    }

    // ================================
    // TURNO ATUAL
    // ================================
    @Override
    public int getTurnoAtual() throws RemoteException {
        return turnoAtual;
    }

    private void alternarTurno() {
        turnoAtual = (turnoAtual == 1 ? 2 : 1);
    }

    // ================================
    // ATAQUE
    // ================================
    @Override
    public String realizarAtaque(int jogador, int x, int y) throws RemoteException {

        // impedir ataque fora do turno
        if (jogador != turnoAtual) {
            return "Não é seu turno!";
        }

        int[][] alvo = (jogador == 1 ? tabuleiro2 : tabuleiro1);

        if (alvo[x][y] == 1) {
            alvo[x][y] = 2; // acertou navio
            alternarTurno();
            return "ACERTOU!";
        }
        else if (alvo[x][y] == 0) {
            alvo[x][y] = 3; // errou
            alternarTurno();
            return "ERROU!";
        }

        return "Essa posição já foi atacada.";
    }

    // ================================
    // TABULEIRO DO INIMIGO
    // ================================
    @Override
    public int[][] getTabuleiroInimigo(int jogador) throws RemoteException {
        return (jogador == 1 ? tabuleiro2 : tabuleiro1);
    }

    // ================================
    // VERIFICAR VENCEDOR
    // ================================
    @Override
    public int verificarVencedor() throws RemoteException {
        if (todosNaviosDestruidos(tabuleiro1)) return 2;
        if (todosNaviosDestruidos(tabuleiro2)) return 1;
        return 0;
    }

    private boolean todosNaviosDestruidos(int[][] t) {
        for (int i = 0; i < 10; i++)
            for (int j = 0; j < 10; j++)
                if (t[i][j] == 1)
                    return false;
        return true;
    }
}
