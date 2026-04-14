
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class Main {

    public static void main(String[] args) {
        int[] array = new int[100];
        for (int i = 1; i <= 100; i++) {
            array[i-1] = i; 
        }

        System.err.println(buscaBinaria(array, 32));

    }

    public static int buscaBinaria(int[] array, int elemento) {
        int indiceMenor = 0;
        int indiceMaior = array.length - 1;
        int indiceMeio = 0;
        int chute = 0;

        while (indiceMenor <= indiceMaior) {
            indiceMeio = (indiceMenor + indiceMaior) / 2;
            chute = array[indiceMeio];

            if (chute == elemento) {
                return indiceMeio;
            }
            else if (chute > elemento) {
                indiceMaior = indiceMeio - 1;
            }
            else{
                indiceMenor = indiceMeio + 1;
            }
        }

        return -1;
    }
}
