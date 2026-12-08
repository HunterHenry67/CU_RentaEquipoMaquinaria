package presentacion.vistas;

import com.github.lgooddatepicker.components.DatePickerSettings;
import presentacion.control.ControlRegistroMantenimiento;
import DTO_negocio.*;
import java.time.LocalDate;
import java.util.List;
import java.util.Locale;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public final class RegistroMantenimientoFrame extends JFrame {
    public RegistroMantenimientoFrame(ControlRegistroMantenimiento control) {
        this();
        conectar(control);
        Ventanas.cerrarCon(this, regresar);
    }

    private RegistroMantenimientoFrame() {
        initComponents();
        getContentPane().setBackground(new java.awt.Color(217, 217, 217));
        getContentPane().setPreferredSize(new java.awt.Dimension(960, 680));
        pack();
        setLocationRelativeTo(null);
        Estilo.boton(regresar, true);
        Estilo.botonSecundario(registrar);
        Estilo.boton(avanzar, false);
        Estilo.titulo(titulo);
        Estilo.unidad(unidad);
        desplazarTabla.setColumnHeaderView(tablaDanos.getTableHeader());
        // calendario en español con la fecha como dd/mm/aaaa; la fecha solo se elige en el calendario (escrita a
        // mano, "10/12/202" se tomaba como el año 202)
        DatePickerSettings ajustes = new DatePickerSettings(Locale.forLanguageTag("es-MX"));
        ajustes.setFormatForDatesCommonEra("dd/MM/yyyy");
        ajustes.setAllowKeyboardEditing(false);
        fecha.setSettings(ajustes);
        limitarHastaHoy();
    }

    // el calendario no deja elegir días después de hoy
    private void limitarHastaHoy() {
        fecha.getSettings().setDateRangeLimits(null, LocalDate.now());
    }

    private List<DetalleDanioDTO> danos = List.of();
    private Long idUnidad;

    private void conectar(ControlRegistroMantenimiento control) {
        tipo.setModel(new DefaultComboBoxModel<>(new String[]{"Correctivo", "Preventivo"}));
        lblTipo.setLabelFor(tipo);
        lblFecha.setLabelFor(fecha);
        registrar.addActionListener(e -> control.registrarTrabajo((String) tipo.getSelectedItem(), fechaCapturada()));
        avanzar.addActionListener(e -> control.continuar((String) tipo.getSelectedItem(), fechaCapturada()));
        regresar.addActionListener(e -> control.regresarABusqueda());
    }

    private LocalDate fechaCapturada() {
        return fecha.getDate();
    }

    public void cargarUnidad(ResultadoSeleccionDTO resultado) {
        var seleccionada = resultado.getUnidad();
        limitarHastaHoy();
        if (!java.util.Objects.equals(idUnidad, seleccionada.getIdUnidad())) {
            tipo.setSelectedItem("Correctivo");
            fecha.clear();
        }
        idUnidad = seleccionada.getIdUnidad();
        unidad.setText("Unidad: " + seleccionada.getNumeroEconomico());
        equipo.setText("Equipo: " + Estilo.nombreEquipo(seleccionada));
        Estilo.estado(estadoActual, "Estado actual: ", seleccionada.getEstadoUnidad());
        danos = List.copyOf(resultado.getDanos());
        actualizarTabla();
    }

    public void marcarAtendido(TrabajoMantenimientoDTO trabajo) {
        danos = danos.stream().map(d -> d.getIdDano().equals(trabajo.getIdDano())
                ? new DetalleDanioDTO(d.getIdDano(), d.getDescripcion(), d.getGravedad(),
                        "Atendido".equals(trabajo.getResultado())) : d).toList();
        actualizarTabla();
    }

    private void actualizarTabla() {
        var modelo = Estilo.modelo("Daño reportado", "Gravedad", "Atendido");
        for (var dano : danos) {
            modelo.addRow(new Object[]{dano.getDescripcion(), dano.getGravedad(), dano.getAtendido() ? "Sí" : "No"});
        }
        tablaDanos.setModel(modelo);
        Estilo.tabla(tablaDanos, 2);
        tablaDanos.getColumnModel().getColumn(0).setPreferredWidth(460);
        registrar.setEnabled(danos.stream().anyMatch(d -> !d.getAtendido()));
    }

    //GEN-BEGIN:initComponents
    private void initComponents() {
        titulo = new javax.swing.JLabel();
        titulo.setText("Registro de Mantenimiento");
        unidad = new javax.swing.JLabel();
        unidad.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        equipo = new javax.swing.JLabel();
        estadoActual = new javax.swing.JLabel();
        lblTipo = new javax.swing.JLabel();
        lblTipo.setText("Tipo de mantenimiento");
        tipo = new javax.swing.JComboBox<>();
        lblFecha = new javax.swing.JLabel();
        lblFecha.setText("Fecha de realización");
        fecha = new com.github.lgooddatepicker.components.DatePicker();
        lblDanos = new javax.swing.JLabel();
        lblDanos.setText("DAÑOS REPORTADOS");
        desplazarTabla = new javax.swing.JScrollPane();
        tablaDanos = new javax.swing.JTable();
        desplazarTabla.setViewportView(tablaDanos);
        regresar = new javax.swing.JButton();
        regresar.setText("Regresar");
        registrar = new javax.swing.JButton();
        registrar.setText("Registrar trabajo");
        avanzar = new javax.swing.JButton();
        avanzar.setText("Continuar");
        setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
        setTitle("Registro de Mantenimiento");
        setResizable(false);
        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup().addGap(36).addComponent(titulo, 510, 510, Short.MAX_VALUE).addGap(14).addComponent(unidad, 220, 220, 220).addGap(36))
                .addGroup(layout.createSequentialGroup().addGap(36).addComponent(equipo, 740, 740, Short.MAX_VALUE).addGap(36))
                .addGroup(layout.createSequentialGroup().addGap(36).addComponent(estadoActual, 740, 740, Short.MAX_VALUE).addGap(36))
                .addGroup(layout.createSequentialGroup().addGap(36).addComponent(lblTipo, 187, 187, 187).addGap(14).addComponent(tipo, 178, 178, 178).addGap(14).addComponent(lblFecha, 162, 162, 162).addGap(14).addComponent(fecha, 190, 190, 190).addGap(36, 36, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(36).addComponent(lblDanos, 220, 220, 220).addGap(36, 36, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(36).addComponent(desplazarTabla, 740, 740, Short.MAX_VALUE).addGap(36))
                .addGroup(layout.createSequentialGroup().addGap(36).addComponent(regresar, 125, 125, 125).addGap(14).addGap(0, 0, Short.MAX_VALUE).addGap(14).addComponent(registrar, 176, 176, 176).addGap(14).addComponent(avanzar, 135, 135, 135).addGap(36)));
        layout.setVerticalGroup(layout.createSequentialGroup()
                .addGap(28)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER).addComponent(titulo, 42, 42, 42).addComponent(unidad, 25, 25, 25))
                .addGap(12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER).addComponent(equipo, 22, 22, 22))
                .addGap(12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER).addComponent(estadoActual, 22, 22, 22))
                .addGap(12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER).addComponent(lblTipo, 22, 22, 22).addComponent(tipo, 36, 36, 36).addComponent(lblFecha, 22, 22, 22).addComponent(fecha, 36, 36, 36))
                .addGap(12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER).addComponent(lblDanos, 22, 22, 22))
                .addGap(12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER).addComponent(desplazarTabla, 260, 260, 260))
                .addGap(12)
                .addGap(24, 24, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER).addComponent(regresar, 42, 42, 42).addComponent(registrar, 42, 42, 42).addComponent(avanzar, 42, 42, 42))
                .addGap(12)
                .addGap(16));
        pack();
    }
    //GEN-END:initComponents

    //GEN-BEGIN:variables
    private javax.swing.JLabel titulo;
    private javax.swing.JLabel unidad;
    private javax.swing.JLabel equipo;
    private javax.swing.JLabel estadoActual;
    private javax.swing.JLabel lblTipo;
    private javax.swing.JComboBox<String> tipo;
    private javax.swing.JLabel lblFecha;
    private com.github.lgooddatepicker.components.DatePicker fecha;
    private javax.swing.JLabel lblDanos;
    private javax.swing.JScrollPane desplazarTabla;
    private javax.swing.JTable tablaDanos;
    private javax.swing.JButton regresar;
    private javax.swing.JButton registrar;
    private javax.swing.JButton avanzar;
    //GEN-END:variables
}
