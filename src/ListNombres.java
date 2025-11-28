import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

public class ListNombres {

    public static void main(String[] args) {
        List<String> nombres = new ArrayList<>();
        String opcion;

        do{
            String nombre = JOptionPane.showInputDialog("Ingrese un nombre: ");
            if ( nombre != null && !nombre.trim().isEmpty()){
                nombres.add(nombre);
            }
            opcion = JOptionPane.showInputDialog("¿Desea ingresar otro nombre? (s/n)");
        }while ( opcion != null && opcion.equalsIgnoreCase("s"));

        StringBuilder resultado = new StringBuilder("Lista de nombres: \n");
        for (String n : nombres){
            resultado.append("- ").append(n).append("\n");
        } // Lista de nombres: - camilo - Luisa ....
        JOptionPane.showMessageDialog(null, resultado.toString()); // ".........."

    }
}
