package com.recomendador;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;
import java.util.Set;

//Elementos
public class Interfaz extends JFrame {
    private GestorGrupos gestor;

    private JTextField txtId;
    private JTextField txtNombre;
    private JTextField txtFortalezas;
    private JTextField txtDebilidades;
    private JCheckBox[][] chkHorarios;
    private JButton btnGuardar;
    private JButton btnLimpiar;

    private JTable tblEstudiantes;
    private DefaultTableModel tableModel;
    private JButton btnEditar;
    private JButton btnEliminar;

    private boolean esModificacion = false;
    private JPanel panelResultados;
    private JScrollPane scrollResultados;

    //paleta de colores
    private final Color Azul = new Color(29, 78, 216);
    private final Color Verde = new Color(5, 150, 105);
    private final Color Rojo = new Color(239, 68, 68);
    private final Color Gris = new Color(226, 232, 240);
    private final Color Negro = new Color(15, 23, 42);
    private final Color Blanco = new Color(255, 255, 255);
    private final Color textColor = new Color(71, 85, 105);

    //fuente de letras
    private final Font letra1 = new Font("Segoe UI", Font.BOLD, 13);
    private final Font mainFont = new Font("Segoe UI", Font.PLAIN, 13);

    //interfaz
    public Interfaz(GestorGrupos gestor) {
        this.gestor = gestor;

        setTitle("Recomendador de Grupos de Estudio");
        setSize(1150, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(15, 23, 42));
        header.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        JLabel lblTitle = new JLabel("Recomendador de Grupos de Estudio");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblTitle.setForeground(Color.WHITE);
        header.add(lblTitle, BorderLayout.WEST);

        JLabel lblSub = new JLabel("Estructuras de Datos & Algoritmo de Particionamiento");
        lblSub.setFont(new Font("Segoe UI", Font.ITALIC | Font.BOLD, 12));
        lblSub.setForeground(Blanco);
        header.add(lblSub, BorderLayout.EAST);
        add(header, BorderLayout.NORTH);

        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("Segoe UI", Font.BOLD, 14));
        tabbedPane.setBackground(Color.WHITE);
        tabbedPane.setForeground(textColor);

        tabbedPane.addTab("Gestión de Estudiantes", crearPanelEstudiantes());
        tabbedPane.addTab("Generación de Grupos", crearPanelGrupos());
        add(tabbedPane, BorderLayout.CENTER);

        actualizarTabla();
    }




    private JPanel crearPanelEstudiantes() {
        JPanel panel = new JPanel(new BorderLayout(15, 15));
        panel.setBackground(Blanco);
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
        splitPane.setDividerLocation(480);
        splitPane.setBorder(null);
        splitPane.setBackground(Blanco);

        splitPane.setLeftComponent(crearFormularioRegistro());
        splitPane.setRightComponent(crearTablaListado());

        panel.add(splitPane, BorderLayout.CENTER);
        return panel;
    }

    private JPanel crearFormularioRegistro() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(Blanco);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(226, 232, 240), 1),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));

        JLabel lblTitulo = new JLabel("Formulario de Estudiante");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitulo.setForeground(new Color(15, 23, 42));
        panel.add(lblTitulo, BorderLayout.NORTH);

        JPanel panelCampos = new JPanel();
        panelCampos.setLayout(new BoxLayout(panelCampos, BoxLayout.Y_AXIS));
        panelCampos.setBackground(Blanco);

        txtId = crearCampoTexto();
        panelCampos.add(crearFila("Cédula / Carnet ID:", txtId));
        panelCampos.add(Box.createVerticalStrut(8));

        txtNombre = crearCampoTexto();
        panelCampos.add(crearFila("Nombre Completo:", txtNombre));
        panelCampos.add(Box.createVerticalStrut(8));

        txtFortalezas = crearCampoTexto();
        panelCampos.add(crearFila("Fortalezas (Materias fuertes, sep. por comas):", txtFortalezas));
        panelCampos.add(Box.createVerticalStrut(8));

        txtDebilidades = crearCampoTexto();
        panelCampos.add(crearFila("Debilidades (Materias débiles, sep. por comas):", txtDebilidades));
        panelCampos.add(Box.createVerticalStrut(12));

        JPanel gridContenedor = new JPanel(new BorderLayout(5, 5));
        gridContenedor.setBackground(Blanco);
        TitledBorder borderHorario = BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(226, 232, 240)),
                "Disponibilidad (Lunes a Viernes, Bloques 1 al 4)"
        );
        borderHorario.setTitleFont(letra1);
        borderHorario.setTitleColor(textColor);
        gridContenedor.setBorder(borderHorario);

        JPanel gridHorario = new JPanel(new GridLayout(5, 6, 2, 2));
        gridHorario.setBackground(Blanco);

        String[] headers = {"Bloque", "Lunes", "Martes", "Miérc.", "Jueves", "Viernes"};
        for (String h : headers) {
            JLabel lbl = new JLabel(h, SwingConstants.CENTER);
            lbl.setFont(new Font("Segoe UI", Font.BOLD, 11));
            lbl.setForeground(textColor);
            gridHorario.add(lbl);
        }

        chkHorarios = new JCheckBox[4][5];
        String[] nombreBloques = {"B1 (8-10)", "B2 (10-12)", "B3 (14-16)", "B4 (16-18)"};

        for (int fila = 0; fila < 4; fila++) {
            JLabel lblBloque = new JLabel(nombreBloques[fila], SwingConstants.CENTER);
            lblBloque.setFont(new Font("Segoe UI", Font.PLAIN, 11));
            gridHorario.add(lblBloque);

            for (int col = 0; col < 5; col++) {
                chkHorarios[fila][col] = new JCheckBox();
                chkHorarios[fila][col].setHorizontalAlignment(SwingConstants.CENTER);
                chkHorarios[fila][col].setBackground(Blanco);
                gridHorario.add(chkHorarios[fila][col]);
            }
        }
        gridContenedor.add(gridHorario, BorderLayout.CENTER);
        panelCampos.add(gridContenedor);

        panel.add(panelCampos, BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        panelBotones.setBackground(Blanco);

        btnLimpiar = crearBotonSolid("Limpiar", Gris, Negro, Gris);
        btnLimpiar.addActionListener(e -> limpiarFormulario());
        panelBotones.add(btnLimpiar);

        btnGuardar = crearBotonSolid("Guardar Estudiante", Verde, Color.BLACK, Verde);
        btnGuardar.addActionListener(e -> accionGuardar());
        panelBotones.add(btnGuardar);

        panel.add(panelBotones, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel crearTablaListado() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(Blanco);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(226, 232, 240), 1),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));

        JLabel lblTitulo = new JLabel("Estudiantes Registrados");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitulo.setForeground(new Color(15, 23, 42));
        panel.add(lblTitulo, BorderLayout.NORTH);

        String[] cols = {"ID / Carnet", "Nombre", "Fortalezas", "Debilidades", "Bloques Libres"};
        tableModel = new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int r, int c) { return false; }
        };

        tblEstudiantes = new JTable(tableModel);
        tblEstudiantes.setFont(mainFont);
        tblEstudiantes.setRowHeight(25);
        tblEstudiantes.getTableHeader().setFont(letra1);
        tblEstudiantes.getTableHeader().setBackground(new Color(241, 245, 249));
        tblEstudiantes.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tblEstudiantes.setGridColor(new Color(241, 245, 249));

        tblEstudiantes.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    accionCargarEdicion();
                }
            }
        });

        JScrollPane scroll = new JScrollPane(tblEstudiantes);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(241, 245, 249)));
        panel.add(scroll, BorderLayout.CENTER);

        JPanel panelAcciones = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        panelAcciones.setBackground(Blanco);

        btnEditar = crearBotonSolid("Editar Seleccionado", Gris, Negro, Gris);
        btnEditar.addActionListener(e -> accionCargarEdicion());
        panelAcciones.add(btnEditar);

        btnEliminar = crearBotonSolid("Eliminar", Rojo, Negro, Rojo);
        btnEliminar.addActionListener(e -> accionEliminar());
        panelAcciones.add(btnEliminar);

        panel.add(panelAcciones, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel crearPanelGrupos() {
        JPanel panel = new JPanel(new BorderLayout(15, 15));
        panel.setBackground(Blanco);
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JPanel panelBoton = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panelBoton.setBackground(Blanco);

        JButton btnGenerar = crearBotonSolid("Generar Grupos de Estudio", Azul, Color.WHITE, Azul);
        btnGenerar.setFont(new Font("Segoe UI", Font.BOLD, 18));
        btnGenerar.setBorder(BorderFactory.createEmptyBorder(12, 35, 12, 35));
        btnGenerar.addActionListener(e -> accionGenerarGrupos());
        panelBoton.add(btnGenerar);
        panel.add(panelBoton, BorderLayout.NORTH);

        panelResultados = new JPanel();
        panelResultados.setLayout(new BoxLayout(panelResultados, BoxLayout.Y_AXIS));
        panelResultados.setBackground(Blanco);

        scrollResultados = new JScrollPane(panelResultados);
        scrollResultados.setBorder(null);
        scrollResultados.getVerticalScrollBar().setUnitIncrement(16);
        panel.add(scrollResultados, BorderLayout.CENTER);

        mostrarMensajeInicialResultados();

        return panel;
    }

    private void mostrarMensajeInicialResultados() {
        panelResultados.removeAll();
        panelResultados.setLayout(new GridBagLayout());

        JLabel lbl = new JLabel(
                "<html><center><font size='5' color='#0f172a'><b>¡Sistema Listo!</b></font><br>" +
                        "<font size='3' color='#64748b'>Haz clic arriba para generar las recomendaciones usando particionamiento de grafos.</font></center></html>",
                SwingConstants.CENTER
        );
        panelResultados.add(lbl);
        panelResultados.revalidate();
        panelResultados.repaint();
    }

    private void actualizarTabla() {
        tableModel.setRowCount(0);
        List<Estudiante> lista = gestor.getEstudiantes();
        for (Estudiante e : lista) {
            int libres = 0;
            for (boolean b : e.getHorarioLibre()) {
                if (b) libres++;
            }
            tableModel.addRow(new Object[]{
                    e.getId(),
                    e.getNombre(),
                    String.join(", ", e.getStrengths()),
                    String.join(", ", e.getWeaknesses()),
                    libres + " / 20"
            });
        }
    }

    private void limpiarFormulario() {
        txtId.setText("");
        txtId.setEnabled(true);
        txtNombre.setText("");
        txtFortalezas.setText("");
        txtDebilidades.setText("");
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++) {
                chkHorarios[i][j].setSelected(false);
            }
        }
        esModificacion = false;
        btnGuardar.setText("Guardar Estudiante");
        btnGuardar.setBackground(Verde);
    }

    private void cargarDatosFormulario(Estudiante e) {
        txtId.setText(e.getId());
        txtId.setEnabled(false);
        txtNombre.setText(e.getNombre());
        txtFortalezas.setText(String.join(", ", e.getStrengths()));
        txtDebilidades.setText(String.join(", ", e.getWeaknesses()));

        boolean[] horario = e.getHorarioLibre();
        for (int fila = 0; fila < 4; fila++) {
            for (int col = 0; col < 5; col++) {
                int idx = col * 4 + fila;
                chkHorarios[fila][col].setSelected(horario[idx]);
            }
        }
        esModificacion = true;
        btnGuardar.setText("Guardar Cambios");
    }

    private void accionGuardar() {
        String id = txtId.getText().trim();
        String nombre = txtNombre.getText().trim();
        Set<String> strengths = Funciones.procesarMaterias(txtFortalezas.getText());
        Set<String> weaknesses = Funciones.procesarMaterias(txtDebilidades.getText());

        if (id.isEmpty() || nombre.isEmpty()) {
            JOptionPane.showMessageDialog(this, "El ID y el Nombre no pueden estar vacíos.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (strengths.isEmpty() || weaknesses.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Debe registrar al menos una fortaleza y una debilidad.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        boolean[] horario = new boolean[20];
        for (int col = 0; col < 5; col++) {
            for (int fila = 0; fila < 4; fila++) {
                int idx = col * 4 + fila;
                horario[idx] = chkHorarios[fila][col].isSelected();
            }
        }

        if (esModificacion) {
            gestor.modificarEstudiante(id, nombre, strengths, weaknesses, horario);
            JOptionPane.showMessageDialog(this, "Estudiante modificado correctamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
        } else {
            if (gestor.obtenerEstudiantePorId(id) != null) {
                JOptionPane.showMessageDialog(this, "Ya existe un estudiante con ese ID.", "Error de clave", JOptionPane.ERROR_MESSAGE);
                return;
            }
            gestor.agregarEstudiante(new Estudiante(id, nombre, strengths, weaknesses, horario));
            JOptionPane.showMessageDialog(this, "Estudiante agregado con éxito.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
        }

        add(panelResultados, BorderLayout.CENTER);
        actualizarTabla();
        limpiarFormulario();
    }

    private void accionCargarEdicion() {
        int selected = tblEstudiantes.getSelectedRow();
        if (selected == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un estudiante de la tabla.", "Atención", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String id = (String) tableModel.getValueAt(selected, 0);
        Estudiante e = gestor.obtenerEstudiantePorId(id);
        if (e != null) {
            cargarDatosFormulario(e);
        }
    }

    private void accionEliminar() {
        int selected = tblEstudiantes.getSelectedRow();
        if (selected == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione el registro a eliminar.", "Atención", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String id = (String) tableModel.getValueAt(selected, 0);
        Estudiante e = gestor.obtenerEstudiantePorId(id);
        if (e == null) return;

        int res = JOptionPane.showConfirmDialog(this, "¿Está seguro de eliminar a " + e.getNombre() + "?", "Confirmación", JOptionPane.YES_NO_OPTION);
        if (res == JOptionPane.YES_OPTION) {
            gestor.eliminarEstudiante(id);
            actualizarTabla();
            limpiarFormulario();
            JOptionPane.showMessageDialog(this, "Estudiante eliminado.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void accionGenerarGrupos() {
        if (gestor.getEstudiantes().size() < 2) {
            JOptionPane.showMessageDialog(this, "Necesitas al menos 2 estudiantes para agrupar.", "Atención", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Delegamos el particionamiento de grafos a la capa de servicios
        List<GestorGrupos.Grupo> grupos = Funciones.generarGruposDeEstudio(gestor.getEstudiantes());

        panelResultados.removeAll();
        panelResultados.setLayout(new BoxLayout(panelResultados, BoxLayout.Y_AXIS));

        int index = 1;
        for (GestorGrupos.Grupo g : grupos) {
            panelResultados.add(crearTarjetaHTMLGrupo(g, index++));
            panelResultados.add(Box.createVerticalStrut(15));
        }
        panelResultados.add(Box.createVerticalGlue());

        panelResultados.revalidate();
        panelResultados.repaint();

        SwingUtilities.invokeLater(() -> scrollResultados.getVerticalScrollBar().setValue(0));
    }

    private JPanel crearTarjetaHTMLGrupo(GestorGrupos.Grupo grupo, int numero) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Blanco);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(226, 232, 240), 1),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));
        card.setMaximumSize(new Dimension(850, 310));
        card.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(241, 245, 249));
        header.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));

        JLabel title = new JLabel("👥 Grupo de Estudio #" + numero);
        title.setFont(letra1);
        title.setForeground(new Color(15, 23, 42));
        header.add(title, BorderLayout.WEST);

        JLabel afinidad = new JLabel("Afinidad Interna: " + String.format("%.1f", grupo.getAfinidadInterna()) + " pts");
        afinidad.setFont(letra1);
        afinidad.setForeground(new Color(37, 99, 235));
        header.add(afinidad, BorderLayout.EAST);

        card.add(header, BorderLayout.NORTH);

        // Delegamos la generación del reporte HTML a la capa de servicios
        String htmlContent = Funciones.generarHtmlReporteGrupo(grupo);

        JEditorPane htmlViewer = new JEditorPane("text/html", htmlContent);
        htmlViewer.setEditable(false);
        htmlViewer.setBackground(Blanco);
        htmlViewer.putClientProperty(JEditorPane.HONOR_DISPLAY_PROPERTIES, Boolean.TRUE);

        card.add(htmlViewer, BorderLayout.CENTER);
        return card;
    }

    private JTextField crearCampoTexto() {
        JTextField txt = new JTextField();
        txt.setFont(mainFont);
        txt.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(203, 213, 225), 1),
                BorderFactory.createEmptyBorder(6, 8, 6, 8)
        ));
        return txt;
    }

    private JPanel crearFila(String labelText, JComponent component) {
        JPanel fila = new JPanel(new BorderLayout(5, 2));
        fila.setBackground(Blanco);
        JLabel lbl = new JLabel(labelText);
        lbl.setFont(letra1);
        lbl.setForeground(textColor);
        fila.add(lbl, BorderLayout.NORTH);
        fila.add(component, BorderLayout.CENTER);
        return fila;
    }

    private JButton crearBotonSolid(String texto, Color bg, Color fg, Color hoverColor) {
        JButton btn = new JButton(texto);
        btn.setUI(new javax.swing.plaf.basic.BasicButtonUI());
        btn.setFont(letra1);
        btn.setBackground(bg);
        btn.setForeground(fg);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(bg, 1),
                BorderFactory.createEmptyBorder(8, 18, 8, 18)
        ));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                btn.setBackground(hoverColor);
                btn.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(hoverColor, 1),
                        BorderFactory.createEmptyBorder(8, 18, 8, 18)
                ));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                btn.setBackground(bg);
                btn.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(bg, 1),
                        BorderFactory.createEmptyBorder(8, 18, 8, 18)
                ));
            }
        });

        return btn;
    }
}