package Hotel;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.*;

public class Hotel {
    public static Vector<Habitacion> listaHabitaciones;

    public Hotel() {
        listaHabitaciones = new Vector<Habitacion>();
        Habitacion habitacion1 = new Habitacion(1, true, 120000);
        Habitacion habitacion2 = new Habitacion(2, true, 120000);
        Habitacion habitacion3 = new Habitacion(3, true, 120000);
        Habitacion habitacion4 = new Habitacion(4, true, 120000);
        Habitacion habitacion5 = new Habitacion(5, true, 120000);
        Habitacion habitacion6 = new Habitacion(6, true, 160000);
        Habitacion habitacion7 = new Habitacion(7, true, 160000);
        Habitacion habitacion8 = new Habitacion(8, true, 160000);
        Habitacion habitacion9 = new Habitacion(9, true, 160000);
        Habitacion habitacion10 = new Habitacion(10, true, 160000);

        listaHabitaciones.add(habitacion1);
        listaHabitaciones.add(habitacion2);
        listaHabitaciones.add(habitacion3);
        listaHabitaciones.add(habitacion4);
        listaHabitaciones.add(habitacion5);
        listaHabitaciones.add(habitacion6);
        listaHabitaciones.add(habitacion7);
        listaHabitaciones.add(habitacion8);
        listaHabitaciones.add(habitacion9);
        listaHabitaciones.add(habitacion10);
    }

    public String buscarFechaIngresoHabitacion(int numero) {
        for (int i = 0; i < listaHabitaciones.size(); i++) {
            Habitacion habitacion = listaHabitaciones.elementAt(i);
            if (habitacion.getNumeroHabitacion() == numero) {
                Date fecha = habitacion.getHuesped().getFechaIngreso();
                DateFormat formatoFecha = new SimpleDateFormat("yyyy/MM/dd");
                return formatoFecha.format(fecha);
            }
        }
        return "";
    }

    public boolean buscarHabitacionOcupada(int numero) {
        for (int i = 0; i < listaHabitaciones.size(); i++) {
            Habitacion habitacion = listaHabitaciones.elementAt(i);
            if (habitacion.getNumeroHabitacion() == numero && !habitacion.getDisponible()) {
                return true;
            }
        }
        return false;
    }
}
