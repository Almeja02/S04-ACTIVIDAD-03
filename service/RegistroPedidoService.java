package service;

import model.Cliente;
import model.Pedido;

/**
 * CLIENT — Servicio de registro de pedidos.
 * Usa la interfaz FacturaService (Target) sin conocer el sistema legado.
 * Historia de Usuario 1 y 2.
 */
public class RegistroPedidoService {

    // Depende de la abstracción (Target), no de la implementación concreta (Adaptee)
    private final FacturaService facturaService;

    public RegistroPedidoService(FacturaService facturaService) {
        this.facturaService = facturaService;
    }

    /**
     * Registra un pedido: lo valida y emite la factura electrónica automáticamente.
     * Historia de Usuario 1: generación automática al finalizar el registro.
     */
    public void registrarPedido(Pedido pedido) {
        System.out.println("\n=== Iniciando registro del pedido #" + pedido.getId() + " ===");

        // Validar pedido antes de facturar
        pedido.validar();

        if (!pedido.isValidado()) {
            System.out.println("ERROR: El pedido no pudo ser validado. No se emitirá factura.");
            return;
        }

        // Emitir factura a través del Adapter (sin conocer LegacyBillingSystem)
        Cliente cliente = pedido.getCliente();
        double monto    = pedido.getMonto();
        facturaService.emitirFactura(cliente, monto);

        // Historia de Usuario 2: confirmación del estado
        confirmarEstadoFactura(cliente, monto);
    }

    /**
     * Verifica y muestra el resultado de la generación de la factura.
     * Historia de Usuario 2.
     */
    private void confirmarEstadoFactura(Cliente cliente, double monto) {
        System.out.println("\n--- Verificando estado de la factura ---");
        boolean exitoso = facturaService.verificarEstado();

        if (exitoso) {
            System.out.println("✔ Factura generada exitosamente.");
            System.out.println("  Cliente : " + cliente.getNombre());
            System.out.printf ("  Monto   : S/. %.2f%n", monto);
        } else {
            System.out.println("✘ ERROR: La factura no pudo generarse correctamente.");
            System.out.println("  Revise el sistema de facturación y vuelva a intentarlo.");
        }
    }
}
