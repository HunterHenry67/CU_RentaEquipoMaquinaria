/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package presentacion.vistas;

import java.awt.Color;
import java.awt.Font;
import javax.swing.*;
import presentacion.control.IProgramarMantenimientoPreventivo;
import DTO_negocio.EquipoDTO;
import DTO_negocio.UnidadFisicaDTO;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

/**
 *
 * @author alexg
 */
public class ResumenMantenimientoFrame extends JFrame {

    private final IProgramarMantenimientoPreventivo programarMantenimiento;

    private JPanel panelFondo;
    private JPanel panelDatos;

    private JLabel lblTitulo;
    private JLabel lblDescripcion;

    private JLabel lblEquipo;
    private JLabel lblUnidad;
    private JLabel lblFechaInicio;
    private JLabel lblFechaFin;
    private JLabel lblDuracion;

    private JLabel lblDatoEquipo;
    private JLabel lblDatoUnidad;
    private JLabel lblDatoFechaInicio;
    private JLabel lblDatoFechaFin;
    private JLabel lblDatoDuracion;

    private JButton btnRegresar;
    private JButton btnAsignarMantenimiento;

    public ResumenMantenimientoFrame(
            IProgramarMantenimientoPreventivo programarMantenimiento) {

        this.programarMantenimiento = programarMantenimiento;

        initComponents();

        setLocationRelativeTo(null);
    }

    private void initComponents() {

        setTitle("Resumen del mantenimiento");
        setSize(960, 680);
        setResizable(false);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

        // Panel principal
        panelFondo = new JPanel();
        panelFondo.setBackground(new Color(217, 217, 217));
        panelFondo.setLayout(null);

        setContentPane(panelFondo);

        // Título
        lblTitulo = new JLabel("Resumen del Mantenimiento");
        lblTitulo.setFont(new Font("Dialog", Font.BOLD, 26));
        lblTitulo.setForeground(new Color(31, 41, 55));
        lblTitulo.setBounds(45, 30, 850, 40);

        panelFondo.add(lblTitulo);

        // Descripción
        lblDescripcion = new JLabel(
                "Revisa los detalles antes de asignar el mantenimiento.");

        lblDescripcion.setFont(new Font("Dialog", Font.PLAIN, 14));
        lblDescripcion.setForeground(new Color(100, 116, 139));
        lblDescripcion.setBounds(45, 75, 850, 30);

        panelFondo.add(lblDescripcion);

        // Panel de información del equipo
        panelDatos = new JPanel();
        panelDatos.setBackground(new Color(248, 249, 250));
        panelDatos.setLayout(null);
        panelDatos.setBounds(45, 130, 850, 130);

        panelFondo.add(panelDatos);

        // Modelo de la máquina
        lblEquipo = new JLabel("Modelo de la máquina");
        lblEquipo.setFont(new Font("Dialog", Font.PLAIN, 14));
        lblEquipo.setBounds(25, 20, 350, 25);

        panelDatos.add(lblEquipo);

        lblDatoEquipo = new JLabel("—");
        lblDatoEquipo.setFont(new Font("Dialog", Font.BOLD, 24));
        lblDatoEquipo.setBounds(25, 50, 380, 40);

        panelDatos.add(lblDatoEquipo);

        // Unidad física
        lblUnidad = new JLabel("Unidad Física");
        lblUnidad.setFont(new Font("Dialog", Font.PLAIN, 14));
        lblUnidad.setBounds(450, 20, 350, 25);

        panelDatos.add(lblUnidad);

        lblDatoUnidad = new JLabel("—");
        lblDatoUnidad.setFont(new Font("Dialog", Font.BOLD, 20));
        lblDatoUnidad.setBounds(450, 50, 350, 40);

        panelDatos.add(lblDatoUnidad);

        // Fecha de inicio
        lblFechaInicio = new JLabel("Fecha de inicio");
        lblFechaInicio.setFont(new Font("Dialog", Font.PLAIN, 14));
        lblFechaInicio.setBounds(65, 310, 230, 30);

        panelFondo.add(lblFechaInicio);

        lblDatoFechaInicio = new JLabel("—");
        lblDatoFechaInicio.setFont(
                new Font("Dialog", Font.BOLD, 20));

        lblDatoFechaInicio.setBounds(65, 345, 230, 35);

        panelFondo.add(lblDatoFechaInicio);

        // Fecha de fin
        lblFechaFin = new JLabel("Fecha de fin");
        lblFechaFin.setFont(new Font("Dialog", Font.PLAIN, 14));
        lblFechaFin.setBounds(350, 310, 230, 30);

        panelFondo.add(lblFechaFin);

        lblDatoFechaFin = new JLabel("—");
        lblDatoFechaFin.setFont(new Font("Dialog", Font.BOLD, 20));
        lblDatoFechaFin.setBounds(350, 345, 230, 35);

        panelFondo.add(lblDatoFechaFin);

        // Duración
        lblDuracion = new JLabel("Duración");
        lblDuracion.setFont(new Font("Dialog", Font.PLAIN, 14));
        lblDuracion.setBounds(650, 310, 180, 30);

        panelFondo.add(lblDuracion);

        lblDatoDuracion = new JLabel("—", SwingConstants.CENTER);
        lblDatoDuracion.setFont(new Font("Dialog", Font.BOLD, 16));
        lblDatoDuracion.setForeground(new Color(200, 30, 30));
        lblDatoDuracion.setBackground(new Color(255, 235, 235));
        lblDatoDuracion.setOpaque(true);
        lblDatoDuracion.setBounds(650, 345, 150, 40);

        panelFondo.add(lblDatoDuracion);

        // Botón Regresar
        btnRegresar = new JButton("Regresar");
        btnRegresar.setFont(new Font("Dialog", Font.BOLD, 14));
        btnRegresar.setBackground(new Color(44, 44, 44));
        btnRegresar.setForeground(Color.WHITE);
        btnRegresar.setBorderPainted(false);
        btnRegresar.setFocusPainted(false);
        btnRegresar.setOpaque(true);
        btnRegresar.setBounds(45, 550, 180, 45);

        panelFondo.add(btnRegresar);

        // Botón Asignar Mantenimiento
        btnAsignarMantenimiento = new JButton(
                "Asignar Mantenimiento");

        btnAsignarMantenimiento.setFont(
                new Font("Dialog", Font.BOLD, 14));

        btnAsignarMantenimiento.setBackground(
                new Color(255, 53, 53));

        btnAsignarMantenimiento.setForeground(Color.WHITE);
        btnAsignarMantenimiento.setBorderPainted(false);
        btnAsignarMantenimiento.setFocusPainted(false);
        btnAsignarMantenimiento.setOpaque(true);
        btnAsignarMantenimiento.setBounds(645, 550, 250, 45);

        panelFondo.add(btnAsignarMantenimiento);

        btnRegresar.addActionListener(e -> regresar());
        btnAsignarMantenimiento.addActionListener(e -> asignarMantenimiento());
    }

    private void regresar() {

        programarMantenimiento.regresarSeleccionPeriodo();
    }

    public void cargarDatos(EquipoDTO equipo, UnidadFisicaDTO unidad, LocalDate fechaInicio, LocalDate fechaFin) {

        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        long duracion = ChronoUnit.DAYS.between(fechaInicio, fechaFin);

        lblDatoEquipo.setText(equipo.getModelo());

        lblDatoUnidad.setText(unidad.getNumeroEconomico());

        lblDatoFechaInicio.setText(fechaInicio.format(formato));

        lblDatoFechaFin.setText(fechaFin.format(formato));

        lblDatoDuracion.setText(duracion + " días");
    }

    private void asignarMantenimiento() {

        programarMantenimiento.asignarMantenimiento();
    }
}
