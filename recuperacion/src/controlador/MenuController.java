package controlador;
import vista.*;
import java.awt.event.*;

public class MenuController implements ActionListener {
    private VentanaMenu vista;
    private String rol;

    public MenuController(VentanaMenu vista, String rol) {
        this.vista = vista;
        this.rol = rol;
        this.vista.btnEstudiantes.addActionListener(this);
        this.vista.btnCursos.addActionListener(this);
        this.vista.btnSalir.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == vista.btnSalir) {
            System.exit(0);
        } else {
            String tipo = (e.getSource() == vista.btnEstudiantes) ? "Estudiantes" : "Cursos";
            VentanaGestion vg = new VentanaGestion(tipo);
            new GestionController(vg, rol, tipo);
            vg.setVisible(true);
        }
    }
}