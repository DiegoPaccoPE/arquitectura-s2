package org.diegopacco;
// 4. BAJO ACOPLAMIENTO
interface VentaRepository {
    void save(String cliente, double monto);
}

class MySQLVentaRepository implements VentaRepository {
    public void save(String cliente, double monto) {
        System.out.println("Insertando en MySQL");
    }
}

class PostgresVentaRepository implements VentaRepository {
    public void save(String cliente, double monto) {
        System.out.println("Insertando en PostgreSQL");
    }
}

interface EmailService {
    void send(String cliente);
}

class GmailService implements EmailService {
    public void send(String cliente) {
        System.out.println("Correo con Gmail");
    }
}

class OutlookService implements EmailService {
    public void send(String cliente) {
        System.out.println("Correo con Outlook");
    }
}

class VentaService {

    private VentaRepository repo;
    private EmailService email;

    public VentaService(VentaRepository repo, EmailService email) {
        this.repo = repo;
        this.email = email;
    }

    public void procesarVenta(String cliente, double monto) {
        repo.save(cliente, monto);
        email.send(cliente);
    }
}

public class Venta {
    public static void main(String[] args) {
        VentaService svc = new VentaService(new MySQLVentaRepository(), new OutlookService());
        svc.procesarVenta("Diego", 300.0);
    }
}

