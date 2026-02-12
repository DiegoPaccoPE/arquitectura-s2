package org.diegopacco.exercicesSolid;

interface CanalNotificacion {
    void enviar(String mensaje);
}

class NotificacionEmail implements CanalNotificacion {
    public void enviar(String mensaje) {
        System.out.println("Enviando EMAIL: " + mensaje);
    }
}

class NotificacionSMS implements CanalNotificacion {
    public void enviar(String mensaje) {
        System.out.println("Enviando SMS: " + mensaje);
    }
}
class NotificacionWhatsApp implements CanalNotificacion {
    public void enviar(String mensaje) {
        System.out.println("Enviando WhatsApp: " + mensaje);
    }
}

class NotificacionPush implements CanalNotificacion {
    public void enviar(String mensaje) {
        System.out.println("Enviando PUSH: " + mensaje);
    }
}

public class OpenClosedPrinciple {
    public static void main(String[] args) {
        Notificador notificador = new Notificador();

        notificador.enviar(new NotificacionEmail(), "Hola");
        notificador.enviar(new NotificacionSMS(), "Hola");
        notificador.enviar(new NotificacionWhatsApp(), "Hola");
        notificador.enviar(new NotificacionPush(), "Hola");
    }
}

class Notificador {

    public void enviar(CanalNotificacion canal, String mensaje) {
        canal.enviar(mensaje);
    }
}
