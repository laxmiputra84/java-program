
public class Appu {
    class student{
        class Laxmiputra{
            int a,b;
            public int display( int a, int b){
                return a+b;
            }
        }
    }

    public static void main(String[] args) {
        Appu.student.Laxmiputra a=new Appu().new student().new Laxmiputra();
        System.out.println(a.display(10,+20));
    }
}
