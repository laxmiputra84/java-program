abstract  class triangle{
    abstract  void area( int l,int h);
}
class  findtringle extends  triangle{
    void area(  int l,int h){
     double r=0.5*l*h;
        System.out.println("find the triangle area:   "+r);
    }
        }
public class tringleExample {
    public static void main(String[] args) {
        findtringle f=new findtringle();
        f.area(7,15);

    }
}
