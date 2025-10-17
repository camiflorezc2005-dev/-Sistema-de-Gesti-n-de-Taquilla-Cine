package view;

import controller.usuarioController;
import model.usuarioModel;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Login extends JFrame {
    private JTextField txtUsuario;
    private JPasswordField txtContrasena;
    private JButton btnLogin;

    public Login() {
        setTitle("Sistema Taquilla - Inicio de sesión");
        setSize(420, 300);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(230, 240, 255));

       ImageIcon icon = new ImageIcon(getClass().getResource("/images/Logo.jpg"));

       Image img = icon.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);
       icon = new ImageIcon(img);

        JLabel lblLogo = new JLabel(icon);
        lblLogo.setBounds(90, 35, 50, 50); 
        add(lblLogo);

        JLabel lblTitulo = new JLabel("INICIAR SESION");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblTitulo.setBounds(150, 40, 250, 30);
        add(lblTitulo);

        JLabel lblUsuario = new JLabel("Usuario: ");
        lblUsuario.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblUsuario.setBounds(60, 120, 100, 25);
        add(lblUsuario);

        txtUsuario = new JTextField();
        txtUsuario.setBounds(150, 120, 180, 25);
        add(txtUsuario);

        JLabel lblPassword = new JLabel("Contraseña:");
        lblPassword.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblPassword.setBounds(60, 160, 100, 25);
        add(lblPassword);
        add(lblPassword);

        txtContrasena = new JPasswordField();
        txtContrasena.setBounds(150, 160, 180, 25);
        add(txtContrasena);

        btnLogin = new JButton("Iniciar sesión");
        btnLogin.setBounds(140, 210, 130, 35);
        btnLogin.setBackground(new Color(60, 120, 240));
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setFont(new Font("Segoe UI", Font.BOLD, 14));
        add(btnLogin);

        btnLogin.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String usuario = txtUsuario.getText().trim();
                String password = new String(txtContrasena.getPassword()).trim();


                if (usuario.isEmpty() || password.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "⚠️ Debes ingresar usuario y contraseña.");
                    return;
                }

                usuarioModel u = new usuarioModel(usuario, password);
                usuarioController ctrl = new usuarioController();

                if (ctrl.validarLogin(u)) {
                    JOptionPane.showMessageDialog(null, "✅ Bienvenido " + usuario);
                    abrirMenuPrincipal();
                } else {
                    JOptionPane.showMessageDialog(null, "❌ Usuario o contraseña incorrectos.");
                }
            }
        });
    }

    private void abrirMenuPrincipal() {
        Menu m = new Menu();
        m.setVisible(true);
        this.dispose();
    }

    public static void main(String[] args) {
        new Login().setVisible(true);
    }

}
