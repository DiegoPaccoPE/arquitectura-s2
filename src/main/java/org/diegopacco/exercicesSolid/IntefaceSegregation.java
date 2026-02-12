package org.diegopacco.exercicesSolid;

interface Vehiculo {
    void arrancar();
    void detener();
}

interface Conducible {
    void conducir();
}

interface Volador {
    void volar();
}

interface Navegable {
    void navegar();
}
class Auto implements Vehiculo, Conducible {

    public void arrancar() {
        System.out.println("Auto arrancando");
    }

    public void detener() {
        System.out.println("Auto detenido");
    }

    public void conducir() {
        System.out.println("Auto conduciendo");
    }
}
class Avion implements Vehiculo, Volador {

    public void arrancar() {
        System.out.println("Avión arrancando");
    }

    public void detener() {
        System.out.println("Avión detenido");
    }

    public void volar() {
        System.out.println("Avión volando");
    }
}

class Lancha implements Vehiculo, Navegable {

    public void arrancar() {
        System.out.println("Lancha arrancando");
    }

    public void detener() {
        System.out.println("Lancha detenida");
    }

    public void navegar() {
        System.out.println("Lancha navegando");
    }
}
public class IntefaceSegregation {
}

