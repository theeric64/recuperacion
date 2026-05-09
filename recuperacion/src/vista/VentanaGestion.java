package vista;
import javax.swing.*;
import java.awt.*;

public class VentanaGestion extends JFrame {
    public JTextField txt1 = new JTextField(15), txt2 = new JTextField(15), txt3 = new JTextField(15);
    public JButton btnReg = new JButton("Registrar"), btnCon = new JButton("Consultar"), btnEli = new JButton("Eliminar");
    public JLabel lbl1, lbl2, lbl3;

    public VentanaGestion(String tipo) {
        setTitle("Gestión de " + tipo);
        setLayout(new GridLayout(5, 2, 5, 5));
        if (tipo.equals("Estudiantes")) {
            lbl1 = new JLabel("Documento:"); lbl2 = new JLabel("Nombre:"); lbl3 = new JLabel("Correo:");
        } else {
            lbl1 = new JLabel("Código:"); lbl2 = new JLabel("Nombre:"); lbl3 = new JLabel("Intensidad:");
        }
        add(lbl1); add(txt1); add(lbl2); add(txt2); add(lbl3); add(txt3);
        add(btnReg); add(btnCon); add(btnEli);
        pack(); setLocationRelativeTo(null);
    }
}