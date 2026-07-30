public class Run {
    public  int add(int a,int b){
        return a+b;
    }
    public int sub(int a,int b){
      return  a-b;
    }
public  boolean app(int a,int b){
        return true;
}
    public static void main(String[] args) {
        Run r=new Run();
        System.out.println("addition="+r.add(10,20));
        System.out.println("sub="+r.sub(20,10));
        System.out.println("boolean"+r.app(10, 20));

    }
}
