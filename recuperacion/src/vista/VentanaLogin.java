package vista;
import javax.swing.*;
import java.awt.*;

public class VentanaLogin extends JFrame {
    public JTextField txtUsuario = new JTextField(15);
    public JPasswordField txtPass = new JPasswordField(15);
    public JButton btnIngresar = new JButton("Ingresar");

    public VentanaLogin() {
        setTitle("Login - SENA");
        setLayout(new GridLayout(3, 2, 10, 10));
        add(new JLabel(" Usuario:")); add(txtUsuario);
        add(new JLabel(" Clave:")); add(txtPass);
        add(new JLabel("")); add(btnIngresar);
        pack(); setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }
}