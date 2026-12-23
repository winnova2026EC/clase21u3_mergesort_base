public class MezcladorOrdenado {
    private int comparaciones = 0;

    public void reiniciarContador() {
        comparaciones = 0;
    }

    public int getComparaciones() {
        return comparaciones;
    }

    // TODO 2: Implementar la fusion ordenada merge(arr, izq, medio, der) usando
    // subarreglos auxiliares, punteros i, j, k, condicion <= para estabilidad
    // e incrementando comparaciones en cada comparacion entre mitades.
    public void merge(int[] arr, int izq, int medio, int der) {
        int n1 = medio - izq + 1;
        int n2 = der - medio;

        int[] izquierda = new int[n1];
        int[] derecha = new int[n2];

        for (int i = 0; i < n1; i++) {
            izquierda[i] = arr[izq + i];
        }
        for (int j = 0; j < n2; j++) {
            derecha[j] = arr[medio + 1 + j];
        }

        int i = 0;
        int j = 0;
        int k = izq;

        while (i < n1 && j < n2) {
            comparaciones++;
            if (izquierda[i] <= derecha[j]) {
                arr[k] = izquierda[i];
                i++;
            } else {
                arr[k] = derecha[j];
                j++;
            }
            k++;
        }

        while (i < n1) {
            arr[k] = izquierda[i];
            i++;
            k++;
        }

        while (j < n2) {
            arr[k] = derecha[j];
            j++;
            k++;
        }
    }
}
