class Appu2{
    int id;
    String name;
    Appu2(int id,String  name){
        this.id=id;
        this.name=name;
    }
}
class putru extends  Appu2 {
    putru(int id, String name) {
        super(id, name);
    }

    void display() {
        System.out.println("id=" + id +"\nname= "+name);
    }
}
public class SuperExample {
    public static void main(String[] args) {
        putru p=new putru(10,"Appu");
        p.display();
    }
}
