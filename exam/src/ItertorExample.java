import java.util.Iterator;
import java.util.LinkedList;

public class ItertorExample {
    public static void main(String[] args) {
        LinkedList<Integer>s=new LinkedList<>();
        s.add(10);
        s.add(20);
        s.add(30);
        s.add(40);
        Iterator<Integer>a=s.iterator();
        while(a.hasNext()){
            System.out.println(a.next());
        }

    }
}
