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
import DTO_negocio.UnidadFisicaDTO;
import DTO_negocio.MantenimientoPreventivoDTO;
import java.time.format.DateTimeFormatter;

/**
 *
 * @author alexg
 */
public class SeleccionUnidadFrame extends JFrame {

    private final IProgramarMantenimientoPreventivo programarMantenimiento;

    private List<EquipoDTO> equipos;
    private List<UnidadFisicaDTO> unidades;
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
    private JButton btnVerCalendario;

    public SeleccionUnidadFrame(
            IProgramarMantenimientoPreventivo programarMantenimiento) {

        this.programarMantenimiento = programarMantenimiento;

        initComponents();
        configurarTabla();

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
        lblMantenimientoAnterior = new JLabel("Mantenimiento preventivo anterior", SwingConstants.CENTER);

        lblMantenimientoAnterior.setFont(
                new Font("Dialog", Font.PLAIN, 15));

        lblMantenimientoAnterior.setForeground(Color.BLACK);
        lblMantenimientoAnterior.setBounds(490, 90, 400, 75);

        panelFondo.add(lblMantenimientoAnterior);

        // Fechas del mantenimiento anterior
        lblFechasMantenimiento = new JLabel("Seleccione una unidad", SwingConstants.CENTER);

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

        tblUnidades.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()) {
                actualizarMantenimientoAnterior();
            }
        });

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
        cmbEquipos.addActionListener(e -> seleccionarEquipo());

        btnVerCalendario = new JButton("Ver calendario");

        btnVerCalendario.setFont(
                new Font("Dialog", Font.BOLD, 15));

        btnVerCalendario.setBackground(Color.WHITE);

        btnVerCalendario.setForeground(Color.BLACK);

        btnVerCalendario.setFocusPainted(false);

        btnVerCalendario.setOpaque(true);

        btnVerCalendario.setBounds(370, 550, 200, 45);

        btnVerCalendario.addActionListener(e -> abrirCalendario());

        panelFondo.add(btnVerCalendario);

    }
    
    private void abrirCalendario() {

    int indiceEquipo = cmbEquipos.getSelectedIndex();

    int fila = tblUnidades.getSelectedRow();

    Long idEquipo = null;

    Long idUnidad = null;

    if (equipos != null
            && indiceEquipo >= 0
            && indiceEquipo < equipos.size()) {

        idEquipo = equipos.get(indiceEquipo).getIdEquipo();
    }

    if (unidades != null && fila >= 0) {

        int indiceUnidad =
                tblUnidades.convertRowIndexToModel(fila);

        if (indiceUnidad < unidades.size()) {

            idUnidad = unidades.get(indiceUnidad).getIdUnidad();
        }
    }

    programarMantenimiento.abrirCalendarioMantenimiento(
            idEquipo, idUnidad);
}

    private void configurarTabla() {
        DefaultTableModel modelo = new DefaultTableModel(
                new String[]{"Unidad", "Estado", "Horas de uso"}, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tblUnidades.setModel(modelo);
    }

    private void regresar() {
        programarMantenimiento.abrirMenuPrincipal();
    }

    private void seleccionarUnidad() {

        int indiceEquipo = cmbEquipos.getSelectedIndex();
        int fila = tblUnidades.getSelectedRow();

        Long idEquipo = null;
        Long idUnidad = null;

        if (equipos != null && indiceEquipo >= 0 && indiceEquipo < equipos.size()) {

            idEquipo = equipos.get(indiceEquipo).getIdEquipo();
        }

        if (fila >= 0 && unidades != null) {

            int indice = tblUnidades.convertRowIndexToModel(fila);

            if (indice < unidades.size()) {
                idUnidad = unidades.get(indice).getIdUnidad();
            }
        }

        programarMantenimiento.confirmarSeleccionUnidad(idEquipo, idUnidad);
    }

    public void cargarEquipos(List<EquipoDTO> equipos) {

        this.equipos = null;

        cmbEquipos.removeAllItems();

        for (EquipoDTO equipo : equipos) {

            cmbEquipos.addItem(equipo.getMarca() + " " + equipo.getModelo());
        }

        cmbEquipos.setSelectedIndex(-1);

        this.equipos = equipos;

        cargarUnidades(java.util.Collections.emptyList());
    }

    private void seleccionarEquipo() {

        int indice = cmbEquipos.getSelectedIndex();

        if (equipos == null) {
            return;
        }

        Long idEquipo = null;

        if (indice >= 0 && indice < equipos.size()) {

            idEquipo = equipos.get(indice).getIdEquipo();
        }

        programarMantenimiento.seleccionarEquipo(idEquipo);
    }

    public void cargarUnidades(List<UnidadFisicaDTO> unidades) {

        tblUnidades.clearSelection();

        this.unidades = unidades;

        DefaultTableModel modelo = (DefaultTableModel) tblUnidades.getModel();

        modelo.setRowCount(0);

        for (UnidadFisicaDTO unidad : unidades) {

            modelo.addRow(new Object[]{unidad.getNumeroEconomico(), unidad.getEstadoUnidad(), unidad.getHorasUso() == null ? "Sin registro" : unidad.getHorasUso() + " h"});
        }
    }

    private void actualizarMantenimientoAnterior() {

        int fila = tblUnidades.getSelectedRow();
        int indiceEquipo = cmbEquipos.getSelectedIndex();

        if (fila < 0 || indiceEquipo < 0 || unidades == null || equipos == null || indiceEquipo >= equipos.size()) {

            lblMantenimientoAnterior.setText("Mantenimiento preventivo anterior");

            lblFechasMantenimiento.setText("Seleccione una unidad");

            return;
        }

        int indiceUnidad = tblUnidades.convertRowIndexToModel(fila);

        if (indiceUnidad >= unidades.size()) {
            return;
        }

        UnidadFisicaDTO unidad = unidades.get(indiceUnidad);
        EquipoDTO equipo = equipos.get(indiceEquipo);

        lblMantenimientoAnterior.setText("<html><center>Mantenimiento preventivo anterior<br>" + "de " + equipo.getModelo() + " (" + unidad.getNumeroEconomico() + "):" + "</center></html>");

        programarMantenimiento.seleccionarUnidad(unidad.getIdUnidad());
    }

    public void mostrarMantenimientoAnterior(MantenimientoPreventivoDTO mantenimiento) {

        if (mantenimiento == null) {

            lblFechasMantenimiento.setText("Sin mantenimiento anterior registrado");

        } else {

            DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");

            lblFechasMantenimiento.setText(mantenimiento.getFechaInicio().format(formato) + " - " + mantenimiento.getFechaFin().format(formato));
        }
    }

}
