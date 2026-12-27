package es.ies.p3.laboratorio.modelo;

public class RecursoFormativo {
    private static final String CODIGO_POR_DEFECTO = "SIN-CODIGO";
    private static final String NOMBRE_POR_DEFECTO = "Recurso sin nombre";
    private static final int CAPACIDAD_MINIMA = 1;

    private final String codigo;
    private final String nombre;
    private final int capacidad;
    private int ocupadas;

    public RecursoFormativo(String codigo, String nombre, int capacidad) {
        if (codigo == null || codigo.isBlank()) {
            this.codigo = CODIGO_POR_DEFECTO;
        } else {
            this.codigo = codigo.strip();
        }

        if (nombre == null || nombre.isBlank()) {
            this.nombre = NOMBRE_POR_DEFECTO;
        } else {
            this.nombre = nombre.strip();
        }

        if (capacidad < CAPACIDAD_MINIMA) {
            this.capacidad = CAPACIDAD_MINIMA;
        } else {
            this.capacidad = capacidad;
        }
        this.ocupadas = 0;
    }

    public boolean reservar(int cantidad) {
        if (cantidad <= 0 || cantidad > plazasDisponibles()) {
            return false;
        }
        ocupadas += cantidad;
        return true;
    }

    public int capacidad() {
        return capacidad;
    }

    public int ocupadas() {
        return ocupadas;
    }

    public int plazasDisponibles() {
        return capacidad - ocupadas;
    }

    public String resumen() {
        return codigo + " | " + nombre + " | " + plazasDisponibles() + " disponibles";
    }
}