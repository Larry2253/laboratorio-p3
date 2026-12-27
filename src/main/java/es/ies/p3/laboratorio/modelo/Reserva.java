package es.ies.p3.laboratorio.modelo;

public class Reserva {
    private final Participante participante;
    private final RecursoFormativo recurso;
    private boolean confirmada;

    public Reserva(Participante participante, RecursoFormativo recurso) {
        if (participante == null) {
            throw new IllegalArgumentException("El participante no puede ser null.");
        }
        if (recurso == null) {
            throw new IllegalArgumentException("El recurso no puede ser null.");
        }
        this.participante = participante;
        this.recurso = recurso;
        this.confirmada = false;
    }

    public boolean confirmar() {
        if (confirmada) {
            return false;
        }
        if (recurso.reservar(1)) {
            confirmada = true;
            return true;
        }
        return false;
    }

    public boolean estaConfirmada() {
        return confirmada;
    }

    public String resumen() {
        return participante.nombre() + " | " + recurso.resumen() + " | "
                + (confirmada ? "confirmada" : "pendiente");
    }
}
