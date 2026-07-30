import java.util.Enumeration;
import java.util.Iterator;
import java.util.Vector;

public class EnumerationExampe {
   public static void main(String[] args) {
       Vector<Integer>a=new Vector<>();
       a.add(10);
       a.add(20);
       Enumeration<Integer>e=a.elements();
       while(e.hasMoreElements()){
           System.out.println(e.nextElement());
       }
    }
}
