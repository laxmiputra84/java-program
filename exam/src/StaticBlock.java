public class StaticBlock {
    static  class Appu{
        void display(){
            System.out.println("Static block");
        }
    }
    public static void main(String[] args) {
       Appu a=new Appu();
       a.display();

    }
}
