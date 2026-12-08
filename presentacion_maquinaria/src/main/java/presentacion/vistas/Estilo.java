package presentacion.vistas;

import DTO_negocio.UnidadFisicaDTO;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;
import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

final class Estilo {
    static final DateTimeFormatter FECHA = DateTimeFormatter.ofPattern("dd/MM/uuuu")
            .withResolverStyle(ResolverStyle.STRICT);

    private static final Color VERDE = new Color(23, 114, 41);
    private static final Color ROJO = new Color(167, 18, 18);
    private static final Color NARANJA = new Color(184, 96, 0);
    private static final Color LINEA = new Color(214, 214, 214);

    private Estilo() {}

    static String nombreEquipo(UnidadFisicaDTO unidad) {
        String marca = unidad.getEquipo().getMarca();
        String modelo = unidad.getEquipo().getModelo();
        return modelo != null && marca != null && modelo.contains(marca) ? modelo : marca + " " + modelo;
    }

    static void titulo(JLabel etiqueta) {
        etiqueta.setFont(etiqueta.getFont().deriveFont(Font.BOLD, 29f));
    }

    static void unidad(JLabel etiqueta) {
        etiqueta.setFont(etiqueta.getFont().deriveFont(Font.BOLD));
    }

    static void boton(JButton boton, boolean volver) {
        boton.setOpaque(true);
        boton.setBorderPainted(false);
        boton.setBackground(volver ? new Color(201, 28, 29) : new Color(44, 44, 44));
        boton.setForeground(Color.WHITE);
    }

    // botón de una acción que no avanza de pantalla, como en el storyboard
    static void botonSecundario(JButton boton) {
        boton.setOpaque(true);
        boton.setBackground(new Color(245, 245, 245));
        boton.setForeground(new Color(44, 44, 44));
        boton.setBorderPainted(true);
        boton.setBorder(BorderFactory.createLineBorder(new Color(150, 150, 150)));
    }

    static void estado(JLabel etiqueta, String prefijo, String valor) {
        etiqueta.setText(prefijo + valor);
        etiqueta.setFont(etiqueta.getFont().deriveFont(Font.BOLD));
        Color color = color(valor);
        etiqueta.setForeground(color == null ? Color.DARK_GRAY : color);
    }

    // verde lo que ya está bien, rojo lo que falta y naranja lo que está en proceso
    private static Color color(String valor) {
        return switch (valor == null ? "" : valor) {
            case "Disponible", "Sí" -> VERDE;
            case "Fuera de servicio", "No" -> ROJO;
            case "En mantenimiento" -> NARANJA;
            default -> null;
        };
    }

    static DefaultTableModel modelo(String... columnas) {
        return new DefaultTableModel(columnas, 0) {
            @Override public boolean isCellEditable(int fila, int columna) { return false; }
        };
    }

    static void tabla(JTable tabla, int columnaConColor) {
        tabla.setRowHeight(31);
        tabla.getTableHeader().setReorderingAllowed(false);
        tabla.setFillsViewportHeight(true);
        tabla.setShowGrid(true);
        tabla.setGridColor(LINEA);
        tabla.setIntercellSpacing(new Dimension(1, 1));
        DefaultTableCellRenderer celda = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object valor, boolean elegida, boolean foco,
                    int fila, int columna) {
                super.getTableCellRendererComponent(t, valor, elegida, false, fila, columna);
                setBorder(BorderFactory.createEmptyBorder(0, 8, 0, 8));
                Color color = columna == columnaConColor ? color(String.valueOf(valor)) : null;
                if (!elegida) {
                    setForeground(color == null ? t.getForeground() : color);
                }
                return this;
            }
        };
        tabla.setDefaultRenderer(Object.class, celda);
        tabla.setDefaultRenderer(String.class, celda);
        tabla.getTableHeader().setDefaultRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object valor, boolean elegida, boolean foco,
                    int fila, int columna) {
                super.getTableCellRendererComponent(t, valor, false, false, fila, columna);
                setFont(t.getTableHeader().getFont().deriveFont(Font.BOLD));
                setBackground(new Color(236, 236, 236));
                setBorder(BorderFactory.createCompoundBorder(BorderFactory.createMatteBorder(0, 0, 1, 1, LINEA),
                        BorderFactory.createEmptyBorder(6, 8, 6, 8)));
                return this;
            }
        });
    }
}
