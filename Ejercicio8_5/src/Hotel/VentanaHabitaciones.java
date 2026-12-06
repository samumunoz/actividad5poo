package Hotel;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class VentanaHabitaciones extends JFrame implements ActionListener {
    private Container contenedor;
    private JLabel habitacion1, habitacion2, habitacion3, habitacion4, habitacion5;
    private JLabel habitacion6, habitacion7, habitacion8, habitacion9, habitacion10;
    private JLabel disponibleHab1, disponibleHab2, disponibleHab3, disponibleHab4, disponibleHab5;
    private JLabel disponibleHab6, disponibleHab7, disponibleHab8, disponibleHab9, disponibleHab10;
    private JLabel habitacionSeleccionada;
    private JSpinner campoHabitacionSeleccionada;
    private SpinnerNumberModel modeloSpinner;
    private JButton botonAceptar;
    private Hotel hotel;

    public VentanaHabitaciones(Hotel hotel) {
        this.hotel = hotel;
        inicio();
        setTitle("Habitaciones");
        setSize(760, 260);
        setLocationRelativeTo(null);
        setResizable(false);
    }

    private void inicio() {
        contenedor = getContentPane();
        contenedor.setLayout(null);
        Habitacion habitacion;

        habitacion1 = new JLabel("Habitación 1");
        habitacion1.setBounds(20, 30, 130, 23);
        disponibleHab1 = new JLabel("Disponible");
        disponibleHab1.setBounds(20, 50, 100, 23);
        habitacion = Hotel.listaHabitaciones.elementAt(0);
        if (!habitacion.getDisponible()) {
            disponibleHab1.setText("No disponible");
        }

        habitacion2 = new JLabel("Habitación 2");
        habitacion2.setBounds(160, 30, 130, 23);
        disponibleHab2 = new JLabel("Disponible");
        disponibleHab2.setBounds(160, 50, 100, 23);
        habitacion = Hotel.listaHabitaciones.elementAt(1);
        if (!habitacion.getDisponible()) {
            disponibleHab2.setText("No disponible");
        }

        habitacion3 = new JLabel("Habitación 3");
        habitacion3.setBounds(300, 30, 130, 23);
        disponibleHab3 = new JLabel("Disponible");
        disponibleHab3.setBounds(300, 50, 100, 23);
        habitacion = Hotel.listaHabitaciones.elementAt(2);
        if (!habitacion.getDisponible()) {
            disponibleHab3.setText("No disponible");
        }

        habitacion4 = new JLabel("Habitación 4");
        habitacion4.setBounds(440, 30, 130, 23);
        disponibleHab4 = new JLabel("Disponible");
        disponibleHab4.setBounds(440, 50, 100, 23);
        habitacion = Hotel.listaHabitaciones.elementAt(3);
        if (!habitacion.getDisponible()) {
            disponibleHab4.setText("No disponible");
        }

        habitacion5 = new JLabel("Habitación 5");
        habitacion5.setBounds(580, 30, 135, 23);
        disponibleHab5 = new JLabel("Disponible");
        disponibleHab5.setBounds(580, 50, 100, 23);
        habitacion = Hotel.listaHabitaciones.elementAt(4);
        if (!habitacion.getDisponible()) {
            disponibleHab5.setText("No disponible");
        }

        habitacion6 = new JLabel("Habitación 6");
        habitacion6.setBounds(20, 120, 130, 23);
        disponibleHab6 = new JLabel("Disponible");
        disponibleHab6.setBounds(20, 140, 100, 23);
        habitacion = Hotel.listaHabitaciones.elementAt(5);
        if (!habitacion.getDisponible()) {
            disponibleHab6.setText("No disponible");
        }

        habitacion7 = new JLabel("Habitación 7");
        habitacion7.setBounds(160, 120, 130, 23);
        disponibleHab7 = new JLabel("Disponible");
        disponibleHab7.setBounds(160, 140, 100, 23);
        habitacion = Hotel.listaHabitaciones.elementAt(6);
        if (!habitacion.getDisponible()) {
            disponibleHab7.setText("No disponible");
        }

        habitacion8 = new JLabel("Habitación 8");
        habitacion8.setBounds(300, 120, 130, 23);
        disponibleHab8 = new JLabel("Disponible");
        disponibleHab8.setBounds(300, 140, 100, 23);
        habitacion = Hotel.listaHabitaciones.elementAt(7);
        if (!habitacion.getDisponible()) {
            disponibleHab8.setText("No disponible");
        }

        habitacion9 = new JLabel("Habitación 9");
        habitacion9.setBounds(440, 120, 130, 23);
        disponibleHab9 = new JLabel("Disponible");
        disponibleHab9.setBounds(440, 140, 100, 23);
        habitacion = Hotel.listaHabitaciones.elementAt(8);
        if (!habitacion.getDisponible()) {
            disponibleHab9.setText("No disponible");
        }

        habitacion10 = new JLabel("Habitación 10");
        habitacion10.setBounds(580, 120, 135, 23);
        disponibleHab10 = new JLabel("Disponible");
        disponibleHab10.setBounds(580, 140, 100, 23);
        habitacion = Hotel.listaHabitaciones.elementAt(9);
        if (!habitacion.getDisponible()) {
            disponibleHab10.setText("No disponible");
        }

        habitacionSeleccionada = new JLabel("Habitación a reservar:");
        habitacionSeleccionada.setBounds(250, 180, 135, 23);
        campoHabitacionSeleccionada = new JSpinner();
        modeloSpinner = new SpinnerNumberModel();
        modeloSpinner.setMinimum(1);
        modeloSpinner.setMaximum(10);
        modeloSpinner.setValue(1);
        campoHabitacionSeleccionada.setModel(modeloSpinner);
        campoHabitacionSeleccionada.setBounds(380, 180, 40, 23);

        botonAceptar = new JButton("Aceptar");
        botonAceptar.setBounds(500, 180, 100, 23);
        botonAceptar.addActionListener(this);

        contenedor.add(habitacion1);
        contenedor.add(disponibleHab1);
        contenedor.add(habitacion2);
        contenedor.add(disponibleHab2);
        contenedor.add(habitacion3);
        contenedor.add(disponibleHab3);
        contenedor.add(habitacion4);
        contenedor.add(disponibleHab4);
        contenedor.add(habitacion5);
        contenedor.add(disponibleHab5);
        contenedor.add(habitacion6);
        contenedor.add(disponibleHab6);
        contenedor.add(habitacion7);
        contenedor.add(disponibleHab7);
        contenedor.add(habitacion8);
        contenedor.add(disponibleHab8);
        contenedor.add(habitacion9);
        contenedor.add(disponibleHab9);
        contenedor.add(habitacion10);
        contenedor.add(disponibleHab10);
        contenedor.add(habitacionSeleccionada);
        contenedor.add(campoHabitacionSeleccionada);
        contenedor.add(botonAceptar);
    }

    @Override
    public void actionPerformed(ActionEvent evento) {
        if (evento.getSource() == botonAceptar) {
            int habitacion = (int) campoHabitacionSeleccionada.getValue();
            if (!hotel.buscarHabitacionOcupada(habitacion)) {
                VentanaIngreso ventanaIngreso = new VentanaIngreso(hotel, habitacion);
                setVisible(false);
                ventanaIngreso.setVisible(true);
            } else {
                JOptionPane.showMessageDialog(this, "La habitación está ocupada", "Mensaje",
                        JOptionPane.INFORMATION_MESSAGE, null);
            }
        }
    }
}
