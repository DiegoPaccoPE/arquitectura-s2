package org.diegopacco;
// 1. BAJA COHESION
class SistemaVentasManager {

    public void procesarVenta(String cliente, double monto) {
        System.out.println("Procesando venta para: " + cliente);
        double igv = monto * 0.18;
        System.out.println("IGV: " + igv);
    }

    public void enviarCorreoConfirmacion(String cliente) {
        System.out.println("Enviando correo a: " + cliente);
    }

    public void generarReportePDF() {
        System.out.println("Generando PDF...");
    }

    public void guardarEnBaseDatos() {
        System.out.println("Guardando venta en BD...");
    }

    public void validarTarjeta(String numero) {
        System.out.println("Validando tarjeta...");
    }

    public void exportarExcel() {
        System.out.println("Exportando Excel...");
    }
}
