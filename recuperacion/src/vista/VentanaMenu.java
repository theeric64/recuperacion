package vista;
import javax.swing.*;
import java.awt.*;

public class VentanaMenu extends JFrame {
    public JButton btnEstudiantes = new JButton("Gestión Estudiantes");
    public JButton btnCursos = new JButton("Gestión Cursos");
    public JButton btnSalir = new JButton("Salir");

    public VentanaMenu() {
        setTitle("Menú Principal");
        setLayout(new FlowLayout());
        add(btnEstudiantes); add(btnCursos); add(btnSalir);
        setSize(300, 150); setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }
}