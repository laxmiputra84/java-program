public class NOstaticBlock {
    class  Appu{
        class  Laxmiputra{
            void display(){
                System.out.println("appu");
            }
        }
    }

    public static void main(String[] args) {
        NOstaticBlock  .Appu.Laxmiputra n= new NOstaticBlock().new Appu().new Laxmiputra();
            n.display();
        }
}
