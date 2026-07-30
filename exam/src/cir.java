abstract  class  trangle{
    abstract  void area( double c,int b,int h);

}
class findout  extends trangle{
    void area(  double c,int b,int h){
        double d=c*b*h;

        System.out.println(d);

    }
}
public class cir {
    public static void main(String args[]) {
        findout f=new findout();f.area(0.5,5,10);

    }
}
