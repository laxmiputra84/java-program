
abstract  class rectangle{
    abstract int area(int l, int b);
}
class finedArea extends rectangle{
    int area(int l, int b){
        return l*b;
    }
}
public class test1 {
    public static void main(String[] args) {
        finedArea  t=new finedArea();
        System.out.println("find reactangle area: "+t.area(10,5));
    }
}
