public class Main {

    public static void main(String[] args) {

        int[] datos = {300, 1, 9, 89, 0, 3, 6, 178, 94, 345, 1000, 7};

        System.out.println("Arreglo original:");

        Arreglos objQuick = new Arreglos(datos);
        objQuick.show();

        objQuick.quickSort(0, datos.length - 1);
        System.out.println("Resultado QuickSort:");
        objQuick.show();

        System.out.println("---------------------");

        Arreglos objMerge = new Arreglos(datos);
        objMerge.mergeSort(0, datos.length - 1);

        System.out.println("Resultado MergeSort:");
        objMerge.show();
    }
}
