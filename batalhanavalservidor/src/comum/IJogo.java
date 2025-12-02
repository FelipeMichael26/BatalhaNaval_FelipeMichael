package comum;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface IJogo extends Remote {

    int conectarJogador() throws RemoteException;

    String realizarAtaque(int jogador, int x, int y) throws RemoteException;

    int[][] getTabuleiroInimigo(int jogador) throws RemoteException;

    int verificarVencedor() throws RemoteException;

    // ==== MÉTODOS NOVOS PARA TURNOS ====
    boolean posicionarNavio(int jogador, int x, int y) throws RemoteException;

    void marcarPronto(int jogador) throws RemoteException;

    boolean ambosProntos() throws RemoteException;

    int getTurnoAtual() throws RemoteException;
}
