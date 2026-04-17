// Esta es la clase principal del programa. La idea fue meter todo lo relacionado
// con el arreglo aqui: guardarlo, mostrarlo y ordenarlo con los dos algoritmos.
// Nos parecio que tener todo en un mismo lugar hacia el codigo mas limpio y facil de seguir.

public class ArregloOrdenable {

    // El arreglo que vamos a ordenar y su tamanio
    private int[] arregloDeNumerosEnteros;
    private int cantidadDeElementos;

    // El constructor recibe el arreglo desde afuera.
    // Asi podemos probar con cualquier dato sin tocar esta clase.
    public ArregloOrdenable(int[] arregloDeNumerosEnteros) {
        this.arregloDeNumerosEnteros = arregloDeNumerosEnteros;
        this.cantidadDeElementos = arregloDeNumerosEnteros.length;
    }

    // Muestra el arreglo en consola con una etiqueta para identificar en que momento estamos.
    // Lo llamamos antes y despues de ordenar para poder comparar los resultados.
    public void mostrarArregloEnConsola(String etiquetaDescriptiva) {
        System.out.print(etiquetaDescriptiva + ": [ ");
        for (int indiceActual = 0; indiceActual < cantidadDeElementos; indiceActual++) {
            System.out.print(arregloDeNumerosEnteros[indiceActual]);
            if (indiceActual < cantidadDeElementos - 1) {
                System.out.print(", ");
            }
        }
        System.out.println(" ]");
    }

    // Segun como lo vimos, era importante no modificar el arreglo original,
    // porque si QuickSort lo cambia, MergeSort ya no estaria recibiendo los mismos datos.
    // Por eso creamos este metodo que saca una copia antes de cada ordenamiento.
    private int[] obtenerCopiaDeLosElementos() {
        int[] copiaDelArreglo = new int[cantidadDeElementos];
        for (int indiceActual = 0; indiceActual < cantidadDeElementos; indiceActual++) {
            copiaDelArreglo[indiceActual] = arregloDeNumerosEnteros[indiceActual];
        }
        return copiaDelArreglo;
    }

    // -----------------------------------------------------------------------
    // QUICKSORT
    // La logica de QuickSort es: elegir un pivote, mover los menores a la
    // izquierda y los mayores a la derecha, y repetir eso en cada mitad.
    // Usamos el ultimo elemento como pivote porque es la forma mas directa
    // de explicarlo y de implementarlo sin complicarse.
    // -----------------------------------------------------------------------

    // Punto de entrada para QuickSort. Saca la copia y arranca el proceso recursivo.
    public void ejecutarQuickSort() {
        int[] arregloParaOrdenarConQuickSort = obtenerCopiaDeLosElementos();
        aplicarQuickSortRecursivo(arregloParaOrdenarConQuickSort, 0, arregloParaOrdenarConQuickSort.length - 1);
        mostrarArregloOrdenado(arregloParaOrdenarConQuickSort, "QuickSort");
    }

    // Metodo recursivo de QuickSort. El caso base es cuando el subarreglo
    // tiene un solo elemento o ninguno, ahi ya no hay nada que ordenar.
    private void aplicarQuickSortRecursivo(int[] arregloEnProceso, int indicePrimerElemento, int indiceUltimoElemento) {
        if (indicePrimerElemento < indiceUltimoElemento) {
            int indiceDondeQuedoPivote = realizarParticionConPivote(arregloEnProceso, indicePrimerElemento, indiceUltimoElemento);

            // Ordenamos la parte izquierda (los menores al pivote)
            aplicarQuickSortRecursivo(arregloEnProceso, indicePrimerElemento, indiceDondeQuedoPivote - 1);

            // Ordenamos la parte derecha (los mayores al pivote)
            aplicarQuickSortRecursivo(arregloEnProceso, indiceDondeQuedoPivote + 1, indiceUltimoElemento);
        }
    }

    // Aqui es donde ocurre la particion. Recorremos el subarreglo y vamos
    // moviendo hacia la izquierda todo lo que sea menor o igual al pivote.
    // Al final el pivote queda en su posicion correcta dentro del arreglo.
    private int realizarParticionConPivote(int[] arregloEnProceso, int indicePrimerElemento, int indiceUltimoElemento) {
        int valorDelPivote = arregloEnProceso[indiceUltimoElemento];
        int indiceDelUltimoMenorAlPivote = indicePrimerElemento - 1;

        for (int indiceRecorrido = indicePrimerElemento; indiceRecorrido < indiceUltimoElemento; indiceRecorrido++) {
            if (arregloEnProceso[indiceRecorrido] <= valorDelPivote) {
                indiceDelUltimoMenorAlPivote++;
                intercambiarPosicionesEnArreglo(arregloEnProceso, indiceDelUltimoMenorAlPivote, indiceRecorrido);
            }
        }

        // Ponemos el pivote en su lugar definitivo
        intercambiarPosicionesEnArreglo(arregloEnProceso, indiceDelUltimoMenorAlPivote + 1, indiceUltimoElemento);
        return indiceDelUltimoMenorAlPivote + 1;
    }

    // Metodo auxiliar para intercambiar dos posiciones.
    // Lo separamos para no repetir las mismas tres lineas cada vez que necesitamos un swap.
    private void intercambiarPosicionesEnArreglo(int[] arregloEnProceso, int primeraPosicion, int segundaPosicion) {
        int valorTemporal = arregloEnProceso[primeraPosicion];
        arregloEnProceso[primeraPosicion] = arregloEnProceso[segundaPosicion];
        arregloEnProceso[segundaPosicion] = valorTemporal;
    }

    // -----------------------------------------------------------------------
    // MERGESORT
    // MergeSort divide el arreglo hasta llegar a subarreglos de un elemento,
    // y luego los va uniendo en orden al volver de cada llamada recursiva.
    // Tiene mas codigo que QuickSort, pero la ventaja es que siempre se
    // comporta bien sin importar como este organizado el arreglo de entrada.
    // -----------------------------------------------------------------------

    // Punto de entrada para MergeSort.
    public void ejecutarMergeSort() {
        int[] arregloParaOrdenarConMergeSort = obtenerCopiaDeLosElementos();
        aplicarMergeSortRecursivo(arregloParaOrdenarConMergeSort, 0, arregloParaOrdenarConMergeSort.length - 1);
        mostrarArregloOrdenado(arregloParaOrdenarConMergeSort, "MergeSort");
    }

    // Metodo recursivo de MergeSort. Divide el arreglo en dos mitades,
    // las ordena por separado y luego las une con el metodo de combinacion.
    private void aplicarMergeSortRecursivo(int[] arregloEnProceso, int indicePrimerElemento, int indiceUltimoElemento) {
        if (indicePrimerElemento < indiceUltimoElemento) {
            int indiceDelElementoCentral = (indicePrimerElemento + indiceUltimoElemento) / 2;

            aplicarMergeSortRecursivo(arregloEnProceso, indicePrimerElemento, indiceDelElementoCentral);
            aplicarMergeSortRecursivo(arregloEnProceso, indiceDelElementoCentral + 1, indiceUltimoElemento);

            // Una vez ordenadas las dos mitades, las combinamos
            combinarDosSubarreglosOrdenados(arregloEnProceso, indicePrimerElemento, indiceDelElementoCentral, indiceUltimoElemento);
        }
    }

    // Este es el paso clave de MergeSort. Toma dos mitades ya ordenadas
    // y las mezcla comparando elemento por elemento hasta tener un solo arreglo ordenado.
    // Nosotros pensamos que esta parte es la mas importante de entender,
    // porque es donde realmente se hace el trabajo de ordenar.
    private void combinarDosSubarreglosOrdenados(int[] arregloEnProceso, int indicePrimerElemento, int indiceDelElementoCentral, int indiceUltimoElemento) {
        int cantidadDeElementosEnMitadIzquierda = indiceDelElementoCentral - indicePrimerElemento + 1;
        int cantidadDeElementosEnMitadDerecha = indiceUltimoElemento - indiceDelElementoCentral;

        // Copiamos cada mitad en arreglos temporales para trabajar sobre ellos
        int[] mitadIzquierdaTemporal = new int[cantidadDeElementosEnMitadIzquierda];
        int[] mitadDerechaTemporal = new int[cantidadDeElementosEnMitadDerecha];

        for (int indiceCopiaMitadIzquierda = 0; indiceCopiaMitadIzquierda < cantidadDeElementosEnMitadIzquierda; indiceCopiaMitadIzquierda++) {
            mitadIzquierdaTemporal[indiceCopiaMitadIzquierda] = arregloEnProceso[indicePrimerElemento + indiceCopiaMitadIzquierda];
        }
        for (int indiceCopiaMitadDerecha = 0; indiceCopiaMitadDerecha < cantidadDeElementosEnMitadDerecha; indiceCopiaMitadDerecha++) {
            mitadDerechaTemporal[indiceCopiaMitadDerecha] = arregloEnProceso[indiceDelElementoCentral + 1 + indiceCopiaMitadDerecha];
        }

        // Comparamos elemento a elemento y vamos llenando el arreglo original en orden
        int indiceMitadIzquierda = 0;
        int indiceMitadDerecha = 0;
        int indiceArregloPrincipal = indicePrimerElemento;

        while (indiceMitadIzquierda < cantidadDeElementosEnMitadIzquierda && indiceMitadDerecha < cantidadDeElementosEnMitadDerecha) {
            if (mitadIzquierdaTemporal[indiceMitadIzquierda] <= mitadDerechaTemporal[indiceMitadDerecha]) {
                arregloEnProceso[indiceArregloPrincipal] = mitadIzquierdaTemporal[indiceMitadIzquierda];
                indiceMitadIzquierda++;
            } else {
                arregloEnProceso[indiceArregloPrincipal] = mitadDerechaTemporal[indiceMitadDerecha];
                indiceMitadDerecha++;
            }
            indiceArregloPrincipal++;
        }

        // Si sobran elementos en alguna mitad, los copiamos directamente
        while (indiceMitadIzquierda < cantidadDeElementosEnMitadIzquierda) {
            arregloEnProceso[indiceArregloPrincipal] = mitadIzquierdaTemporal[indiceMitadIzquierda];
            indiceMitadIzquierda++;
            indiceArregloPrincipal++;
        }
        while (indiceMitadDerecha < cantidadDeElementosEnMitadDerecha) {
            arregloEnProceso[indiceArregloPrincipal] = mitadDerechaTemporal[indiceMitadDerecha];
            indiceMitadDerecha++;
            indiceArregloPrincipal++;
        }
    }

    // Muestra el resultado del arreglo ya ordenado indicando que algoritmo se uso
    private void mostrarArregloOrdenado(int[] arregloOrdenado, String nombreDelAlgoritmoUsado) {
        System.out.print("Resultado con " + nombreDelAlgoritmoUsado + ": [ ");
        for (int indiceActual = 0; indiceActual < arregloOrdenado.length; indiceActual++) {
            System.out.print(arregloOrdenado[indiceActual]);
            if (indiceActual < arregloOrdenado.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println(" ]");
    }
}
