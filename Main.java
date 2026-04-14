public class Main {

    public static void main(String[] args) {
        int[] array = new int[10];

        for (int i = 0; i < array.length; i++) {
            array[i] = (int) Math.floor(Math.random() * array.length);
        }

        System.out.println("Antes:");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
        }

        quicksort(array, 0, array.length - 1);

        System.out.println("\nDepois:");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
        }
    }

    public static void quicksort(int[] array, int esquerda, int direita){
        if (esquerda < direita) {
            int p = particao(array, esquerda, direita);
            quicksort(array, esquerda, p);
            quicksort(array, p + 1, direita);
        }
    }

    static int particao(int[] array, int esquerda, int direita){
        int pivo = array[(esquerda + direita) / 2];
        int i = esquerda - 1;
        int j = direita + 1;

        while (true) {
            do {
                i++;
            } while (array[i] < pivo);

            do {
                j--;
            } while (array[j] > pivo);

            if (i >= j) {
                return j;
            }

            int aux = array[i];
            array[i] = array[j];
            array[j] = aux;
        }
    }
}