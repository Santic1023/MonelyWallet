import javax.swing.*;
import util.ConexionBD;
import vista.LoginFrame;

public class Main {
    public static void main(String[] args) {
        // verificar conexion a la base de datos
        if (!ConexionBD.probarConexion()) {
            JOptionPane.showMessageDialog(null,
                    "Error: No se pudo conectar a la base de datos.\n" +
                            "Por favor, verifique que:\n" +
                            "1. MySQL esté ejecutándose\n" +
                            "2. La base de datos 'gestion_finanzas' exista\n" +
                            "3. Las credenciales en ConexionBD.java sean correctas\n" +
                            "4. El driver de MySQL esté en el classpath",
                    "Error de Conexión",
                    JOptionPane.ERROR_MESSAGE);
            System.exit(1);
        }

        // iniciar la aplicacion con la ventana de login
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new LoginFrame().setVisible(true);
            }
        });
    }
}
