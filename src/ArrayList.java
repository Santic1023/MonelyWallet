import java.util.List;
import java.util.Scanner;

public class ArrayList {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<String> usuarios = new java.util.ArrayList<>();

        System.out.println("--Almacenando temporalmente usuarios---");

        while (true) {
            System.out.print("Ingrese un nombre de usuario: ");
            String nombre = sc.nextLine();
            usuarios.add(nombre);

            System.out.print("¿Desea ingresar otro usuario? (0 = Sí, 1 = No): ");
            byte respuesta;
            try {
                respuesta = Byte.parseByte(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Terminando entrada de datos.");
                break;
            }

            if (respuesta != 0) {
                break;
            }
        }

        for (String user: usuarios){
            System.out.println(user);
        }
    }
}
