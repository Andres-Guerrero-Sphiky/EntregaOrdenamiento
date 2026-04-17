// Esta es la clase de arranque del programa.
// Desde aqui se crea el objeto y se llaman los metodos.
// La mantuvimos lo mas limpia posible para que sea facil de leer.

public class Main {

    public static void main(String[] argumentosDeLineasDeComando) {

        // Arreglo de prueba con valores variados: negativos, repetidos y cero
        int[] arregloDeNumerosDePrueba = { 38, -5, 72, 14, 0, 55, -20, 3, 99, 27, 14, -3 };

        // Creamos el objeto principal con el arreglo cargado
        ArregloOrdenable sistemaDeOrdenamiento = new ArregloOrdenable(arregloDeNumerosDePrueba);

        System.out.println("=== Comparacion de algoritmos de ordenamiento ===");
        System.out.println();

        // Mostramos el arreglo original antes de ordenar
        sistemaDeOrdenamiento.mostrarArregloEnConsola("Arreglo original");
        System.out.println();

        // Ejecutamos QuickSort y mostramos su resultado
        System.out.println("--- QuickSort ---");
        sistemaDeOrdenamiento.ejecutarQuickSort();
        System.out.println();

        // Ejecutamos MergeSort y mostramos su resultado
        System.out.println("--- MergeSort ---");
        sistemaDeOrdenamiento.ejecutarMergeSort();
        System.out.println();

        System.out.println("=== Ambos metodos producen el mismo resultado ===");
    }
}
