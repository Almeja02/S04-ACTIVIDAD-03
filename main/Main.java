package main;

import adapter.BillingAdapter;
import legacy.LegacyBillingSystem;
import model.Cliente;
import model.Pedido;
import service.FacturaService;
import service.RegistroPedidoService;

/**
 * Punto de entrada de la aplicación.
 * Demuestra el patrón Adapter conectando el sistema moderno con el legado.
 */
public class Main {

    public static void main(String[] args) {

        // --- Construcción del grafo de objetos (wiring) ---

        // 1. Adaptee: sistema heredado (no se modifica)
        LegacyBillingSystem legacySystem = new LegacyBillingSystem();

        // 2. Adapter: adapta el Adaptee a la interfaz Target (FacturaService)
        FacturaService facturaService = new BillingAdapter(legacySystem);

        // 3. Client: usa solo la interfaz moderna, nunca LegacyBillingSystem directamente
        RegistroPedidoService registroService = new RegistroPedidoService(facturaService);

        // --- Caso 1: pedido válido ---
        Cliente cliente1 = new Cliente("María López", "12345678");
        Pedido pedido1   = new Pedido(1001, cliente1, 350.00);
        registroService.registrarPedido(pedido1);

        System.out.println();

        // --- Caso 2: otro pedido ---
        Cliente cliente2 = new Cliente("Juan Quispe", "87654321");
        Pedido pedido2   = new Pedido(1002, cliente2, 1200.50);
        registroService.registrarPedido(pedido2);
    }
}
