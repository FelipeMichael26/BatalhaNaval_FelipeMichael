package servidor;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;


public class ServidorMain {

    public static void main(String[] args) {
        try {
            // Cria o registro RMI na porta 8000
            Registry registry = LocateRegistry.createRegistry(9000);

            // Cria e registra o servidor de jogo
            JogoServidor servidor = new JogoServidor();
            registry.rebind("Jogo", servidor);

            System.out.println("Servidor iniciado! Aguardando jogadores...");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
