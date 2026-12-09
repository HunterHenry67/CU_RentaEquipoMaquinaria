/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package presentacion.vistas;

import java.awt.Color;
import java.awt.Font;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import presentacion.control.IProgramarMantenimientoPreventivo;
import DTO_negocio.EquipoDTO;
import java.util.List;

/**
 *
 * @author alexg
 */
public class SeleccionUnidadFrame extends JFrame {

    private final IProgramarMantenimientoPreventivo programarMantenimiento;

    private List<EquipoDTO> equipos;

    private JPanel panelFondo;
    private JLabel lblTitulo;
    private JLabel lblModelo;
    private JLabel lblMantenimientoAnterior;
    private JLabel lblFechasMantenimiento;
    private JLabel lblSeleccionUnidad;

    private JComboBox<String> cmbEquipos;
    private JTable tblUnidades;
    private JScrollPane scrollUnidades;

    private JButton btnRegresar;
    private JButton btnSeleccionarUnidad;

    public SeleccionUnidadFrame(
            IProgramarMantenimientoPreventivo programarMantenimiento) {

        this.programarMantenimiento = programarMantenimiento;

        initComponents();
        cargarDatosPrueba();

        setLocationRelativeTo(null);
    }

    private void initComponents() {

        setTitle("Selector de unidades");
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
                "Selector de unidades", SwingConstants.CENTER);

        lblTitulo.setFont(new Font("Dialog", Font.BOLD, 24));
        lblTitulo.setForeground(Color.BLACK);
        lblTitulo.setBounds(40, 25, 880, 40);

        panelFondo.add(lblTitulo);

        // Selección del modelo
        lblModelo = new JLabel("Seleccione el modelo de la máquina");
        lblModelo.setFont(new Font("Dialog", Font.PLAIN, 15));
        lblModelo.setForeground(Color.BLACK);
        lblModelo.setBounds(45, 100, 350, 30);

        panelFondo.add(lblModelo);

        // ComboBox de equipos
        cmbEquipos = new JComboBox<>();
        cmbEquipos.setFont(new Font("Dialog", Font.PLAIN, 14));
        cmbEquipos.setBackground(Color.WHITE);
        cmbEquipos.setForeground(Color.BLACK);
        cmbEquipos.setBounds(45, 140, 280, 35);

        panelFondo.add(cmbEquipos);

        // Información del mantenimiento anterior
        lblMantenimientoAnterior = new JLabel(
                "<html><center>Mantenimiento preventivo anterior"
                + "<br>de la EXCAVADORA CAT 320 (M-001):"
                + "</center></html>",
                SwingConstants.CENTER);

        lblMantenimientoAnterior.setFont(
                new Font("Dialog", Font.PLAIN, 15));

        lblMantenimientoAnterior.setForeground(Color.BLACK);
        lblMantenimientoAnterior.setBounds(490, 90, 400, 75);

        panelFondo.add(lblMantenimientoAnterior);

        // Fechas del mantenimiento anterior
        lblFechasMantenimiento = new JLabel(
                "07/05/2026 - 20/05/2026",
                SwingConstants.CENTER);

        lblFechasMantenimiento.setFont(
                new Font("Dialog", Font.PLAIN, 15));

        lblFechasMantenimiento.setForeground(Color.BLACK);
        lblFechasMantenimiento.setBounds(490, 165, 400, 30);

        panelFondo.add(lblFechasMantenimiento);

        // Selección de unidad física
        lblSeleccionUnidad = new JLabel(
                "Seleccione la unidad física");

        lblSeleccionUnidad.setFont(
                new Font("Dialog", Font.PLAIN, 15));

        lblSeleccionUnidad.setForeground(Color.BLACK);
        lblSeleccionUnidad.setBounds(45, 235, 350, 30);

        panelFondo.add(lblSeleccionUnidad);

        // Tabla de unidades
        tblUnidades = new JTable();

        tblUnidades.setFont(new Font("Dialog", Font.PLAIN, 14));
        tblUnidades.setRowHeight(35);
        tblUnidades.setBackground(Color.WHITE);
        tblUnidades.setForeground(Color.BLACK);

        tblUnidades.setSelectionBackground(
                new Color(217, 234, 250));

        tblUnidades.setSelectionForeground(Color.BLACK);

        tblUnidades.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION);

        tblUnidades.getTableHeader().setReorderingAllowed(false);

        scrollUnidades = new JScrollPane(tblUnidades);
        scrollUnidades.setBounds(45, 275, 850, 180);

        panelFondo.add(scrollUnidades);

        // Botón Regresar
        btnRegresar = new JButton("Regresar");

        btnRegresar.setFont(new Font("Dialog", Font.BOLD, 14));
        btnRegresar.setBackground(new Color(44, 44, 44));
        btnRegresar.setForeground(Color.WHITE);
        btnRegresar.setBorderPainted(false);
        btnRegresar.setFocusPainted(false);
        btnRegresar.setOpaque(true);
        btnRegresar.setBounds(45, 550, 180, 45);

        btnRegresar.addActionListener(e -> regresar());

        panelFondo.add(btnRegresar);

        // Botón Seleccionar Unidad
        btnSeleccionarUnidad = new JButton("Seleccionar Unidad");

        btnSeleccionarUnidad.setFont(
                new Font("Dialog", Font.BOLD, 14));

        btnSeleccionarUnidad.setBackground(new Color(255, 53, 53));
        btnSeleccionarUnidad.setForeground(Color.WHITE);
        btnSeleccionarUnidad.setBorderPainted(false);
        btnSeleccionarUnidad.setFocusPainted(false);
        btnSeleccionarUnidad.setOpaque(true);
        btnSeleccionarUnidad.setBounds(695, 550, 200, 45);

        btnSeleccionarUnidad.addActionListener(
                e -> seleccionarUnidad());

        panelFondo.add(btnSeleccionarUnidad);
    }

    private void cargarDatosPrueba() {

        cmbEquipos.addItem("EXCAVADORA CAT 320");

        DefaultTableModel modelo = new DefaultTableModel(
                new Object[]{"Unidad", "Estado"}, 0) {

            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };

        modelo.addRow(new Object[]{"M-001", "Disponible"});
        modelo.addRow(new Object[]{"M-002", "Ocupada"});
        modelo.addRow(new Object[]{"M-003", "Mantenimiento"});

        tblUnidades.setModel(modelo);
        tblUnidades.setRowSelectionInterval(0, 0);
    }

    private void regresar() {
        programarMantenimiento.abrirMenuPrincipal();
    }

    private void seleccionarUnidad() {
        programarMantenimiento.abrirSeleccionPeriodo();
    }

    public void cargarEquipos(List<EquipoDTO> equipos) {

        this.equipos = equipos;

        cmbEquipos.removeAllItems();

        for (EquipoDTO equipo : equipos) {
            cmbEquipos.addItem(
                    equipo.getMarca() + " " + equipo.getModelo());
        }

        cmbEquipos.setSelectedIndex(-1);
    }
}
