public class CopyConstrctorExample {
    int id;
    String name;
    CopyConstrctorExample(int id,String name){
        this.id=id;
        this.name=name;
    }
    CopyConstrctorExample(CopyConstrctorExample e) {
        this.id = e.id;
        this.name = e.name;
    }
    void display(){
        System.out.println("id= "+id+"\nname="+name);
    }
    public static void main(String[] args) {
        CopyConstrctorExample e = new CopyConstrctorExample(10, "Appu");
        CopyConstrctorExample e2=new CopyConstrctorExample(  e) ;
        e.display();
    }
    }
