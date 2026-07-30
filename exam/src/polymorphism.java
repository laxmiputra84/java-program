class car{
    void show(){
        System.out.println("appu");
    }
}
class laxmiputra extends car{
    @Override
    void show(){
        System.out.println("means");
    }
}
public class polymorphism {
    public static void main(String[] args) {

        laxmiputra l = new laxmiputra();
        l.show();

    }
}
