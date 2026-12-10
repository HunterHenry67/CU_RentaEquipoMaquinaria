/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package presentacion.vistas;

import java.awt.Color;
import java.awt.Font;
import javax.swing.*;
import com.github.lgooddatepicker.components.DatePicker;
import presentacion.control.IProgramarMantenimientoPreventivo;
import DTO_negocio.EquipoDTO;
import DTO_negocio.UnidadFisicaDTO;
import java.time.LocalDate;

/**
 *
 * @author alexg
 */
public class SeleccionPeriodoFrame extends JFrame {

    private final IProgramarMantenimientoPreventivo programarMantenimiento;

    private JPanel panelFondo;

    private JLabel lblTitulo;
    private JLabel lblEquipo;
    private JLabel lblUnidad;
    private JLabel lblFechaInicio;
    private JLabel lblFechaFin;
    private JLabel lblMotivo;

    private DatePicker dtpFechaInicio;
    private DatePicker dtpFechaFin;

    private JTextArea txtMotivo;
    private JScrollPane scrollMotivo;

    private JButton btnRegresar;
    private JButton btnContinuar;

    public SeleccionPeriodoFrame(
            IProgramarMantenimientoPreventivo programarMantenimiento) {

        this.programarMantenimiento = programarMantenimiento;

        initComponents();

        setLocationRelativeTo(null);
    }

    private void initComponents() {

        setTitle("Selección del periodo de mantenimiento");
        setSize(960, 680);
        setResizable(false);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

        // Panel principal
        panelFondo = new JPanel();
        panelFondo.setBackground(new Color(217, 217, 217));
        panelFondo.setLayout(null);

        setContentPane(panelFondo);

        // Título
        lblTitulo = new JLabel(
                "Selección del periodo de mantenimiento",
                SwingConstants.CENTER);

        lblTitulo.setFont(new Font("Dialog", Font.BOLD, 24));
        lblTitulo.setForeground(Color.BLACK);
        lblTitulo.setBounds(40, 25, 880, 40);

        panelFondo.add(lblTitulo);

        // Modelo del equipo
        lblEquipo = new JLabel("Modelo de equipo: —");

        lblEquipo.setFont(new Font("Dialog", Font.PLAIN, 15));
        lblEquipo.setForeground(Color.BLACK);
        lblEquipo.setBounds(45, 100, 850, 30);

        panelFondo.add(lblEquipo);

        // Unidad seleccionada
        lblUnidad = new JLabel("Unidad física: —");

        lblUnidad.setFont(new Font("Dialog", Font.PLAIN, 15));
        lblUnidad.setForeground(Color.BLACK);
        lblUnidad.setBounds(45, 135, 850, 30);

        panelFondo.add(lblUnidad);

        // Fecha de inicio
        lblFechaInicio = new JLabel("Fecha de inicio");

        lblFechaInicio.setFont(
                new Font("Dialog", Font.PLAIN, 15));

        lblFechaInicio.setForeground(Color.BLACK);
        lblFechaInicio.setBounds(45, 200, 350, 30);

        panelFondo.add(lblFechaInicio);

        dtpFechaInicio = new DatePicker();
        dtpFechaInicio.setBounds(45, 240, 300, 35);

        panelFondo.add(dtpFechaInicio);

        // Fecha de finalización
        lblFechaFin = new JLabel("Fecha de finalización");

        lblFechaFin.setFont(
                new Font("Dialog", Font.PLAIN, 15));

        lblFechaFin.setForeground(Color.BLACK);
        lblFechaFin.setBounds(490, 200, 350, 30);

        panelFondo.add(lblFechaFin);

        dtpFechaFin = new DatePicker();
        dtpFechaFin.setBounds(490, 240, 300, 35);

        panelFondo.add(dtpFechaFin);

        // Motivo del mantenimiento
        lblMotivo = new JLabel(
                "Motivo del mantenimiento preventivo");

        lblMotivo.setFont(new Font("Dialog", Font.PLAIN, 15));
        lblMotivo.setForeground(Color.BLACK);
        lblMotivo.setBounds(45, 310, 850, 30);

        panelFondo.add(lblMotivo);

        txtMotivo = new JTextArea();

        txtMotivo.setFont(new Font("Dialog", Font.PLAIN, 14));
        txtMotivo.setLineWrap(true);
        txtMotivo.setWrapStyleWord(true);
        txtMotivo.setBackground(Color.WHITE);
        txtMotivo.setForeground(Color.BLACK);

        scrollMotivo = new JScrollPane(txtMotivo);
        scrollMotivo.setBounds(45, 350, 850, 130);

        panelFondo.add(scrollMotivo);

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

        // Botón Continuar
        btnContinuar = new JButton("Continuar");

        btnContinuar.setFont(new Font("Dialog", Font.BOLD, 14));
        btnContinuar.setBackground(new Color(255, 53, 53));
        btnContinuar.setForeground(Color.WHITE);
        btnContinuar.setBorderPainted(false);
        btnContinuar.setFocusPainted(false);
        btnContinuar.setOpaque(true);
        btnContinuar.setBounds(695, 550, 200, 45);

        panelFondo.add(btnContinuar);

        btnRegresar.addActionListener(e -> regresar());

        btnContinuar.addActionListener(e -> continuar());

    }

    private void continuar() {

        LocalDate fechaInicio = dtpFechaInicio.getDate();
        LocalDate fechaFin = dtpFechaFin.getDate();

        String motivo = txtMotivo.getText();

        programarMantenimiento.seleccionarPeriodo(fechaInicio, fechaFin, motivo);
    }

    private void regresar() {

        programarMantenimiento.regresarSeleccionUnidad();
    }

    public void cargarDatos(EquipoDTO equipo, UnidadFisicaDTO unidad) {

        lblEquipo.setText("Modelo de equipo: " + equipo.getModelo());

        lblUnidad.setText("Unidad física: " + unidad.getNumeroEconomico());

        dtpFechaInicio.clear();
        dtpFechaFin.clear();

        txtMotivo.setText("");
    }
}
