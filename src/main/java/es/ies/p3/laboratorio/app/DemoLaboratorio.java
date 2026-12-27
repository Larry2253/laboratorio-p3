package es.ies.p3.laboratorio.app;

import es.ies.p3.laboratorio.modelo.Participante;
import es.ies.p3.laboratorio.modelo.RecursoFormativo;
import es.ies.p3.laboratorio.modelo.Reserva;

public class DemoLaboratorio {
    public static void main(String[] args) {

        RecursoFormativo sala = new RecursoFormativo("R-01", "Sala P3", 2);
        Participante ada = new Participante("Ada");
        Participante linus = new Participante("Linus");
        Participante grace = new Participante("Grace");

        Reserva r1 = new Reserva(ada, sala);
        Reserva r2 = new Reserva(linus, sala);
        Reserva r3 = new Reserva(grace, sala);

        System.out.println("L1: Recurso capacidad 2; confirmar primera reserva");
        System.out.println("Antes: " + r1.resumen());
        boolean resL1 = r1.confirmar();
        System.out.println("Retorno: " + resL1 + " | ocupadas=" + sala.ocupadas()
                + " | disponibles=" + sala.plazasDisponibles());
        System.out.println("Después: " + r1.resumen());

        System.out.println("L2: Confirmar la misma reserva otra vez");
        boolean resL2 = r1.confirmar();
        System.out.println("Retorno: " + resL2 + " | ocupadas=" + sala.ocupadas()
                + " | disponibles=" + sala.plazasDisponibles());
        System.out.println("Después: " + r1.resumen());

        System.out.println("L3: Confirmar segunda reserva sobre el mismo recurso");
        boolean resL3 = r2.confirmar();
        System.out.println("Retorno: " + resL3 + " | ocupadas=" + sala.ocupadas()
                + " | disponibles=" + sala.plazasDisponibles());
        System.out.println("Después: " + r2.resumen());

        System.out.println("L4: Confirmar tercera reserva con recurso lleno");
        boolean resL4 = r3.confirmar();
        System.out.println("Retorno: " + resL4 + " | ocupadas=" + sala.ocupadas()
                + " | disponibles=" + sala.plazasDisponibles());
        System.out.println("Después: " + r3.resumen());

        System.out.println("L5: Crear recurso con capacidad 0");
        RecursoFormativo salaCero = new RecursoFormativo("R-02", "Sala mínima", 0);
        System.out.println("capacidad=" + salaCero.capacidad()
                + " | ocupadas=" + salaCero.ocupadas()
                + " | disponibles=" + salaCero.plazasDisponibles());
        System.out.println("Resumen: " + salaCero.resumen());

        System.out.println("L6: Nombres con espacios / en blanco");
        Participante pConEspacios = new Participante("   Ada Lovelace   ");
        Participante pBlanco = new Participante("   ");
        Participante pNull = new Participante(null);
        RecursoFormativo rBlanco = new RecursoFormativo("  ", "   ", 2);
        System.out.println("Participante con espacios: [" + pConEspacios.nombre() + "]");
        System.out.println("Participante en blanco:    [" + pBlanco.nombre() + "]");
        System.out.println("Participante null:         [" + pNull.nombre() + "]");
        System.out.println("Recurso con espacios/vacío: " + rBlanco.resumen());

        System.out.println("Extra: cantidades inválidas en reservar()");
        System.out.println("reservar(0)=" + salaCero.reservar(0)
                + " | reservar(-1)=" + salaCero.reservar(-1)
                + " | reservar(2)=" + salaCero.reservar(2)
                + " | ocupadas=" + salaCero.ocupadas());
    }
}