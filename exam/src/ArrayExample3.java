import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.TreeMap;

public class ArrayExample3 {
    public static void main(String[] args) {
        ArrayList<String>s1=new ArrayList<String>();
        TreeMap<Integer,String>s4=new TreeMap<Integer,String>();
        LinkedHashMap<Integer,String>s5=new LinkedHashMap<Integer,String>();
        s4.put(10,"Appu");
        s1.add("Laxmiputra") ;
        s1.add("Java") ;
        s1.add("Student");
        Iterator<String> t1=s1.iterator();
        while (t1.hasNext()) {
            System.out.println(t1.next());
        }
        if(s1.contains("Java")){
            System.out.println("Found");
        }
        else{
            System.out.println("not found");
        }
        System.out.println(s1.size());
    }
}
