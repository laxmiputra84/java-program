import java.util.LinkedList;
import java.util.Queue;

public class QueueExample {
    public static void main(String[] args) {
        Queue<Integer>s1= new LinkedList<Integer>();
        s1.add(10);
        s1.add(20);
        s1.add(30);
        s1.add(40);
        System.out.println(s1.peek());
        System.out.println(s1);
        System.out.println(s1.poll());


    }
}
