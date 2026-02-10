package org.diegopacco;

// 2. ALTA COHESION
class CalculadoraImpuestos {
    public double calcularIGV(double monto) {
        return monto * 0.18;
    }
}

class ValidadorPago {
    public boolean validarTarjeta(String numero) {
        return numero.length() == 16;
    }
}

class RepositorioVentas {
    public void guardarVenta(String cliente, double monto) {
        System.out.println("Venta guardada en BD");
    }
}

class ServicioEmail {
    public void enviarConfirmacion(String cliente) {
        System.out.println("Correo enviado a " + cliente);
    }
}

public class ServicioVenta {

    private CalculadoraImpuestos calc = new CalculadoraImpuestos();
    private RepositorioVentas repo = new RepositorioVentas();
    private ServicioEmail email = new ServicioEmail();
    private ValidadorPago validador = new ValidadorPago();

    public void vender(String cliente, double monto, String tarjeta) {

        if (!validador.validarTarjeta(tarjeta)) {
            throw new RuntimeException("Tarjeta inválida");
        }

        double total = monto + calc.calcularIGV(monto);

        repo.guardarVenta(cliente, total);
        email.enviarConfirmacion(cliente);
    }
    // EJECUCION PARA ALTA COHESION
    public static void main(String[] args) {
        ServicioVenta sv = new ServicioVenta();
        sv.vender("Diego", 300.0, "9557546520569586");
    }
}

