package edu.uees.patrones.builder;

import java.time.LocalDateTime;

public class Reserva {
    private final String estudiante;
    private final String docente;
    private final LocalDateTime fechaHora;
    private final Modalidad modalidad;
    private final String motivo;
    private final String observacion;
    private final Prioridad prioridad;
    private final boolean recordatorio;
    private final String enlace;
    private final int duracionMinutos; // Atributo del Reto 2

    // Constructor (restringido para que se use el Builder)[cite: 4]
    Reserva(String estudiante, String docente, LocalDateTime fechaHora, Modalidad modalidad,
            String motivo, String observacion, Prioridad prioridad, boolean recordatorio,
            String enlace, int duracionMinutos) {
        this.estudiante = estudiante;
        this.docente = docente;
        this.fechaHora = fechaHora;
        this.modalidad = modalidad;
        this.motivo = motivo;
        this.observacion = observacion;
        this.prioridad = prioridad;
        this.recordatorio = recordatorio;
        this.enlace = enlace;
        this.duracionMinutos = duracionMinutos;
    }

    // Getters para leer los datos[cite: 4]
    public String getEstudiante() { return estudiante; }
    public String getDocente() { return docente; }
    public LocalDateTime getFechaHora() { return fechaHora; }
    public Modalidad getModalidad() { return modalidad; }
    public String getMotivo() { return motivo; }
    public String getObservacion() { return observacion; }
    public Prioridad getPrioridad() { return prioridad; }
    public boolean isRecordatorio() { return recordatorio; }
    public String getEnlace() { return enlace; }
    public int getDuracionMinutos() { return duracionMinutos; }

    @Override
    public String toString() {
        return "===== RESERVA =====\n" +
                "Estudiante: " + estudiante + "\n" +
                "Docente: " + docente + "\n" +
                "Fecha: " + fechaHora + "\n" +
                "Modalidad: " + modalidad + "\n" +
                "Duración: " + duracionMinutos + " min\n" +
                "Motivo: " + motivo + "\n" +
                "Observación: " + observacion + "\n" +
                "Prioridad: " + prioridad + "\n" +
                "Recordatorio: " + recordatorio + "\n" +
                "Enlace: " + enlace + "\n" +
                "===================";
    }
}
