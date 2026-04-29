package adapter;

import legacy.LegacyBillingSystem;
import model.Cliente;
import service.FacturaService;

/**
 * ADAPTER — Adapta LegacyBillingSystem (Adaptee) a la interfaz FacturaService (Target).
 *
 * Traduce las llamadas modernas del sistema actual a las llamadas
 * incompatibles del sistema heredado, sin modificar ninguno de los dos.
 *
 * Relación con SOLID:
 *  - Open/Closed: se extiende el sistema sin modificar código existente.
 *  - Dependency Inversion: el cliente depende de FacturaService (abstracción), no del legado.
 *  - Single Responsibility: el Adapter solo se encarga de la conversión de interfaces.
 */
public class BillingAdapter implements FacturaService {

    // Referencia al Adaptee (sistema legado)
    private final LegacyBillingSystem legacyBillingSystem;

    public BillingAdapter(LegacyBillingSystem legacyBillingSystem) {
        this.legacyBillingSystem = legacyBillingSystem;
    }

    /**
     * Traduce emitirFactura(Cliente, double) → llamadas incompatibles del sistema legado.
     *
     * Conversiones necesarias:
     *   - Cliente → clienteId (String: DNI del cliente)
     *   - double monto (soles) → int centavos  (monto * 100)
     *   - double monto → String formateado      ("S/. XXX.XX")
     */
    @Override
    public void emitirFactura(Cliente cliente, double monto) {
        System.out.println("[BillingAdapter] Adaptando llamada moderna → API legada...");

        // Conversión 1: Cliente → clienteId (String)
        String clienteId = cliente.getDni();

        // Conversión 2: double → int centavos
        int centavos = (int) (monto * 100);

        // Conversión 3: double → String formateado
        String montoStr = String.format("S/. %.2f", monto);

        // Delega al sistema legado usando su API incompatible
        legacyBillingSystem.generarBoleta(clienteId, centavos);
        legacyBillingSystem.emitirComprobanteXML(montoStr);
    }

    /**
     * Traduce verificarEstado() → obtenerEstadoUltimaEmision() del sistema legado.
     */
    @Override
    public boolean verificarEstado() {
        System.out.println("[BillingAdapter] Consultando estado a través del sistema legado...");
        String estadoLegado = legacyBillingSystem.obtenerEstadoUltimaEmision();
        // El legado devuelve "OK_EMITIDO"; el sistema moderno espera un boolean
        return "OK_EMITIDO".equals(estadoLegado);
    }
}
