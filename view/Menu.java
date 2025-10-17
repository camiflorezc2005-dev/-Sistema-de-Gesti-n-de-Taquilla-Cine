package view;

import javax.swing.JButton;
import javax.swing.JFrame;
import java.awt.event.*;

public class Menu extends JFrame {
    private JButton btnPeliculas, btnTickets, btnSalir;

    public Menu(){
        setTitle("Sistema de Gestión de Taquilla - Menú Principal");
        setSize(400, 250);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        btnPeliculas = new JButton("Gestión de Películas");
        btnPeliculas.setBounds(100, 50, 200, 30);
        add(btnPeliculas);

        btnTickets = new JButton("Gestión de Tickets");
        btnTickets.setBounds(100, 90, 200, 30);
        add(btnTickets);

        btnSalir = new JButton("Salir");
        btnSalir.setBounds(100, 130, 200, 30);
        add(btnSalir);
    

        btnPeliculas.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            Peliculas f = new Peliculas();
            f.setVisible(true);
      }
    });

        btnTickets.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            Ticket t = new Ticket();
            t.setVisible(true);
      }
    });

    btnSalir.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            dispose();
      }
    });

}
}

  
