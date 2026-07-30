import java.io.FileNotFoundException;
import java.io.FileReader;

public class CheckedExceptionExample {
    public static  void main(String[] args) {
        try {
            FileReader fr=new FileReader("app.txt");

        }//checked exception
        catch (FileNotFoundException e){
            System.out.println("file not found");
        }
        //unchecked exception
        try {
            int num1=10;
            int num2=0;
            System.out.println(num1/num2);
        }
        catch (ArithmeticException e){
            System.out.println("Zero divisble erro");
        }
    }
}
