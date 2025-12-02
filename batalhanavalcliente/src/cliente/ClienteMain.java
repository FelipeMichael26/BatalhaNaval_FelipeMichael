package cliente;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import comum.IJogo;


public class ClienteMain {

    public static IJogo jogo;
    public static int meuNumero;

    public static void main(String[] args) {

        try {
            // Conecta ao servidor RMI
            Registry registry = LocateRegistry.getRegistry("localhost", 9000);

            // Procura o objeto remoto
            jogo = (IJogo) registry.lookup("Jogo");

            // Conecta como jogador 1 ou 2
            meuNumero = jogo.conectarJogador();

            if (meuNumero == -1) {
                System.out.println("A sala já está cheia!");
                return;
            }

            System.out.println("Conectado como jogador " + meuNumero);

            // Abre a interface gráfica
            new TelaJogo();
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
