package legacy;

/**
 * ADAPTEE — Sistema de facturación heredado (librería externa).
 * Su API es incompatible con la interfaz moderna del sistema actual.
 * No se puede modificar este código (código legado/heredado).
 */
public class LegacyBillingSystem {

    // Método con nombre incompatible: recibe datos como String/int, no como Cliente
    public void generarBoleta(String clienteId, int centavos) {
        System.out.println("[LegacyBillingSystem] Generando boleta para clienteId=" 
            + clienteId + " por " + centavos + " centavos.");
    }

    // Método con nombre incompatible: monto en String formateado, no en double
    public void emitirComprobanteXML(String montoStr) {
        System.out.println("[LegacyBillingSystem] Emitiendo comprobante XML por monto=" + montoStr);
    }

    // Método de estado con nombre incompatible
    public String obtenerEstadoUltimaEmision() {
        System.out.println("[LegacyBillingSystem] Consultando estado de última emisión...");
        return "OK_EMITIDO";
    }
}
