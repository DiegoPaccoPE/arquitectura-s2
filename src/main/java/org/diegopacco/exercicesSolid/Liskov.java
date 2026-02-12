package org.diegopacco.exercicesSolid;

class Ave {
    public void comer() {
        System.out.println("Comiendo...");
    }
}
interface AveVoladora {
    void volar();
}

class Paloma extends Ave implements AveVoladora {
    @Override
    public void volar() {
        System.out.println("Volando...");
    }
}

class Pinguino extends Ave {
    public void nadar() {
        System.out.println("Nadando...");
    }
}
public class Liskov {
    public static void hacerVolar(AveVoladora ave) {
        ave.volar();
    }
    public static void main(String[] args) {
        hacerVolar(new Paloma());
        //hacerVolar(new Pinguino());
    }
}
