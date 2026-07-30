interface A{
    public  void show();
    }
class b implements  A{
 public    void show(){
     System.out.println("Enter the name");
    }

}
public class Interface2 {
    public static void main(String args[]) {
     b d=new b();
     d.show();
    }
}
