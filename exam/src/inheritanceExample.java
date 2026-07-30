class dog {
    void dog() {
        System.out.println("dog is bor king ");
    }
}
class loin extends  dog{
    void loin(){
        System.out.println("loin is eat food");
    }
        }
public class inheritanceExample {
    public static void main(String[] args) {
        loin a =new loin();
        a.dog();
        a.loin();
    }
}
