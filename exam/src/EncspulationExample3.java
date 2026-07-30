public class EncspulationExample3 {
    public  void add(int a,int b){
        System.out.println(a+b);
    }
    public  void add(int a,int b,int c){
        System.out.println(a+b+c);
    }

   public static void main(String[] args) {
        EncspulationExample3 e=new EncspulationExample3();
        e.add(10,20);
        e.add(10,20,30);

    }
}
