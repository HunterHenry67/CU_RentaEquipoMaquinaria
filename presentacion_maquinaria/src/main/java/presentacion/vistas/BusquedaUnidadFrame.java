package presentacion.vistas;

import presentacion.control.ControlRegistroMantenimiento;
import DTO_negocio.*;
import java.time.LocalDate;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public final class BusquedaUnidadFrame extends JFrame {
    public BusquedaUnidadFrame(ControlRegistroMantenimiento control) {
        this();
        conectar(control);
        Ventanas.cerrarCon(this, regresar);
    }

    private BusquedaUnidadFrame() {
        initComponents();
        getContentPane().setBackground(new java.awt.Color(217, 217, 217));
        getContentPane().setPreferredSize(new java.awt.Dimension(960, 680));
        pack();
        setLocationRelativeTo(null);
        Estilo.boton(regresar, true);
        Estilo.boton(seleccionar, false);
        Estilo.titulo(titulo);
        desplazarTabla.setColumnHeaderView(tablaUnidades.getTableHeader());
    }

    private List<UnidadFisicaDTO> unidades = List.of();
    private int seleccion = -1;

    private ControlRegistroMantenimiento control;

    public void mostrar() {
        setVisible(true);
        if (control != null) {
            control.buscarUnidades(estado(), nombreEquipo());
        }
    }

    public String estado() {
        return estadoUnidad.getSelectedIndex() <= 0 ? "" : (String) estadoUnidad.getSelectedItem();
    }

    public String nombreEquipo() { return equipo.getText(); }

    private void conectar(ControlRegistroMantenimiento control) {
        this.control = control;
        estadoUnidad.setModel(new DefaultComboBoxModel<>(new String[]{
            "Todos", "Fuera de servicio", "En mantenimiento", "Ocupada", "Disponible"}));
        equipo.setText("CAT 320");
        lblEstado.setLabelFor(estadoUnidad);
        lblBuscar.setLabelFor(equipo);
        estadoUnidad.addActionListener(e -> control.buscarUnidades(estado(), nombreEquipo()));
        equipo.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            @Override public void insertUpdate(javax.swing.event.DocumentEvent e) { actualizar(); }
            @Override public void removeUpdate(javax.swing.event.DocumentEvent e) { actualizar(); }
            @Override public void changedUpdate(javax.swing.event.DocumentEvent e) { actualizar(); }
            private void actualizar() { control.buscarUnidades(estado(), nombreEquipo()); }
        });
        seleccionar.addActionListener(e -> {
            if (tablaUnidades.isEditing()) tablaUnidades.getCellEditor().stopCellEditing();
            control.seleccionarUnidad(seleccion < 0 ? null : unidades.get(seleccion).getIdUnidad());
        });
        regresar.addActionListener(e -> control.terminar());
    }

    public void mostrarUnidades(List<UnidadFisicaDTO> unidades) {
        this.unidades = List.copyOf(unidades);
        seleccion = -1;
        tablaUnidades.setModel(new javax.swing.table.AbstractTableModel() {
            private final String[] columnas = {"Unidad", "Equipo", "Estado", "Elegir"};
            @Override public String getColumnName(int col) { return columnas[col]; }
            @Override public int getColumnCount() { return columnas.length; }
            @Override public int getRowCount() { return BusquedaUnidadFrame.this.unidades.size(); }
            @Override public Class<?> getColumnClass(int col) { return col == 3 ? Boolean.class : String.class; }
            @Override public boolean isCellEditable(int fila, int col) { return col == 3; }

            @Override
            public Object getValueAt(int fila, int col) {
                var unidad = BusquedaUnidadFrame.this.unidades.get(fila);
                return switch (col) {
                    case 0 -> unidad.getNumeroEconomico();
                    case 1 -> Estilo.nombreEquipo(unidad);
                    case 2 -> unidad.getEstadoUnidad();
                    default -> fila == seleccion;
                };
            }

            @Override
            public void setValueAt(Object valor, int fila, int col) {
                int anterior = seleccion;
                seleccion = Boolean.TRUE.equals(valor) ? fila : -1;
                if (anterior >= 0) fireTableCellUpdated(anterior, 3);
                fireTableCellUpdated(fila, 3);
            }
        });
        Estilo.tabla(tablaUnidades, 2);
        tablaUnidades.getColumnModel().getColumn(3).setMaxWidth(92);
    }

    //GEN-BEGIN:initComponents
    private void initComponents() {
        titulo = new javax.swing.JLabel();
        titulo.setText("Búsqueda de Equipo");
        lblEstado = new javax.swing.JLabel();
        lblEstado.setText("Estado");
        estadoUnidad = new javax.swing.JComboBox<>();
        lblBuscar = new javax.swing.JLabel();
        lblBuscar.setText("Buscar");
        equipo = new javax.swing.JTextField();
        lblUnidades = new javax.swing.JLabel();
        lblUnidades.setText("UNIDADES");
        desplazarTabla = new javax.swing.JScrollPane();
        tablaUnidades = new javax.swing.JTable();
        desplazarTabla.setViewportView(tablaUnidades);
        regresar = new javax.swing.JButton();
        regresar.setText("Regresar");
        seleccionar = new javax.swing.JButton();
        seleccionar.setText("Seleccionar unidad");
        setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
        setTitle("Búsqueda de Equipo");
        setResizable(false);
        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup().addGap(36).addComponent(titulo, 510, 510, Short.MAX_VALUE).addGap(36))
                .addGroup(layout.createSequentialGroup().addGap(36).addComponent(lblEstado, 62, 62, 62).addGap(14).addComponent(estadoUnidad, 191, 191, 191).addGap(14).addComponent(lblBuscar, 68, 68, 68).addGap(14).addComponent(equipo, 360, 360, Short.MAX_VALUE).addGap(36))
                .addGroup(layout.createSequentialGroup().addGap(36).addComponent(lblUnidades, 220, 220, 220).addGap(36, 36, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addGap(36).addComponent(desplazarTabla, 740, 740, Short.MAX_VALUE).addGap(36))
                .addGroup(layout.createSequentialGroup().addGap(36).addComponent(regresar, 125, 125, 125).addGap(14).addGap(0, 0, Short.MAX_VALUE).addGap(14).addComponent(seleccionar, 205, 205, 205).addGap(36)));
        layout.setVerticalGroup(layout.createSequentialGroup()
                .addGap(28)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER).addComponent(titulo, 42, 42, 42))
                .addGap(12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER).addComponent(lblEstado, 22, 22, 22).addComponent(estadoUnidad, 36, 36, 36).addComponent(lblBuscar, 22, 22, 22).addComponent(equipo, 36, 36, 36))
                .addGap(12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER).addComponent(lblUnidades, 22, 22, 22))
                .addGap(12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER).addComponent(desplazarTabla, 260, 260, 260))
                .addGap(12)
                .addGap(24, 24, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER).addComponent(regresar, 42, 42, 42).addComponent(seleccionar, 42, 42, 42))
                .addGap(12)
                .addGap(16));
        pack();
    }
    //GEN-END:initComponents

    //GEN-BEGIN:variables
    private javax.swing.JLabel titulo;
    private javax.swing.JLabel lblEstado;
    private javax.swing.JComboBox<String> estadoUnidad;
    private javax.swing.JLabel lblBuscar;
    private javax.swing.JTextField equipo;
    private javax.swing.JLabel lblUnidades;
    private javax.swing.JScrollPane desplazarTabla;
    private javax.swing.JTable tablaUnidades;
    private javax.swing.JButton regresar;
    private javax.swing.JButton seleccionar;
    //GEN-END:variables
}
