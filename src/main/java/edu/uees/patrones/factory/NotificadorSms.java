package edu.uees.patrones.factory;

public class NotificadorSms implements Notificador {
    @Override
    public void enviar(String destino, String mensaje) {
        System.out.println("[SMS] Teléfono: " + destino);
        System.out.println("[SMS] Mensaje: " + mensaje);
    }
}