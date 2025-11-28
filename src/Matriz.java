import java.util.Scanner;

public class Matriz {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final int NUM_ALUMNOS = 2;
        String [][] calificaciones = new String[2][NUM_ALUMNOS];

        for (int i = 0; i < NUM_ALUMNOS; i++){
            System.out.println("Nombre: ");
            calificaciones[0][i] = sc.nextLine();

            System.out.println("Nota: ");
            calificaciones[1][i] = sc.nextLine();
        }

        for (int j = 0; j < NUM_ALUMNOS; j++){
            for(int p = 0; p < 2; p++){
                System.out.println(calificaciones[p][j]);
            }
        }
    }
}
