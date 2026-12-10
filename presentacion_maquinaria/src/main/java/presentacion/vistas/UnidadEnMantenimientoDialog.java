/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package presentacion.vistas;

import java.awt.Color;
import java.awt.Font;
import javax.swing.*;

/**
 *
 * @author alexg
 */
public class UnidadEnMantenimientoDialog extends JDialog {

    private JPanel panelFondo;
    private JLabel lblTitulo;
    private JLabel lblDescripcion;
    private JLabel lblMotivo;
    private JLabel lblDetalleMotivo;
    private JButton btnRegresar;

    public UnidadEnMantenimientoDialog(
            JFrame padre, String numeroEconomico) {

        super(padre, true);

        initComponents(numeroEconomico);

        setLocationRelativeTo(padre);
    }

    private void initComponents(String numeroEconomico) {

        setTitle("Unidad en mantenimiento");
        setSize(700, 380);
        setResizable(false);
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);

        panelFondo = new JPanel();
        panelFondo.setBackground(new Color(217, 217, 217));
        panelFondo.setLayout(null);

        setContentPane(panelFondo);

        // Título
        lblTitulo = new JLabel(
                "Unidad en mantenimiento", SwingConstants.CENTER);

        lblTitulo.setFont(new Font("Dialog", Font.BOLD, 24));
        lblTitulo.setBounds(30, 20, 620, 40);

        panelFondo.add(lblTitulo);

        // Descripción
        lblDescripcion = new JLabel(
                "<html>La unidad " + numeroEconomico
                + " ya se encuentra en mantenimiento, así que "
                + "no puede seleccionarse para el mantenimiento."
                + "</html>");

        lblDescripcion.setFont(new Font("Dialog", Font.PLAIN, 15));
        lblDescripcion.setBounds(30, 90, 620, 60);

        panelFondo.add(lblDescripcion);

        // Motivo
        lblMotivo = new JLabel("Motivo:");

        lblMotivo.setFont(new Font("Dialog", Font.PLAIN, 15));
        lblMotivo.setBounds(30, 165, 620, 30);

        panelFondo.add(lblMotivo);

        lblDetalleMotivo = new JLabel(
                numeroEconomico + ": Mantenimiento programado");

        lblDetalleMotivo.setFont(
                new Font("Dialog", Font.PLAIN, 15));

        lblDetalleMotivo.setBounds(30, 205, 620, 30);

        panelFondo.add(lblDetalleMotivo);

        // Botón Regresar
        btnRegresar = new JButton("Regresar");

        btnRegresar.setFont(new Font("Dialog", Font.BOLD, 14));
        btnRegresar.setBackground(new Color(255, 53, 53));
        btnRegresar.setForeground(Color.WHITE);
        btnRegresar.setBorderPainted(false);
        btnRegresar.setFocusPainted(false);
        btnRegresar.setOpaque(true);
        btnRegresar.setBounds(260, 275, 160, 45);

        btnRegresar.addActionListener(e -> dispose());

        panelFondo.add(btnRegresar);
    }
}
