package edu.uees.patrones.factory;

public class NotificadorTeams implements Notificador {
    @Override
    public void enviar(String destino, String mensaje) {
        System.out.println("[TEAMS] Canal: " + destino);
        System.out.println("[TEAMS] Mensaje: " + mensaje);
    }
}
