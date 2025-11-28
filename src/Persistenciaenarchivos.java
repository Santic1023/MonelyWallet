import javax.swing.*;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Persistenciaenarchivos {
    private static final String FILE_NAME = "nombres.txt";

    public static void main(String[] args) {
        List<String> nombres = new ArrayList<>();
        solicitarNombres(nombres);
        guardarNombres(nombres);
    }

    public static void solicitarNombres(List<String> nombres) {
        String opcion;
        do {
            String nombre = JOptionPane.showInputDialog("Ingrese un nombre:");
            if (nombre != null && !nombre.trim().isEmpty()) {
                nombres.add(nombre.trim());
            } else {
                JOptionPane.showMessageDialog(null, "Nombre no valido");
            }

            String mensaje = leerNombres();
            JOptionPane.showMessageDialog(null, "Nombres guardados hasta ahora:\n" + mensaje);

            opcion = JOptionPane.showInputDialog("¿Desea ingresar otro nombre? (s/n)");
        } while (opcion != null && opcion.equalsIgnoreCase("s"));
    }

    public static boolean guardarNombres(List<String> nombres) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (String nombre : nombres) {
                writer.write(nombre);
                writer.newLine();
            }
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static String leerNombres() {
        StringBuilder recuperado = new StringBuilder("");
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String linea;
            while ((linea = reader.readLine()) != null) {
                recuperado.append(linea).append("\n");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return recuperado.toString();
    }
}