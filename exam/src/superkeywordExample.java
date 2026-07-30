class parent{
    int id;
    String name;
    parent( int id,String name){
        this.id=id;
        this.name=name;

    }
}
 class Appu1 extends parent {
     Appu1(int id, String name) {
         super(id, name);

     }

     void display() {
         System.out.println("id  "+id+" \nname "+name);
     }
 }
public  class superkeywordExample {
    public static void main(String args[]) {
        Appu1 a = new Appu1(10,"appu");
        a.display();
    }
}
