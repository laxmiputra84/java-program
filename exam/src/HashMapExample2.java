import java.util.HashMap;
import java.util.Iterator;

public class HashMapExample2 {
    public static void main(String[] args) {
        HashMap<Integer,String> s1=new HashMap<Integer,String>();
        s1.put(101,"Appu");
        s1.put(102,"Laxmiputra");
        s1.put(103,"Java");
        s1.put(104,"Student");
        s1.remove(104);
        for(Integer  key: s1.keySet())
            System.out.println(key);
        System.out.println(s1.get(102));

        if(s1.containsKey(103)){
            System.out.println("fond");
        }
        else{
            System.out.println("Not found");
        }
        System.out.println(s1);

        System.out.println(s1.size());
    }
}
