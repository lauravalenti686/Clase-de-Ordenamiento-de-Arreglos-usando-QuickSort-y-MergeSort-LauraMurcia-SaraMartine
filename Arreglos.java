public class Arreglos {

    int[] array;
    int size;

    // Constructor
    Arreglos(int[] datos) {
        size = datos.length;
        array = new int[size];

        for (int i = 0; i < size; i++) {
            array[i] = datos[i];
        }
    }

    // Mostrar arreglo (ligeramente diferente)
    void show() {
        System.out.print("[");
        for (int i = 0; i < size; i++) {
            System.out.print(" " + array[i]);
        }
        System.out.println(" ]");
    }

    // =====================
    // QUICK SORT
    // =====================
    void quickSort(int inicio, int fin) {
        if (inicio < fin) {
            int p = particion(inicio, fin);

            quickSort(inicio, p - 1);
            quickSort(p + 1, fin);
        }
    }

    int particion(int inicio, int fin) {
        int pivote = array[fin];
        int indiceMenor = inicio - 1;

        for (int k = inicio; k < fin; k++) {
            if (array[k] <= pivote) {
                indiceMenor++;

                int temp = array[indiceMenor];
                array[indiceMenor] = array[k];
                array[k] = temp;
            }
        }

        int temp = array[indiceMenor + 1];
        array[indiceMenor + 1] = array[fin];
        array[fin] = temp;

        return indiceMenor + 1;
    }

    // =====================
    // MERGE SORT
    // =====================
    void mergeSort(int izq, int der) {
        if (izq < der) {
            int mitad = (izq + der) / 2;

            mergeSort(izq, mitad);
            mergeSort(mitad + 1, der);

            merge(izq, mitad, der);
        }
    }

    void merge(int izq, int mitad, int der) {

        int tamIzq = mitad - izq + 1;
        int tamDer = der - mitad;

        int[] izquierda = new int[tamIzq];
        int[] derecha = new int[tamDer];

        for (int i = 0; i < tamIzq; i++) {
            izquierda[i] = array[izq + i];
        }

        for (int j = 0; j < tamDer; j++) {
            derecha[j] = array[mitad + 1 + j];
        }

        int i = 0, j = 0, pos = izq;

        while (i < tamIzq && j < tamDer) {
            if (izquierda[i] <= derecha[j]) {
                array[pos] = izquierda[i];
                i++;
            } else {
                array[pos] = derecha[j];
                j++;
            }
            pos++;
        }

        while (i < tamIzq) {
            array[pos] = izquierda[i];
            i++;
            pos++;
        }

        while (j < tamDer) {
            array[pos] = derecha[j];
            j++;
            pos++;
        }
    }
} 
