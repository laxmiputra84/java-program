class InvalidAgeException extends Exception{
    InvalidAgeException(String msg){
        super(msg);
    }
}
public class CustomException {
    public static void main(String[] args) {
        try {
            int age=17;
            if(age<18){
                throw  new InvalidAgeException("Not elgible");
            }
            else{
                System.out.println("Elgible");
            }
        }
        catch (InvalidAgeException e){
            System.out.println(e.getMessage());
        }
    }
}
