class NavigationAmount extends  Exception{
    NavigationAmount(String msg){
        super(msg);
    }
}
class witdthrawall extends Exception{
    witdthrawall(String msg){
        super(msg);
    }
}
public class bankingApp {
    public  void balance() throws  NavigationAmount{
        int balnce=-100;
        if(balnce<0){
            throw  new NavigationAmount("Navigation message  not found");

        }
    }

    public static void main(String[] args) {
        bankingApp a=new bankingApp();
        try {
                a.balance();
            } catch (NavigationAmount e) {
            System.out.println(e.getMessage());
        }
    }
    }