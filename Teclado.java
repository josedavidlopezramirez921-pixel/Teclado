package com.mycompany.teclado;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Teclado extends JFrame {

    private JTextField cajaTexto;

    public Teclado() {
        setTitle("Teclado QWERTY");
        setSize(750, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        getContentPane().setBackground(new Color(0, 200, 160)); 

        cajaTexto = new JTextField();
        cajaTexto.setEditable(false);
        cajaTexto.setFont(new Font("Arial", Font.BOLD, 22));
        cajaTexto.setBackground(Color.WHITE);
        cajaTexto.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
        add(cajaTexto, BorderLayout.NORTH);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5, 1, 0, 5)); 
        panel.setBackground(new Color(0, 200, 160));

        String[] fila1 = {"1","2","3","4","5","6","7","8","9","0"};
        String[] fila2 = {"Q","W","E","R","T","Y","U","I","O","P"};
        String[] fila3 = {"A","S","D","F","G","H","J","K","L"};
        String[] fila4 = {"Z","X","C","V","B","N","M"};
        String[] fila5 = {"ESPACIO","BORRAR","ENVIAR"};

        panel.add(crearFila(fila1));
        panel.add(crearFila(fila2));
        panel.add(crearFila(fila3));
        panel.add(crearFila(fila4));
        panel.add(crearFilaEspecial(fila5));

        add(panel, BorderLayout.CENTER);
    }

    private JPanel crearFila(String[] teclas) {
        JPanel fila = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 5)); 
        fila.setBackground(new Color(0, 200, 160));

        for (String tecla : teclas) {
            JButton boton = crearBoton(tecla);

            boton.addActionListener(e ->
                cajaTexto.setText(cajaTexto.getText() + tecla)
            );

            fila.add(boton);
        }
        return fila;
    }

    private JPanel crearFilaEspecial(String[] teclas) {
        JPanel fila = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        fila.setBackground(new Color(0, 200, 160));

        for (String tecla : teclas) {
            JButton boton = crearBoton(tecla);

            boton.addActionListener(e -> {

                if (tecla.equals("ESPACIO")) {
                    cajaTexto.setText(cajaTexto.getText() + " ");
                }

                if (tecla.equals("BORRAR")) {
                    String texto = cajaTexto.getText();
                    if (texto.length() > 0) {
                        cajaTexto.setText(texto.substring(0, texto.length() - 1));
                    }
                }

                if (tecla.equals("ENVIAR")) {
                    JOptionPane.showMessageDialog(null,
                            "Texto enviado: " + cajaTexto.getText());
                    cajaTexto.setText("");
                }
            });

            fila.add(boton);
        }
        return fila;
    }

    private JButton crearBoton(String texto) {
        JButton boton = new JButton(texto);
        boton.setFont(new Font("Arial", Font.BOLD, 16));
        boton.setPreferredSize(new Dimension(55, 45)); 
        boton.setBackground(Color.BLACK);
        boton.setForeground(Color.WHITE);
        boton.setFocusPainted(false);
        boton.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY, 1));
        return boton;
    }

    public static void main(String[] args) {
        new Teclado().setVisible(true);
    }
}
