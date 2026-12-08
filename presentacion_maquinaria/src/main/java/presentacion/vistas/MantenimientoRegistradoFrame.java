package presentacion.vistas;

import presentacion.control.ControlRegistroMantenimiento;
import DTO_negocio.*;
import java.time.LocalDate;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public final class MantenimientoRegistradoFrame extends JFrame {
    public MantenimientoRegistradoFrame(ControlRegistroMantenimiento control) {
        this();
        conectar(control);
        Ventanas.cerrarCon(this, terminar);
    }

    private MantenimientoRegistradoFrame() {
        initComponents();
        getContentPane().setBackground(new java.awt.Color(217, 217, 217));
        getContentPane().setPreferredSize(new java.awt.Dimension(960, 680));
        pack();
        setLocationRelativeTo(null);
        Estilo.boton(terminar, false);
        Estilo.titulo(titulo);
        Estilo.unidad(unidad);
    }

    public void cargarMantenimiento(MantenimientoDTO mantenimiento) {
        var seleccionada = mantenimiento.getUnidad();
        unidad.setText("Unidad: " + seleccionada.getNumeroEconomico());
        Estilo.estado(estado, "Estado de la unidad: ", seleccionada.getEstadoUnidad());
        equipo.setText("Equipo: " + Estilo.nombreEquipo(seleccionada));
        registro.setText("Mantenimiento: " + mantenimiento.getTipoMantenimiento() + " · "
                + Estilo.FECHA.format(mantenimiento.getFechaRealizacion()));
        atendidos.setText("Daños atendidos: " + mantenimiento.getDanosAtendidos() + " de " + mantenimiento.getTotalDanos());
    }

    private void conectar(ControlRegistroMantenimiento control) {
        terminar.addActionListener(e -> control.terminar());
    }

    //GEN-BEGIN:initComponents
    private void initComponents() {
        titulo = new javax.swing.JLabel();
        titulo.setText("Mantenimiento Registrado");
        unidad = new javax.swing.JLabel();
        unidad.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        estado = new javax.swing.JLabel();
        equipo = new javax.swing.JLabel();
        registro = new javax.swing.JLabel();
        atendidos = new javax.swing.JLabel();
        terminar = new javax.swing.JButton();
        terminar.setText("Terminar");
        setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
        setTitle("Mantenimiento Registrado");
        setResizable(false);
        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup().addGap(36).addComponent(titulo, 510, 510, Short.MAX_VALUE).addGap(14).addComponent(unidad, 220, 220, 220).addGap(36))
                .addGroup(layout.createSequentialGroup().addGap(36).addComponent(estado, 740, 740, Short.MAX_VALUE).addGap(36))
                .addGroup(layout.createSequentialGroup().addGap(36).addComponent(equipo, 740, 740, Short.MAX_VALUE).addGap(36))
                .addGroup(layout.createSequentialGroup().addGap(36).addComponent(registro, 740, 740, Short.MAX_VALUE).addGap(36))
                .addGroup(layout.createSequentialGroup().addGap(36).addComponent(atendidos, 740, 740, Short.MAX_VALUE).addGap(36))
                .addGroup(layout.createSequentialGroup().addGap(36).addGap(0, 0, Short.MAX_VALUE).addGap(14).addComponent(terminar, 125, 125, 125).addGap(36)));
        layout.setVerticalGroup(layout.createSequentialGroup()
                .addGap(28)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER).addComponent(titulo, 42, 42, 42).addComponent(unidad, 25, 25, 25))
                .addGap(12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER).addComponent(estado, 22, 22, 22))
                .addGap(12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER).addComponent(equipo, 22, 22, 22))
                .addGap(12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER).addComponent(registro, 22, 22, 22))
                .addGap(12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER).addComponent(atendidos, 22, 22, 22))
                .addGap(12)
                .addGap(24, 24, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER).addComponent(terminar, 42, 42, 42))
                .addGap(12)
                .addGap(16));
        pack();
    }
    //GEN-END:initComponents

    //GEN-BEGIN:variables
    private javax.swing.JLabel titulo;
    private javax.swing.JLabel unidad;
    private javax.swing.JLabel estado;
    private javax.swing.JLabel equipo;
    private javax.swing.JLabel registro;
    private javax.swing.JLabel atendidos;
    private javax.swing.JButton terminar;
    //GEN-END:variables
}
