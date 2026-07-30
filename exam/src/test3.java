public class test3 {
    public int add(int a,int b){
        return a+b;
    }
    public int add(int a,int b,int c){
        return a+b+c;

    }
    public double add(double a,double b){
        return a+b;
    }

    public static void main(String[] args) {
        test3 d=new test3();
        System.out.println(d.add(10,20));
        System.out.println(d.add(20,30));
        System.out.println(d.add(10.5,25.5));
    }
}
