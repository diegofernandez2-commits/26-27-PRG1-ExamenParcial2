import java.util.Scanner;

public class Examen {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String[] mosaicos = { " . ", "[#]", "~~~", "^Y^" };
        String[] materiales = { "suelo", "pared", "agua", "árbol" };

        int filas = 15;
        int columnas = 30;

        int filaCursor = 7;
        int columnaCursor = 15;

        int[][] mundo;
        for(int i=0;i<filas;i++){
            for(j=0;j<columnas;j++){
                mundo[i][j]=mosaicos[0];
                System.out.print(mundo[i][j]);
            }
        }
        for(int i=0;i<materiales.length;i++){
            System.out.println(materiales[i]);
        }
        System.out.println("Que material desea contruir: ")
        int material = scanner.nextint();

        System.out.print("El material elegido es: " +materiales[material]);
        
        
        
        String cursor = <0>;
        



    }

    static void limpiarPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}
