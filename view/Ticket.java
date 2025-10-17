package view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import com.toedter.calendar.JDateChooser;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Date;
import controller.*;
import model.*;

public class Ticket extends JFrame {
    private JComboBox<String> cmbPelicula;
    private JComboBox<String> cmbEstado;
    private JTextField txtValor;
    private JButton btnRegistrar, btnCalcular, btnListar, btnMenu;
    private JTable tablaTickets;
    private DefaultTableModel modeloTabla;
    private JDateChooser dateChooser;

    private ArrayList<peliculaModel> listaPeliculas;

    public Ticket() {
        setTitle(" Registro de Tickets ");
        setSize(700, 520);
        setLayout(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(240, 250, 255));

        JLabel lblFecha = new JLabel("Fecha");
        lblFecha.setBounds(50, 40, 80, 25);
        add(lblFecha);

        dateChooser = new JDateChooser();
        dateChooser.setBounds(150, 50, 150, 25);
        add(dateChooser);

        JLabel lblEstado = new JLabel("Estado");
        lblEstado.setBounds(50, 80, 80, 25);
        add(lblEstado);

        cmbEstado = new JComboBox<>(new String[] { "Estreno", "Pos Estreno", "Preventa", "Disponible" });
        cmbEstado.setBounds(130, 80, 150, 25);
        add(cmbEstado);

        JLabel lblPelicula = new JLabel("Pelicula");
        lblPelicula.setBounds(50, 120, 80, 25);
        add(lblPelicula);

        cmbPelicula = new JComboBox<>();
        cmbPelicula.setBounds(130, 120, 250, 25);
        add(cmbPelicula);

        JLabel lblValor = new JLabel("Valor total");
        lblValor.setBounds(50, 160, 80, 25);
        add(lblValor);
        txtValor = new JTextField();
        txtValor.setEditable(false);
        txtValor.setBounds(130, 160, 100, 25);
        add(txtValor);

        btnCalcular = new JButton("Calcular Valor");
        btnCalcular.setBounds(250, 160, 130, 35);
        add(btnCalcular);

        btnRegistrar = new JButton("Registrar Ticket");
        btnRegistrar.setBounds(420, 40, 200, 30);
        add(btnRegistrar);

        btnListar = new JButton("Listar Ticket");
        btnListar.setBounds(420, 80, 200, 30);
        add(btnListar);

        btnMenu = new JButton("Menu");
        btnMenu.setBounds(420, 120, 200, 30);
        add(btnMenu);

        modeloTabla = new DefaultTableModel();
        modeloTabla.addColumn("ID");
        modeloTabla.addColumn("Fecha");
        modeloTabla.addColumn("Estado");
        modeloTabla.addColumn("Pelicula");
        modeloTabla.addColumn("Valor Total");

        tablaTickets = new JTable(modeloTabla);
        JScrollPane scrollPane = new JScrollPane(tablaTickets);
        scrollPane.setBounds(50, 220, 600, 230);
        add(scrollPane);

        cargarPeliculas();

        btnCalcular.addActionListener(e -> calcularValor());
        btnRegistrar.addActionListener(e -> registrarTicket());
        btnListar.addActionListener(e -> listarTickets());
        btnMenu.addActionListener(e -> {
            dispose();
            new Menu().setVisible(true);
        });

    }

    private void cargarPeliculas() {
        peliculaController ctrl = new peliculaController();
        listaPeliculas = ctrl.listarPeliculas();
        cmbPelicula.removeAllItems();
        for (peliculaModel p : listaPeliculas) {
            cmbPelicula.addItem(p.getMovieTitle());
        }
    }

    private void calcularValor() {
        if (cmbPelicula.getSelectedIndex() == -1)
            return;
        String pelicula = cmbPelicula.getSelectedItem().toString();
        String estado = cmbEstado.getSelectedItem().toString();
        double valor = 8000;

        if (pelicula.equalsIgnoreCase("Black Phone 2") && estado.equalsIgnoreCase("Estreno"))
            valor = 12000;
        else if (pelicula.equalsIgnoreCase("Demon Slayer Kimetsu no Yaiba") && estado.equalsIgnoreCase("Pos Estreno"))
            valor = 10000;
        else if (pelicula.equalsIgnoreCase("Chainsaw Man") && estado.equalsIgnoreCase("Estreno"))
            valor = 16000;

        txtValor.setText(String.valueOf(valor));

    }

    private void registrarTicket() {
        Date fechaSeleccionada = dateChooser.getDate();
        if (fechaSeleccionada == null) {
            JOptionPane.showMessageDialog(null, "Debes seleccionar una fecha.");
            return;
        }

        if (cmbPelicula.getSelectedIndex() == -1) {
            JOptionPane.showMessageDialog(null, "Seleccione una película.");
            return;
        }

        if (txtValor.getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "⚠️ Calcula el valor antes de guardar.");
            return;

        }
        //
        double valorTotal = Double.parseDouble(txtValor.getText());
        java.sql.Date fechaSQL = new java.sql.Date(fechaSeleccionada.getTime());
        peliculaModel pelicula = listaPeliculas.get(cmbPelicula.getSelectedIndex());
        String estado = cmbEstado.getSelectedItem().toString();

        ticketModel t = new ticketModel(
                fechaSQL.toString(),
                estado,
                pelicula.getMovieTitle(),
                valorTotal);

        ticketController ctrl = new ticketController();
        if (ctrl.registrarTicket(t)) {
            JOptionPane.showMessageDialog(null, "Ticket registrado correctamente.");
        } else {
            JOptionPane.showMessageDialog(null, "Error al registrar el ticket.");
        }
    }

    private void listarTickets() {
        ticketController ctrl = new ticketController();
        ArrayList<ticketModel> lista = ctrl.listarTickets();
        modeloTabla.setRowCount(0);

        for (ticketModel t : lista) {
            modeloTabla.addRow(new Object[] {
                    t.getTicketId(),
                    t.getTicketDate(),
                    t.getTicketStatus(),
                    t.getTicketMovie(),
                    t.getTicketTotalValue()
            });
        }
    }

    public static void main(String[] args) {
        new Ticket().setVisible(true);

    }

}
