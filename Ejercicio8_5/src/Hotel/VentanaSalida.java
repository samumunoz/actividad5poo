package Hotel;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.*;

public class VentanaSalida extends JFrame implements ActionListener {
    private Container contenedor;
    private JLabel habitacion;
    private JLabel fechaIngreso, fechaSalida, cantidadDias;
    private JTextField campoFechaSalida;
    private JLabel totalPago;
    private JButton calcular, registrarSalida;
    private Hotel hotel;
    private int numeroHabitacion;
    private int posicionHabitacion;
    private Habitacion habitacionOcupada;

    public VentanaSalida(Hotel hotel, int numero) {
        this.hotel = hotel;
        this.numeroHabitacion = numero;
        inicio();
        setTitle("Salida huéspedes");
        setSize(260, 260);
        setLocationRelativeTo(null);
        setResizable(false);
    }

    private void inicio() {
        contenedor = getContentPane();
        contenedor.setLayout(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.fill = GridBagConstraints.HORIZONTAL;
        c.insets = new Insets(3, 3, 3, 3);

        habitacion = new JLabel("Habitación: " + numeroHabitacion);
        c.gridx = 0;
        c.gridy = 0;
        contenedor.add(habitacion, c);

        String fecha = hotel.buscarFechaIngresoHabitacion(numeroHabitacion);
        fechaIngreso = new JLabel("Fecha de ingreso: " + fecha);
        c.gridx = 0;
        c.gridy = 1;
        contenedor.add(fechaIngreso, c);

        fechaSalida = new JLabel("Fecha de salida (aaaa-mm-dd): ");
        c.gridx = 0;
        c.gridy = 2;
        contenedor.add(fechaSalida, c);

        campoFechaSalida = new JTextField();
        c.gridx = 0;
        c.gridy = 3;
        contenedor.add(campoFechaSalida, c);

        calcular = new JButton("Calcular");
        c.gridx = 0;
        c.gridy = 4;
        contenedor.add(calcular, c);
        calcular.addActionListener(this);

        cantidadDias = new JLabel("Cantidad de días: ");
        c.gridx = 0;
        c.gridy = 5;
        contenedor.add(cantidadDias, c);

        totalPago = new JLabel("Total: $");
        c.gridx = 0;
        c.gridy = 6;
        contenedor.add(totalPago, c);

        registrarSalida = new JButton("Registrar salida");
        c.gridx = 0;
        c.gridy = 7;
        contenedor.add(registrarSalida, c);
        registrarSalida.setEnabled(false);
        registrarSalida.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent evento) {
        if (evento.getSource() == calcular) {
            String fechaS = campoFechaSalida.getText();
            String fechaI = hotel.buscarFechaIngresoHabitacion(numeroHabitacion);
            for (int i = 0; i < Hotel.listaHabitaciones.size(); i++) {
                habitacionOcupada = Hotel.listaHabitaciones.elementAt(i);
                if (habitacionOcupada.getNumeroHabitacion() == this.numeroHabitacion) {
                    try {
                        posicionHabitacion = i;
                        SimpleDateFormat formatoFecha = new SimpleDateFormat("yyyy-MM-dd");
                        Date fecha2 = formatoFecha.parse(fechaS);
                        habitacionOcupada.getHuesped().setFechaSalida(fecha2);
                        Date fecha1 = habitacionOcupada.getHuesped().getFechaIngreso();

                        if (fecha1.compareTo(fecha2) < 0) {
                            int cantidad = habitacionOcupada.getHuesped().obtenerDiasAlojamiento();
                            cantidadDias.setText("Cantidad de días: " + cantidad);
                            double valor = cantidad * habitacionOcupada.getPrecioDia();
                            totalPago.setText("Total: $" + valor);
                            registrarSalida.setEnabled(true);
                        } else {
                            JOptionPane.showMessageDialog(this, "La fecha de salida es menor que la de ingreso",
                                    "Mensaje", JOptionPane.ERROR_MESSAGE);
                        }
                    } catch (ParseException e) {
                        JOptionPane.showMessageDialog(this, "La fecha no está en el formato solicitado",
                                "Mensaje", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        }
        if (evento.getSource() == registrarSalida) {
            habitacionOcupada.setHuesped(null);
            habitacionOcupada.setDisponible(true);
            Hotel.listaHabitaciones.set(posicionHabitacion, habitacionOcupada);
            JOptionPane.showMessageDialog(this, "Se ha registrado la salida del huésped", "Mensaje",
                    JOptionPane.INFORMATION_MESSAGE, null);
            setVisible(false);
        }
    }
}
