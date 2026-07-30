
 public class staticExample {
    final class Appu{
        final  void display(){
            System.out.println("final");
        }
    }

     public static void main(String[] args) {
         staticExample .Appu a=new staticExample().new Appu();
         a.display();

     }
}
