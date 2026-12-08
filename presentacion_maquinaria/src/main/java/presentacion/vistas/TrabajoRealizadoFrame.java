package presentacion.vistas;

import presentacion.control.ControlRegistroMantenimiento;
import DTO_negocio.*;
import java.time.LocalDate;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public final class TrabajoRealizadoFrame extends JFrame {
    public TrabajoRealizadoFrame(ControlRegistroMantenimiento control) {
        this();
        conectar(control);
        Ventanas.cerrarCon(this, cancelar);
    }

    private TrabajoRealizadoFrame() {
        initComponents();
        getContentPane().setBackground(new java.awt.Color(217, 217, 217));
        getContentPane().setPreferredSize(new java.awt.Dimension(960, 680));
        pack();
        setLocationRelativeTo(null);
        Estilo.boton(cancelar, true);
        Estilo.boton(guardar, false);
        Estilo.titulo(titulo);
        Estilo.unidad(unidad);
    }

    private List<DetalleDanioDTO> pendientes = List.of();

    public void cargarUnidad(String numeroEconomico) { unidad.setText("Unidad: " + numeroEconomico); }

    public void cargarDanos(List<DetalleDanioDTO> porAtender) {
        pendientes = List.copyOf(porAtender);
        dano.setModel(new DefaultComboBoxModel<>(pendientes.stream().map(DetalleDanioDTO::getDescripcion)
                .toArray(String[]::new)));
        trabajo.setText("");
        resultado.setSelectedIndex(0);
    }

    private void conectar(ControlRegistroMantenimiento control) {
        resultado.setModel(new DefaultComboBoxModel<>(new String[]{"Atendido", "Pendiente"}));
        lblDano.setLabelFor(dano);
        lblTrabajo.setLabelFor(trabajo);
        lblResultado.setLabelFor(resultado);
        trabajo.setLineWrap(true);
        trabajo.setWrapStyleWord(true);
        guardar.addActionListener(e -> {
            int fila = dano.getSelectedIndex();
            control.guardarTrabajo(fila < 0 ? null : pendientes.get(fila).getIdDano(),
                    trabajo.getText(), (String) resultado.getSelectedItem());
        });
        cancelar.addActionListener(e -> control.regresarARegistro());
    }

    //GEN-BEGIN:initComponents
    private void initComponents() {
        titulo = new javax.swing.JLabel();
        titulo.setText("Trabajo Realizado");
        unidad = new javax.swing.JLabel();
        unidad.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lblDano = new javax.swing.JLabel();
        lblDano.setText("Daño atendido");
        dano = new javax.swing.JComboBox<>();
        lblTrabajo = new javax.swing.JLabel();
        lblTrabajo.setText("Trabajo realizado");
        desplazarTexto = new javax.swing.JScrollPane();
        trabajo = new javax.swing.JTextArea();
        desplazarTexto.setViewportView(trabajo);
        lblResultado = new javax.swing.JLabel();
        lblResultado.setText("Resultado");
        resultado = new javax.swing.JComboBox<>();
        cancelar = new javax.swing.JButton();
        cancelar.setText("Cancelar");
        guardar = new javax.swing.JButton();
        guardar.setText("Guardar trabajo");
        setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
        setTitle("Trabajo Realizado");
        setResizable(false);
        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup().addGap(36).addComponent(titulo, 510, 510, Short.MAX_VALUE).addGap(14).addComponent(unidad, 220, 220, 220).addGap(36))
                .addGroup(layout.createSequentialGroup().addGap(36).addComponent(lblDano, 175, 175, 175).addGap(14).addComponent(dano, 420, 420, 420).addGap(36, 36, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(36).addComponent(lblTrabajo, 220, 220, 220).addGap(36, 36, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(36).addComponent(desplazarTexto, 740, 740, Short.MAX_VALUE).addGap(36))
                .addGroup(layout.createSequentialGroup().addGap(36).addComponent(lblResultado, 175, 175, 175).addGap(14).addComponent(resultado, 220, 220, 220).addGap(36, 36, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(36).addComponent(cancelar, 125, 125, 125).addGap(14).addGap(0, 0, Short.MAX_VALUE).addGap(14).addComponent(guardar, 172, 172, 172).addGap(36)));
        layout.setVerticalGroup(layout.createSequentialGroup()
                .addGap(28)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER).addComponent(titulo, 42, 42, 42).addComponent(unidad, 25, 25, 25))
                .addGap(12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER).addComponent(lblDano, 22, 22, 22).addComponent(dano, 36, 36, 36))
                .addGap(12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER).addComponent(lblTrabajo, 22, 22, 22))
                .addGap(12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER).addComponent(desplazarTexto, 155, 155, 155))
                .addGap(12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER).addComponent(lblResultado, 22, 22, 22).addComponent(resultado, 36, 36, 36))
                .addGap(12)
                .addGap(24, 24, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER).addComponent(cancelar, 42, 42, 42).addComponent(guardar, 42, 42, 42))
                .addGap(12)
                .addGap(16));
        pack();
    }
    //GEN-END:initComponents

    //GEN-BEGIN:variables
    private javax.swing.JLabel titulo;
    private javax.swing.JLabel unidad;
    private javax.swing.JLabel lblDano;
    private javax.swing.JComboBox<String> dano;
    private javax.swing.JLabel lblTrabajo;
    private javax.swing.JScrollPane desplazarTexto;
    private javax.swing.JTextArea trabajo;
    private javax.swing.JLabel lblResultado;
    private javax.swing.JComboBox<String> resultado;
    private javax.swing.JButton cancelar;
    private javax.swing.JButton guardar;
    //GEN-END:variables
}
