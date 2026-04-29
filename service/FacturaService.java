package service;

import model.Cliente;

/**
 * TARGET — Interfaz moderna que el sistema de pedidos espera usar.
 * Define el contrato estándar para emitir facturas electrónicas.
 */
public interface FacturaService {

    /**
     * Emite una factura electrónica para el cliente con el monto indicado.
     */
    void emitirFactura(Cliente cliente, double monto);

    /**
     * Verifica si la última factura fue generada correctamente.
     * @return true si la emisión fue exitosa.
     */
    boolean verificarEstado();
}
