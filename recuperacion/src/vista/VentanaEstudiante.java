package vista;

import javax.swing.*;
import java.awt.*;

public class VentanaEstudiante extends JFrame {
    public JTextField txtDoc = new JTextField(15), txtNom = new JTextField(15), 
                      txtCorreo = new JTextField(15), txtCurso = new JTextField(15), 
                      txtIntensidad = new JTextField(15);
    public JButton btnRegistrar = new JButton("Registrar"), 
                   btnConsultar = new JButton("Consultar"), 
                   btnEliminar = new JButton("Eliminar");

    public VentanaEstudiante() {
        setLayout(new GridLayout(7, 2, 5, 5));
        add(new JLabel("Documento:")); add(txtDoc);
        add(new JLabel("Nombre:")); add(txtNom);
        add(new JLabel("Correo:")); add(txtCorreo);
        add(new JLabel("Curso:")); add(txtCurso);
        add(new JLabel("Intensidad:")); add(txtIntensidad);
        add(btnRegistrar); add(btnConsultar);
        add(btnEliminar);
        pack();
        setLocationRelativeTo(null);
    }
}