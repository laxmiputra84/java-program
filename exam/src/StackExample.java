import java.util.Stack;

public class StackExample {
    public static void main(String[] args) {
        Stack<Integer>s1=new Stack<Integer>();
        s1.push(10);
        s1.push(20);
        System.out.println(s1);
        System.out.println(s1.pop());
        System.out.println(s1.peek());
    }
}
