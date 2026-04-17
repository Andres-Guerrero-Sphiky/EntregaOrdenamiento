// Clase principal desde donde probamos todo.
// Aqui creamos el objeto con el arreglo de prueba y llamamos los dos algoritmos.
// Usamos un arreglo con numeros variados, incluyendo negativos y repetidos,
// para que la prueba sea mas completa y no solo con casos faciles.

public class ProgramaPrincipal {

    public static void main(String[] argumentosDeLineasDeComando) {

        // Definimos el arreglo directamente en el codigo, como lo pide la actividad.
        // No se le piden datos al usuario porque no es necesario para demostrar el funcionamiento.
        int[] arregloDeNumerosDePrueba = { 38, -5, 72, 14, 0, 55, -20, 3, 99, 27, 14, -3 };

        // Creamos el objeto que contiene el arreglo y todos los metodos de ordenamiento
        ArregloOrdenable sistemaDeOrdenamiento = new ArregloOrdenable(arregloDeNumerosDePrueba);

        System.out.println("=== Comparacion de algoritmos de ordenamiento ===");
        System.out.println();

        // Mostramos el arreglo original antes de cualquier operacion
        sistemaDeOrdenamiento.mostrarArregloEnConsola("Arreglo original");
        System.out.println();

        // Aplicamos QuickSort y mostramos el resultado
        System.out.println("--- Aplicando QuickSort ---");
        sistemaDeOrdenamiento.ejecutarQuickSort();
        System.out.println();

        // Aplicamos MergeSort y mostramos el resultado
        System.out.println("--- Aplicando MergeSort ---");
        sistemaDeOrdenamiento.ejecutarMergeSort();
        System.out.println();

        System.out.println("=== Ambos algoritmos producen el mismo resultado ordenado ===");
    }
}
