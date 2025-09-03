public class Ejercico3 {
    public static void main(String[] args) {
        int[] arreglo = {1, 2, 3, 4, 5};
        int[] invertido = new int[arreglo.length];

        for (int i = 0; i < arreglo.length; i++) {
            invertido[i] = arreglo[arreglo.length - 1 - i];
        }

        System.out.print("Arreglo invertido: ");
        for (int num : invertido) {
            System.out.print(num + " ");
        }
    }
}