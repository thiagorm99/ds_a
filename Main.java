
import java.util.Stack;

public class Main {

    public static void main(String[] args) {
        Stack<String> frutas = new Stack<String>();

        frutas.push("maca");
        frutas.push("Banana");
        frutas.push("Abacate");

        frutas.pop();

        System.err.println(frutas);
    }
}
