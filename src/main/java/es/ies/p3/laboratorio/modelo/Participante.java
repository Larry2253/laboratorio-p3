package es.ies.p3.laboratorio.modelo;

public class Participante {
    private static final String NOMBRE_POR_DEFECTO = "Participante sin nombre";
    private final String nombre;

    public Participante(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            this.nombre = NOMBRE_POR_DEFECTO;
        } else {
            this.nombre = nombre.strip();
        }
    }

    public String nombre() {
        return nombre;
    }
}

