public class DefaultConstrctor {
    int id=10;
    DefaultConstrctor(){
        id=id;
    }
    void  display(){
        System.out.println("id="+id);
    }

 public    static void main(String args[]) {
        DefaultConstrctor a=new DefaultConstrctor();
        a.display();
    }
}
