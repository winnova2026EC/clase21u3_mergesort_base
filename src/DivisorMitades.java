public class DivisorMitades {

    // TODO 1: Calcular el punto medio seguro evitando desbordamiento:
    // medio = izq + (der - izq) / 2.
    public int calcularPuntoMedio(int izq, int der) {
        return izq + (der - izq) / 2;
    }

    // TODO 1: Copiar los elementos arr[izq..medio] en un nuevo arreglo izquierdo.
    public int[] copiarIzquierda(int[] arr, int izq, int medio) {
        int n = medio - izq + 1;
        int[] izquierda = new int[n];
        for (int i = 0; i < n; i++) {
            izquierda[i] = arr[izq + i];
        }
        return izquierda;
    }

    // TODO 1: Copiar los elementos arr[medio+1..der] en un nuevo arreglo derecho.
    public int[] copiarDerecha(int[] arr, int medio, int der) {
        int n = der - medio;
        int[] derecha = new int[n];
        for (int i = 0; i < n; i++) {
            derecha[i] = arr[medio + 1 + i];
        }
        return derecha;
    }
}
