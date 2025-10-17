package view;

import java.util.ArrayList;
import java.awt.event.*;
import javax.swing.*;
import model.peliculaModel;
import javax.swing.table.DefaultTableModel;
import controller.peliculaController;

public class Peliculas extends JFrame {
    private JTextField txtTitulo;
    private JComboBox<String> cboGenero, cboEstado;
    private JButton btnGuardar, btnListar, btnRegresar;
    private JTable tablaPeliculas;
    private DefaultTableModel modeloTabla;

    public Peliculas() {
        setTitle(" Gestión de Películas ");
        setSize(600, 400);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel lblTitulo = new JLabel("Título:");
        lblTitulo.setBounds(30, 30, 80, 25);
        add(lblTitulo);

        txtTitulo = new JTextField();
        txtTitulo.setBounds(120, 30, 150, 25);
        add(txtTitulo);

        JLabel lblGenero = new JLabel("Género:");
        lblGenero.setBounds(30, 70, 80, 25);
        add(lblGenero);

        cboGenero = new JComboBox<>(new String[]{
        "Acción", "Comedia", "Drama", "Terror", "Ciencia Ficción", "Animación"
        });
        cboGenero.setBounds(120, 70, 150, 25);
        add(cboGenero);

        JLabel lblEstado = new JLabel("Estado:");
        lblEstado.setBounds(30, 110, 80, 25);
        add(lblEstado);

        cboEstado = new JComboBox<>(new String[]{
            "Estreno", "Pos Estreno", "Preventa", "Disponible"
        });
        cboEstado.setBounds(120, 110, 150, 25);
        add(cboEstado);

        btnGuardar = new JButton("Guardar");
        btnGuardar.setBounds(300, 30, 100, 25);
        add(btnGuardar);

        btnListar = new JButton("Listar Películas");
        btnListar.setBounds(300, 70, 100, 25);
        add(btnListar);

        btnRegresar = new JButton("Regresar al Menú");
        btnRegresar.setBounds(300, 110, 150, 25);
        add(btnRegresar);

        modeloTabla = new DefaultTableModel();
        modeloTabla.addColumn("ID");
        modeloTabla.addColumn("Título");
        modeloTabla.addColumn("Género");
        modeloTabla.addColumn("Estado");

        tablaPeliculas = new JTable(modeloTabla);
        JScrollPane scrollPane = new JScrollPane(tablaPeliculas);
        scrollPane.setBounds(30, 150, 540, 200);
        add(scrollPane);

        btnGuardar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String titulo = txtTitulo.getText().trim();
                String genero = cboGenero.getSelectedItem().toString();
                String estado =  cboEstado.getSelectedItem().toString();
                

                if(titulo.isEmpty()){
                    JOptionPane.showMessageDialog(null, "El título no puede estar vacío.");
                    return;
                }

                peliculaModel p = new peliculaModel(titulo, genero, estado);
                peliculaController ctrl = new peliculaController();
                

                if (ctrl.agregarPelicula(p)) {
                    JOptionPane.showMessageDialog(null, "Película agregada exitosamente.");
                    limpiarCampos();
                } else {
                    JOptionPane.showMessageDialog(null, "Error al agregar la película.");
                }
            }
        });

        btnListar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                peliculaController ctrl = new peliculaController();
                ArrayList<peliculaModel> lista = ctrl.listarPeliculas();
                modeloTabla.setRowCount(0);
                for (peliculaModel p : lista) {
                    modeloTabla.addRow(new Object[] {
                            p.getMovieId(),
                            p.getMovieTitle(),
                            p.getMovieGenre(),
                            p.getMovieStatus()
                    });
                }
            }
        });

        btnRegresar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
                new Menu().setVisible(true);
            }
        });

    }

    private void limpiarCampos() {
        txtTitulo.setText("");
        cboGenero.setSelectedIndex(0);
        cboEstado.setSelectedIndex(0);
    }

    public static void main(String[] args) {
        new Peliculas().setVisible(true);
    }

}
