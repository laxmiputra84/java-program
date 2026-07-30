interface  Authecticator {
    public  boolean authentctoruser(String name,String password);

    }
    class  person implements Authecticator {
        @Override
        public boolean authentctoruser(String name, String password) {
             name="Putru";
             password="Appu@123";
            if(name.equals("Putru")&&password.equals("Appu@123")){
                System.out.println("Register successful");
            }
            else{
                System.out.println("Failed");
            }
            return true;

        }
    }

public class Authentication {
    public static void main(String[] args) {
        try {
            person d=new person();
            d.authentctoruser("Appu","Appu@123");
        }
        catch (Exception e){
            System.out.println(e.getMessage());
        }

    }
}
