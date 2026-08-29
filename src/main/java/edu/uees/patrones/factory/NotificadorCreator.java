package edu.uees.patrones.factory;

public abstract class NotificadorCreator {

    // Este es el Factory Method puro que las subclases implementarán
    protected abstract Notificador crearNotificador();

    // Lógica común que utiliza el Factory Method
    public void notificar(String destino, String mensaje) {
        Notificador notificador = crearNotificador();
        notificador.enviar(destino, mensaje);
    }
}
