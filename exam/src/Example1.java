import java.util.*;

public class Example1 {
    public static void main(String[] args) {
        ArrayList<Integer>s1=new ArrayList<Integer>();
        s1.add(10);
        s1.add(20);
        s1.add(30);
        s1.add(40);
        s1.add(50);
        int sum=0;
        for(Integer key:s1) {
            sum = sum + key;
        }
        System.out.println(sum);

}
        }