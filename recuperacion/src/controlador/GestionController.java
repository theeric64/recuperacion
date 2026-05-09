package controlador;

import modelo.*;
import vista.VentanaGestion;
import java.awt.event.*;
import javax.swing.JOptionPane;

public class GestionController implements ActionListener {
    private VentanaGestion vista;
    private String rol, tipo;

    public GestionController(VentanaGestion vista, String rol, String tipo) {
        this.vista = vista;
        this.rol = rol;
        this.tipo = tipo;

        this.vista.btnReg.addActionListener(this);
        this.vista.btnCon.addActionListener(this);
        this.vista.btnEli.addActionListener(this);

        if ("ESTUDIANTE".equals(rol) && "Estudiantes".equals(tipo)) {
            vista.btnReg.setEnabled(false);
            vista.btnEli.setEnabled(false);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == vista.btnCon) {
            ejecutarConsulta();
        } else if (e.getSource() == vista.btnReg) {
            ejecutarRegistro();
        } else if (e.getSource() == vista.btnEli) {
            ejecutarEliminacion();
        }
    }

    private void ejecutarConsulta() {
        String id = vista.txt1.getText().trim();

        if (id.isEmpty()) {
            String msg = "Estudiantes".equals(tipo) ? "estudiante no encontrado" : "curso no encontrado";
            JOptionPane.showMessageDialog(vista, "Por favor ingrese datos. " + msg);
            return;
        }

        if ("Estudiantes".equals(tipo)) {
            Estudiante est = Logica.buscarEstudiante(id);
            if (est != null) {
                vista.txt2.setText(est.getNombre());
                vista.txt3.setText(est.getCorreo());
                JOptionPane.showMessageDialog(vista, "estudiante encontrado");
            } else {
                JOptionPane.showMessageDialog(vista, "estudiante no encontrado");
                limpiarCampos();
            }
        } else {
            Curso cur = Logica.buscarCurso(id);
            if (cur != null) {
                vista.txt2.setText(cur.getNombre());
                vista.txt3.setText(cur.getIntensidad());
                JOptionPane.showMessageDialog(vista, "curso encontrado");
            } else {
                JOptionPane.showMessageDialog(vista, "curso no encontrado");
                limpiarCampos();
            }
        }
    }

    private void ejecutarRegistro() {
        String v1 = vista.txt1.getText().trim();
        String v2 = vista.txt2.getText().trim();
        String v3 = vista.txt3.getText().trim();

        if (v1.isEmpty() || v2.isEmpty() || v3.isEmpty()) {
            String msg = "Estudiantes".equals(tipo) ? "estudiante no encontrado" : "curso no encontrado";
            JOptionPane.showMessageDialog(vista, msg + " / Datos incompletos");
            return;
        }

        if ("Estudiantes".equals(tipo)) {
            Logica.registrarEstudiante(v1, v2, v3);
        } else {
            Logica.registrarCurso(v1, v2, v3);
        }
        JOptionPane.showMessageDialog(vista, tipo + " registrado con éxito");
        limpiarCampos();
    }

    private void ejecutarEliminacion() {
        String id = vista.txt1.getText().trim();
        boolean exito = "Estudiantes".equals(tipo) ? Logica.eliminarEstudiante(id) : Logica.eliminarCurso(id);

        if (exito) {
            JOptionPane.showMessageDialog(vista, tipo + " eliminado correctamente");
            limpiarCampos();
        } else {
            String msg = "Estudiantes".equals(tipo) ? "estudiante no encontrado" : "curso no encontrado";
            JOptionPane.showMessageDialog(vista, msg + " para eliminar");
        }
    }

    private void limpiarCampos() {
        vista.txt1.setText("");
        vista.txt2.setText("");
        vista.txt3.setText("");
    }
}