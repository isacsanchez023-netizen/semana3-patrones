package edu.uees.patrones;

import edu.uees.patrones.factory.EmailCreator;
import edu.uees.patrones.factory.NotificadorCreator;
import edu.uees.patrones.factory.PushCreator;
import edu.uees.patrones.factory.SmsCreator;
import edu.uees.patrones.factory.TeamsCreator;
import edu.uees.patrones.builder.Modalidad;
import edu.uees.patrones.builder.Prioridad;
import edu.uees.patrones.builder.Reserva;
import edu.uees.patrones.builder.ReservaBuilder;

import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {
        ejecutarFactoryMethod();
        ejecutarBuilder();
    }

    private static void ejecutarFactoryMethod() {
        System.out.println("\n============================");
        System.out.println("FACTORY METHOD");
        System.out.println("============================\n");

        NotificadorCreator email = new EmailCreator();
        email.notificar("estudiante@uees.edu.ec", "Su tutoría ha sido confirmada");
        System.out.println();

        NotificadorCreator push = new PushCreator();
        push.notificar("usuario-001", "Tiene una tutoría en 30 minutos");
        System.out.println();

        NotificadorCreator sms = new SmsCreator();
        sms.notificar("+593999999999", "Tutoría confirmada");
        System.out.println();

        // Variante adicional obligatoria[cite: 1]
        NotificadorCreator teams = new TeamsCreator();
        teams.notificar("Canal-Tutorias", "Nueva sesión programada");
    }

    private static void ejecutarBuilder() {
        System.out.println("\n============================");
        System.out.println("BUILDER");
        System.out.println("============================");

        // Configuración 1: Reserva completa con todos los datos opcionales
        Reserva reserva1 = new ReservaBuilder("Ana Torres", "Carlos Pérez", LocalDateTime.of(2026, 8, 28, 18, 0))
                .modalidad(Modalidad.VIRTUAL)
                .motivo("Revisión del proyecto")
                .observacion("Analizar diagrama UML")
                .prioridad(Prioridad.ALTA)
                .recordatorio(true)
                .enlace("https://meet.example/tutoria")
                .duracionMinutos(45)
                .build();
        System.out.println(reserva1);
        System.out.println();

        // Configuración 2: Reserva simple usando solo los campos obligatorios (aplica valores por defecto)[cite: 1]
        Reserva reserva2 = new ReservaBuilder("Luis Gómez", "Dra. María Silva", LocalDateTime.of(2026, 8, 29, 10, 0))
                .build();
        System.out.println(reserva2);
    }
}