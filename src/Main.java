import service.ClientComumService;
import service.ClienteVIPService;

public class Main {
    public static void main(String[] args) {


        ClienteVIPService clienteVIPService = new ClienteVIPService();

        clienteVIPService.cadastrarCliente("Ana Silva", "ana@email.com");
        clienteVIPService.buscarClientePorEmail("ana@email.com");
        clienteVIPService.aplicarDescontoVIP("ana@email.com", 15.0);
        clienteVIPService.enviarNotificacao("ana@email.com", "Chegou ai");


        System.out.println(clienteVIPService);

        System.out.println("");
        System.out.println("");
        ClientComumService clientComumService = new ClientComumService();
        clientComumService.cadastrarCliente("Leandro", "leandrinho@gmail.com");
        clientComumService.buscarClientePorEmail("leandrinho@gmail.com");

    }
}