public class MergeSortEstableObjetos {

    // TODO 4: Implementar MergeSort estable sobre Pedido[] ordenando por prioridad ascendente.
    // Mantener el orden relativo en empates usando <= al comparar getPrioridad().
    public void ordenarPorPrioridad(Pedido[] pedidos, int izq, int der) {
        if (izq >= der) {
            return;
        }
        int medio = izq + (der - izq) / 2;
        ordenarPorPrioridad(pedidos, izq, medio);
        ordenarPorPrioridad(pedidos, medio + 1, der);
        fusionar(pedidos, izq, medio, der);
    }

    private void fusionar(Pedido[] pedidos, int izq, int medio, int der) {
        int n1 = medio - izq + 1;
        int n2 = der - medio;

        Pedido[] izquierda = new Pedido[n1];
        Pedido[] derecha = new Pedido[n2];

        for (int i = 0; i < n1; i++) {
            izquierda[i] = pedidos[izq + i];
        }
        for (int j = 0; j < n2; j++) {
            derecha[j] = pedidos[medio + 1 + j];
        }

        int i = 0;
        int j = 0;
        int k = izq;

        while (i < n1 && j < n2) {
            if (izquierda[i].getPrioridad() <= derecha[j].getPrioridad()) {
                pedidos[k] = izquierda[i];
                i++;
            } else {
                pedidos[k] = derecha[j];
                j++;
            }
            k++;
        }

        while (i < n1) {
            pedidos[k] = izquierda[i];
            i++;
            k++;
        }

        while (j < n2) {
            pedidos[k] = derecha[j];
            j++;
            k++;
        }
    }
}
