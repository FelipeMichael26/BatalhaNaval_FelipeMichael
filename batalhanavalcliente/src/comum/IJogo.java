package comum;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface IJogo extends Remote {

    // Conexão
    int conectarJogador() throws RemoteException;

    // Posicionar navios
    boolean posicionarNavio(int jogador, int x, int y) throws RemoteException;

    // Jogador clica em "Pronto"
    void marcarPronto(int jogador) throws RemoteException;

    // Servidor responde quando os 2 jogadores estiverem prontos
    boolean ambosProntos() throws RemoteException;

    // Retorna de quem é o turno (1 ou 2)
    int getTurnoAtual() throws RemoteException;

    // Ataque
    String realizarAtaque(int jogador, int x, int y) throws RemoteException;

    // Tabuleiro
    int[][] getTabuleiroInimigo(int jogador) throws RemoteException;

    // Final
    int verificarVencedor() throws RemoteException;
}
