
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class Main {

    public static void main(String[] args) {
        Queue<String> queue = new LinkedList<String>();

        queue.offer("thiago");
        queue.offer("carla");
        queue.offer("joao");
        queue.offer("ana");

        queue.poll();

        System.err.println(queue);
    }
}
