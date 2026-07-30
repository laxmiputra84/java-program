interface  Authenticator{
    public boolean authenticateUser(String name,String password);

}
class Employee implements Authenticator{

    @Override
    public boolean authenticateUser(String name,String password) {
        if (name.equals("Laxmiputra") && password.equals("Appu@123")) {
            return true;
        }
        return  false;
    }
}
public  class test  {
    public static void main(String[] args) {
        Employee e= new Employee();
        if(e.authenticateUser("Laxmiputra","Appu@123")){
            System.out.println("Successfully");
        }
else{
            System.out.println("failed");
        }
    }
}