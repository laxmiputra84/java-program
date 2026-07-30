 import java.util.*;

interface AuthenticatorUser{
    public Boolean authenticatorUser(String username,String password);

}
class  Employe implements AuthenticatorUser {
    @Override
    public Boolean authenticatorUser(String username, String password) {
        if (username.equals("Appu") && password.equals("Appu@123")) {
            return  true;
        }
        return false;
    }
}

 public class CustomExceptionExample2 {
     public static void main(String[] args) {
         Employe e=new Employe();
         if(e.authenticatorUser("App","Appu@123")){
             System.out.println("Login sucessfully");
         }
        else {
             System.out.println("faild");
         }
        }



     }

