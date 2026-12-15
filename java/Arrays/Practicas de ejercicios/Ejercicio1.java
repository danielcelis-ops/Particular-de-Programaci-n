
public class Ejercicio1 {
    public static void main(String[] args) {
        final int MAX = 5;
        int[] numero = new int[MAX];
        int[] dato = { 6, -1, 7, 0, 12 };

        for (int i = 0; i < dato.length; i++) {

            System.out.print(dato[i] + "\t");
        }
        System.out.println();

        for (int i = 0; i < dato.length; i += 2) {
            System.out.print(dato[i] + "\t");
        }
        System.out.println();
        for (int i = 1; i < dato.length; i += 2) {
            System.out.print(dato[i] + "\t");
        }
        System.out.print("\nnumeros pares: ");
        for (int i = 1; i < dato.length; i++) {
            if (dato[i] % 2 == 0) {
                System.out.print(dato[i] + "\t");
            }
        }
        System.out.println();
        System.out.print("\nnumeros impares: ");
        for (int i = 1; i < dato.length; i++) {
            if (dato[i] % 2 == 1) {
                System.out.print(dato[i] + "\t");
            }

        }
        System.out.println();

        for (int i = dato.length - 1; i >= 0; i--) {
            System.out.print(dato[i] + "\t");
        }

        int suma = 0;

        for (int i = 0; i < dato.length; i++) {
            suma = suma + dato[i];
        }
        System.out.println("Suma de los elementos: " + suma);
        System.out.println("Promedio de los elementos: " + (suma / dato.length));
    }

}
