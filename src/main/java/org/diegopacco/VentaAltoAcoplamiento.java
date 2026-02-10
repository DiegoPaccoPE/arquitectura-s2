package org.diegopacco;

// 3.ALTO ACOPLAMIENTO
class MySQLRepositoryAltoAcoplamiento {
    public void save(String cliente, double monto) {
        System.out.println("Insertando en MySQL...");
    }
}

class GmailServiceAltoAcoplamiento {
    public void send(String cliente) {
        System.out.println("Enviando desde Gmail...");
    }
}

class VentaServiceAltoAcoplamiento {

    private MySQLRepositoryAltoAcoplamiento repo = new MySQLRepositoryAltoAcoplamiento();
    private GmailServiceAltoAcoplamiento email = new GmailServiceAltoAcoplamiento();

    public void procesarVenta(String cliente, double monto) {
        repo.save(cliente, monto);
        email.send(cliente);
    }
}

public class VentaAltoAcoplamiento {
    public static void main(String[] args) {
        VentaServiceAltoAcoplamiento svc = new VentaServiceAltoAcoplamiento();
        svc.procesarVenta("Diego", 300.0);
    }
}
