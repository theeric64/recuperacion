package controlador;

import modelo.Logica; 
import vista.VentanaLogin;
import vista.VentanaMenu;
import javax.swing.JOptionPane;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginController implements ActionListener {
    private VentanaLogin vista;

    public LoginController(VentanaLogin vista) {
        this.vista = vista;
        this.vista.btnIngresar.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String u = vista.txtUsuario.getText();
        String p = String.valueOf(vista.txtPass.getPassword());
        
        String rol = Logica.validarAcceso(u, p);

        if (!"ERROR".equals(rol)) {
            vista.dispose();
            VentanaMenu vm = new VentanaMenu();
            new MenuController(vm, rol);
            vm.setVisible(true);
        } else {
            JOptionPane.showMessageDialog(vista, "Datos incorrectos");
        }
    }
}