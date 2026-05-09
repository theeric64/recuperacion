package controlador;

import modelo.Estudiante;
import modelo.Logica;
import vista.VentanaGestion;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;

public class EstudianteController implements ActionListener {
    private VentanaGestion vista;
    private String rol;

    public EstudianteController(VentanaGestion vista, String rol) {
        this.vista = vista;
        this.rol = rol;

        this.vista.btnReg.addActionListener(this);
        this.vista.btnCon.addActionListener(this);
        this.vista.btnEli.addActionListener(this); 

        if ("ESTUDIANTE".equals(rol)) {
            vista.btnReg.setEnabled(false);
            vista.btnEli.setEnabled(false);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == vista.btnEli) {
            String doc = vista.txt1.getText();
            
            // FUNCIONA EL BOTÓN ELIMINAR
            if (Logica.eliminarEstudiante(doc)) {
                JOptionPane.showMessageDialog(vista, "Estudiante eliminado exitosamente.");
                limpiarCampos();
            } else {
                JOptionPane.showMessageDialog(vista, "No se encontró el documento.");
            }
        }
    }

    private void limpiarCampos() {
        vista.txt1.setText("");
        vista.txt2.setText("");
        vista.txt3.setText("");
    }
}