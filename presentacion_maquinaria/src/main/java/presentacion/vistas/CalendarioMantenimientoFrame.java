/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package presentacion.vistas;

import DTO_negocio.EquipoDTO;
import DTO_negocio.UnidadFisicaDTO;
import DTO_negocio.MantenimientoPreventivoDTO;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import presentacion.control.IProgramarMantenimientoPreventivo;
import DTO_negocio.OcupacionUnidadDTO;

/**
 *
 * @author alexg
 */
import javax.swing.*;
import javax.swing.border.LineBorder;

public class CalendarioMantenimientoFrame extends JFrame {

    private JPanel panelFondo;
    private JPanel panelCalendario;

    private JLabel lblEquipo;
    private JLabel lblUnidad;
    private JLabel lblHorasUso;
    private JLabel lblMes;

    private JLabel lblFechaSeleccionada;
    private JLabel lblEstado;
    private JLabel lblPeriodo;

    private JTextArea txtMotivo;

    private JButton btnAnterior;
    private JButton btnSiguiente;
    private JButton btnRegresar;

    private YearMonth mesActual;
    private LocalDate fechaSeleccionada;

    private List<MantenimientoPreventivoDTO> mantenimientos;

    private final Color COLOR_PROGRAMADO = new Color(191, 219, 254);

    private final Color COLOR_EN_CURSO = new Color(254, 215, 170);

    private final Color COLOR_FINALIZADO = new Color(209, 213, 219);

    private List<OcupacionUnidadDTO> ocupaciones;

    private final Color COLOR_OCUPADA = new Color(254, 202, 202);

    private final DateTimeFormatter formatoFecha = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private final IProgramarMantenimientoPreventivo programarMantenimiento;

    public CalendarioMantenimientoFrame(IProgramarMantenimientoPreventivo programarMantenimiento) {

        this.programarMantenimiento = programarMantenimiento;

        mantenimientos = new ArrayList<>();

        ocupaciones = new ArrayList<>();

        mesActual = YearMonth.now();

        fechaSeleccionada = LocalDate.now();

        inicializarComponentes();

        actualizarCalendario();

        mostrarDetalles(fechaSeleccionada);
    }

    private void inicializarComponentes() {

        setTitle("Calendario de mantenimientos");

        setSize(960, 740);

        setLocationRelativeTo(null);

        setResizable(false);

        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

        panelFondo = new JPanel();

        panelFondo.setLayout(null);

        panelFondo.setBackground(new Color(214, 214, 214));

        setContentPane(panelFondo);

        // Título
        JLabel lblTitulo = new JLabel("Calendario de mantenimientos");

        lblTitulo.setFont(new Font("Dialog", Font.BOLD, 28));

        lblTitulo.setBounds(45, 20, 850, 40);

        panelFondo.add(lblTitulo);

        // Información del equipo
        lblEquipo = new JLabel("Modelo de equipo:");

        lblEquipo.setFont(new Font("Dialog", Font.PLAIN, 16));

        lblEquipo.setBounds(45, 75, 850, 25);

        panelFondo.add(lblEquipo);

        lblUnidad = new JLabel("Unidad física:");

        lblUnidad.setFont(new Font("Dialog", Font.PLAIN, 16));

        lblUnidad.setBounds(45, 105, 400, 25);

        panelFondo.add(lblUnidad);

        lblHorasUso = new JLabel("Horas de uso acumuladas:");

        lblHorasUso.setFont(new Font("Dialog", Font.PLAIN, 16));

        lblHorasUso.setBounds(480, 105, 420, 25);

        panelFondo.add(lblHorasUso);

        // Panel de navegación
        JPanel panelNavegacion = new JPanel();

        panelNavegacion.setLayout(null);

        panelNavegacion.setBackground(Color.WHITE);

        panelNavegacion.setBounds(45, 145, 850, 50);

        panelFondo.add(panelNavegacion);

        btnAnterior = new JButton("<");

        btnAnterior.setBounds(15, 10, 50, 30);

        btnAnterior.addActionListener(e -> cambiarMes(-1));

        panelNavegacion.add(btnAnterior);

        lblMes = new JLabel("", SwingConstants.CENTER);

        lblMes.setFont(new Font("Dialog", Font.BOLD, 20));

        lblMes.setBounds(75, 5, 700, 40);

        panelNavegacion.add(lblMes);

        btnSiguiente = new JButton(">");

        btnSiguiente.setBounds(785, 10, 50, 30);

        btnSiguiente.addActionListener(e -> cambiarMes(1));

        panelNavegacion.add(btnSiguiente);

        panelCalendario = new JPanel();

        panelCalendario.setLayout(new GridLayout(7, 7, 4, 4));

        panelCalendario.setBackground(Color.WHITE);

        panelCalendario.setBounds(45, 195, 850, 280);

        panelFondo.add(panelCalendario);

        agregarLeyenda("Programado", COLOR_PROGRAMADO, 45);

        agregarLeyenda("En curso", COLOR_EN_CURSO, 215);

        agregarLeyenda("Finalizado", COLOR_FINALIZADO, 385);

        agregarLeyenda("Renta", COLOR_OCUPADA, 555);

        agregarLeyenda("Sin ocupación", Color.WHITE, 725);

        JPanel panelDetalles = new JPanel();

        panelDetalles.setLayout(null);

        panelDetalles.setBackground(new Color(238, 238, 238));

        panelDetalles.setBounds(45, 525, 850, 125);

        panelFondo.add(panelDetalles);

        JLabel lblDetalles = new JLabel("Detalles del periodo");

        lblDetalles.setFont(new Font("Dialog", Font.BOLD, 18));

        lblDetalles.setBounds(15, 5, 800, 25);

        panelDetalles.add(lblDetalles);

        lblFechaSeleccionada = new JLabel("Fecha seleccionada:");

        lblFechaSeleccionada.setBounds(15, 35, 400, 25);

        panelDetalles.add(lblFechaSeleccionada);

        lblEstado = new JLabel("Estado:");

        lblEstado.setBounds(430, 35, 400, 25);

        panelDetalles.add(lblEstado);

        lblPeriodo = new JLabel("Periodo:");

        lblPeriodo.setBounds(15, 60, 800, 25);

        panelDetalles.add(lblPeriodo);

        txtMotivo = new JTextArea();

        txtMotivo.setEditable(false);

        txtMotivo.setLineWrap(true);

        txtMotivo.setWrapStyleWord(true);

        txtMotivo.setFont(new Font("Dialog", Font.PLAIN, 13));

        JScrollPane scrollMotivo = new JScrollPane(txtMotivo);

        scrollMotivo.setBounds(15, 87, 820, 30);

        panelDetalles.add(scrollMotivo);

        btnRegresar = new JButton("Regresar");

        btnRegresar.setFont(new Font("Dialog", Font.BOLD, 15));

        btnRegresar.setBackground(new Color(255, 53, 53));

        btnRegresar.setForeground(Color.WHITE);

        btnRegresar.setBorderPainted(false);

        btnRegresar.setFocusPainted(false);

        btnRegresar.setOpaque(true);

        btnRegresar.setBounds(45, 660, 180, 35);

        panelFondo.add(btnRegresar);

        btnRegresar.addActionListener(e -> regresar());
    }

    private void regresar() {

        programarMantenimiento.regresarCalendarioMantenimiento();
    }

    private void agregarLeyenda(String texto, Color color, int posicionX) {

        JPanel cuadro = new JPanel();

        cuadro.setBackground(color);

        cuadro.setBorder(new LineBorder(Color.GRAY));

        cuadro.setBounds(posicionX, 490, 20, 20);

        panelFondo.add(cuadro);

        JLabel etiqueta = new JLabel(texto);

        etiqueta.setFont(new Font("Dialog", Font.PLAIN, 13));

        etiqueta.setBounds(posicionX + 28, 487, 140, 25);

        panelFondo.add(etiqueta);
    }

    public void cargarDatos(EquipoDTO equipo, UnidadFisicaDTO unidad, List<MantenimientoPreventivoDTO> mantenimientos) {

        lblEquipo.setText("Modelo de equipo: " + equipo.getMarca() + " " + equipo.getModelo());

        lblUnidad.setText("Unidad física: " + unidad.getNumeroEconomico());

        lblHorasUso.setText("Horas de uso acumuladas: " + (unidad.getHorasUso() == null ? "Sin registro" : unidad.getHorasUso() + " h"));

        this.mantenimientos = mantenimientos == null ? new ArrayList<>() : new ArrayList<>(mantenimientos);

        this.ocupaciones = unidad.getOcupaciones() == null ? new ArrayList<>() : new ArrayList<>(unidad.getOcupaciones());

        mesActual = YearMonth.now();

        fechaSeleccionada = LocalDate.now();

        actualizarCalendario();

        mostrarDetalles(fechaSeleccionada);
    }

    private void cambiarMes(int cantidad) {

        mesActual = mesActual.plusMonths(cantidad);

        fechaSeleccionada = mesActual.atDay(1);

        actualizarCalendario();

        mostrarDetalles(fechaSeleccionada);
    }

    private void actualizarCalendario() {

        panelCalendario.removeAll();

        DateTimeFormatter formatoMes = DateTimeFormatter.ofPattern("MMMM yyyy", Locale.forLanguageTag("es-MX"));

        String textoMes = mesActual.format(formatoMes);

        lblMes.setText(textoMes.substring(0, 1).toUpperCase() + textoMes.substring(1));

        String[] diasSemana = {"Lun", "Mar", "Mié", "Jue", "Vie", "Sáb", "Dom"};

        for (String dia : diasSemana) {

            JLabel etiqueta = new JLabel(dia, SwingConstants.CENTER);

            etiqueta.setFont(new Font("Dialog", Font.BOLD, 14));

            panelCalendario.add(etiqueta);
        }

        LocalDate primerDia = mesActual.atDay(1);

        int espaciosIniciales = primerDia.getDayOfWeek().getValue() - 1;

        int cantidadDias = mesActual.lengthOfMonth();

        for (int posicion = 0; posicion < 42; posicion++) {

            int dia = posicion - espaciosIniciales + 1;

            if (dia < 1 || dia > cantidadDias) {

                JPanel espacio = new JPanel();

                espacio.setBackground(Color.WHITE);

                panelCalendario.add(espacio);

            } else {

                LocalDate fecha = mesActual.atDay(dia);

                JButton botonDia = crearBotonDia(fecha);

                panelCalendario.add(botonDia);
            }
        }

        panelCalendario.revalidate();

        panelCalendario.repaint();
    }

    private JButton crearBotonDia(LocalDate fecha) {

        JButton boton = new JButton(String.valueOf(fecha.getDayOfMonth()));

        boton.setFont(new Font("Dialog", Font.BOLD, 14));

        boton.setFocusPainted(false);

        boton.setOpaque(true);

        boton.setContentAreaFilled(true);

        boton.setForeground(Color.BLACK);

        boton.setBackground(obtenerColorFecha(fecha));

        if (fecha.equals(fechaSeleccionada)) {

            boton.setBorder(new LineBorder(Color.BLACK, 2));

        } else {

            boton.setBorder(new LineBorder(Color.LIGHT_GRAY));
        }

        boton.addActionListener(e -> {

            fechaSeleccionada = fecha;

            mostrarDetalles(fecha);

            actualizarCalendario();
        });

        return boton;
    }

    private MantenimientoPreventivoDTO buscarMantenimiento(LocalDate fecha) {

        for (MantenimientoPreventivoDTO mantenimiento : mantenimientos) {

            if (mantenimiento.getFechaInicio() == null || mantenimiento.getFechaFin() == null) {

                continue;
            }

            if (!fecha.isBefore(mantenimiento.getFechaInicio()) && !fecha.isAfter(mantenimiento.getFechaFin())) {

                return mantenimiento;
            }
        }

        return null;
    }

    private OcupacionUnidadDTO buscarOcupacion(LocalDate fecha) {

        for (OcupacionUnidadDTO ocupacion : ocupaciones) {

            if (ocupacion.getFechaInicio() == null || ocupacion.getFechaFin() == null) {

                continue;
            }

            if (!fecha.isBefore(ocupacion.getFechaInicio()) && !fecha.isAfter(ocupacion.getFechaFin())) {

                return ocupacion;
            }
        }

        return null;
    }

    private Color obtenerColorFecha(LocalDate fecha) {

        MantenimientoPreventivoDTO mantenimiento
                = buscarMantenimiento(fecha);

        if (mantenimiento != null) {

            String estado = mantenimiento.getEstado();

            if ("Programado".equals(estado)) {

                return COLOR_PROGRAMADO;
            }

            if ("En curso".equals(estado)) {

                return COLOR_EN_CURSO;
            }

            if ("Finalizado".equals(estado)) {

                return COLOR_FINALIZADO;
            }
        }

        OcupacionUnidadDTO ocupacion = buscarOcupacion(fecha);

        if (ocupacion != null) {

            String motivo = ocupacion.getMotivoOcupacion();

            if ("Renta".equals(motivo)) {

                return COLOR_OCUPADA;
            }

            if ("Mantenimiento preventivo".equals(motivo)) {

                String estado = ocupacion.getEstadoOcupacion();

                if ("En curso".equals(estado)) {

                    return COLOR_EN_CURSO;
                }

                if ("Confirmada".equals(estado) || "Programado".equals(estado)) {

                    return COLOR_PROGRAMADO;
                }

                if ("Finalizado".equals(estado)) {

                    return COLOR_FINALIZADO;
                }
            }
        }

        return Color.WHITE;
    }

    private void mostrarDetalles(LocalDate fecha) {

        lblFechaSeleccionada.setText("Fecha seleccionada: " + fecha.format(formatoFecha));

        MantenimientoPreventivoDTO mantenimiento = buscarMantenimiento(fecha);

        if (mantenimiento != null) {

            lblEstado.setText("Estado: " + mantenimiento.getEstado());

            lblPeriodo.setText("Periodo: " + mantenimiento.getFechaInicio().format(formatoFecha) + " - " + mantenimiento.getFechaFin().format(formatoFecha));

            txtMotivo.setText("Motivo: " + mantenimiento.getMotivo());

            txtMotivo.setCaretPosition(0);

            return;
        }

        OcupacionUnidadDTO ocupacion = buscarOcupacion(fecha);

        if (ocupacion != null) {

            lblEstado.setText("Estado: " + ocupacion.getEstadoOcupacion());

            lblPeriodo.setText("Periodo: " + ocupacion.getFechaInicio().format(formatoFecha) + " - " + ocupacion.getFechaFin().format(formatoFecha));

            txtMotivo.setText("Motivo: " + ocupacion.getMotivoOcupacion());

            txtMotivo.setCaretPosition(0);

            return;
        }

        lblEstado.setText("Estado: Sin ocupación registrada");

        lblPeriodo.setText("Periodo: --");

        txtMotivo.setText("No existen ocupaciones ni mantenimientos registrados.");
    }
}
