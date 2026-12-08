package presentacion.vistas;

import presentacion.control.ControlRegistroMantenimiento;
import DTO_negocio.*;
import java.time.LocalDate;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public final class CondicionOperativaFrame extends JFrame {
    public CondicionOperativaFrame(ControlRegistroMantenimiento control) {
        this();
        conectar(control);
        Ventanas.cerrarCon(this, regresar);
    }

    private CondicionOperativaFrame() {
        initComponents();
        getContentPane().setBackground(new java.awt.Color(217, 217, 217));
        getContentPane().setPreferredSize(new java.awt.Dimension(960, 680));
        pack();
        setLocationRelativeTo(null);
        Estilo.boton(regresar, true);
        Estilo.boton(registrar, false);
        Estilo.titulo(titulo);
        Estilo.unidad(unidad);
    }

    private Long idUnidad;

    public void cargarCondicion(CondicionOperativaDTO condicion) {
        var seleccionada = condicion.getUnidad();
        if (!java.util.Objects.equals(idUnidad, seleccionada.getIdUnidad())) {
            observaciones.setText("");
            estado.setSelectedIndex(0);
        }
        idUnidad = seleccionada.getIdUnidad();
        unidad.setText("Unidad: " + seleccionada.getNumeroEconomico());
        equipo.setText("Equipo: " + Estilo.nombreEquipo(seleccionada));
        Estilo.estado(estadoActual, "Estado actual: ", seleccionada.getEstadoUnidad());
        atendidos.setText("Daños atendidos: " + condicion.getDanosAtendidos() + " de " + condicion.getTotalDanos());
    }

    public void limpiarCaptura() { idUnidad = null; }

    private void conectar(ControlRegistroMantenimiento control) {
        estado.setModel(new DefaultComboBoxModel<>(new String[]{"Disponible", "En mantenimiento", "Fuera de servicio"}));
        lblEstado.setLabelFor(estado);
        lblObservaciones.setLabelFor(observaciones);
        observaciones.setLineWrap(true);
        observaciones.setWrapStyleWord(true);
        registrar.addActionListener(e -> control.registrarMantenimiento((String) estado.getSelectedItem(),
                observaciones.getText()));
        regresar.addActionListener(e -> control.regresarARegistro());
    }

    //GEN-BEGIN:initComponents
    private void initComponents() {
        titulo = new javax.swing.JLabel();
        titulo.setText("Condición Operativa");
        unidad = new javax.swing.JLabel();
        unidad.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        equipo = new javax.swing.JLabel();
        estadoActual = new javax.swing.JLabel();
        atendidos = new javax.swing.JLabel();
        lblEstado = new javax.swing.JLabel();
        lblEstado.setText("Nuevo estado");
        estado = new javax.swing.JComboBox<>();
        lblObservaciones = new javax.swing.JLabel();
        lblObservaciones.setText("Observaciones");
        desplazarTexto = new javax.swing.JScrollPane();
        observaciones = new javax.swing.JTextArea();
        desplazarTexto.setViewportView(observaciones);
        regresar = new javax.swing.JButton();
        regresar.setText("Regresar");
        registrar = new javax.swing.JButton();
        registrar.setText("Registrar mantenimiento");
        setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
        setTitle("Condición Operativa");
        setResizable(false);
        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup().addGap(36).addComponent(titulo, 510, 510, Short.MAX_VALUE).addGap(14).addComponent(unidad, 220, 220, 220).addGap(36))
                .addGroup(layout.createSequentialGroup().addGap(36).addComponent(equipo, 740, 740, Short.MAX_VALUE).addGap(36))
                .addGroup(layout.createSequentialGroup().addGap(36).addComponent(estadoActual, 740, 740, Short.MAX_VALUE).addGap(36))
                .addGroup(layout.createSequentialGroup().addGap(36).addComponent(atendidos, 740, 740, Short.MAX_VALUE).addGap(36))
                .addGroup(layout.createSequentialGroup().addGap(36).addComponent(lblEstado, 175, 175, 175).addGap(14).addComponent(estado, 230, 230, 230).addGap(36, 36, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(36).addComponent(lblObservaciones, 220, 220, 220).addGap(36, 36, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(36).addComponent(desplazarTexto, 740, 740, Short.MAX_VALUE).addGap(36))
                .addGroup(layout.createSequentialGroup().addGap(36).addComponent(regresar, 125, 125, 125).addGap(14).addGap(0, 0, Short.MAX_VALUE).addGap(14).addComponent(registrar, 236, 236, 236).addGap(36)));
        layout.setVerticalGroup(layout.createSequentialGroup()
                .addGap(28)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER).addComponent(titulo, 42, 42, 42).addComponent(unidad, 25, 25, 25))
                .addGap(12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER).addComponent(equipo, 22, 22, 22))
                .addGap(12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER).addComponent(estadoActual, 22, 22, 22))
                .addGap(12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER).addComponent(atendidos, 22, 22, 22))
                .addGap(12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER).addComponent(lblEstado, 22, 22, 22).addComponent(estado, 36, 36, 36))
                .addGap(12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER).addComponent(lblObservaciones, 22, 22, 22))
                .addGap(12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER).addComponent(desplazarTexto, 125, 125, 125))
                .addGap(12)
                .addGap(24, 24, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER).addComponent(regresar, 42, 42, 42).addComponent(registrar, 42, 42, 42))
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
    private javax.swing.JLabel atendidos;
    private javax.swing.JLabel lblEstado;
    private javax.swing.JComboBox<String> estado;
    private javax.swing.JLabel lblObservaciones;
    private javax.swing.JScrollPane desplazarTexto;
    private javax.swing.JTextArea observaciones;
    private javax.swing.JButton regresar;
    private javax.swing.JButton registrar;
    //GEN-END:variables
}
