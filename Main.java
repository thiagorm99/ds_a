
import java.util.TreeSet;

public class Main {

    public static void main(String[] args) {
        TreeSet<Integer> arvore = new TreeSet<Integer>();

        arvore.add(4);
        arvore.add(2);
        arvore.add(6);
        arvore.add(1);
        arvore.add(3);
        arvore.add(5);
        arvore.add(7);

        System.err.println(arvore.contains(3));
    }

}