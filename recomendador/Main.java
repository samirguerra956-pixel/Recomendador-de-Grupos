package com.recomendador;

import javax.swing.*;


public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                System.err.println("No se pudo cargar el Look and Feel del sistema.");
            }

            GestorGrupos gestor = new GestorGrupos();
            Precarga.cargarAlumnosEjemplo(gestor);

            Interfaz gui = new Interfaz(gestor);
            gui.setVisible(true);
        });
    }
}