import javax.swing.*;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ListNotas {
    private static final String FILE_NAME = "notas.txt";

    public static void main(String[] args) {
        List<Double> listadoDeNotas = new ArrayList<>();
        ingresarNotas(listadoDeNotas);
        guardarNotas(listadoDeNotas);
        mostrarResultados(listadoDeNotas);
    }

    public static void ingresarNotas(List<Double> notas) {
        String opcion;
        do {
            try {
                double nota = Double.parseDouble(JOptionPane.showInputDialog("Ingrese su nota (0 - 5):"));
                if (nota >= 0 && nota <= 5) {
                    notas.add(nota);
                } else {
                    JOptionPane.showMessageDialog(null, "nota fuera del rango");
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Entrada no valida");
            }

            opcion = JOptionPane.showInputDialog("¿Desea ingresar otra nota? (s/n)");
        } while (opcion != null && opcion.equalsIgnoreCase("s"));
    }

    public static void mostrarResultados(List<Double> notas) {
        if (notas.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No se ingresaron notas.");
            return;
        }

        StringBuilder mensaje = new StringBuilder("Notas ingresadas:\n\n");
        for (int i = 0; i < notas.size(); i++) {
            mensaje.append("Nota ").append(i + 1).append(": ").append(notas.get(i)).append("\n");
        }

        mensaje.append("\nTotal de notas: ").append(notas.size());

        // Mostrar también las notas guardadas en el archivo
        String notasGuardadas = leerNotas();

        JOptionPane.showMessageDialog(null, mensaje.toString(), "Listado de Notas", JOptionPane.INFORMATION_MESSAGE);
    }

    public static boolean guardarNotas(List<Double> notas) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Double nota : notas) {
                writer.write(String.valueOf(nota));
                writer.newLine();
            }
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static String leerNotas() {
        StringBuilder recuperado = new StringBuilder("");
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String linea;
            int contador = 1;
            while ((linea = reader.readLine()) != null) {
                recuperado.append("Nota ").append(contador).append(": ").append(linea).append("\n");
                contador++;
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return recuperado.toString();
    }
}