import java.util.Scanner;

class NavigationAmountException extends Exception{
    NavigationAmountException(String msg){
         super(msg);
     }
}

public class BankingExample {
   public static void main(String args[]){
       try{
           Scanner sc=new Scanner(System.in);
           int balance =100;
           System.out.println("Enter the money:");
           int amount=sc.nextInt();


           if( balance< amount){

               throw new NavigationAmountException("Insufficient Balance");
           }
           else{
               balance=balance-amount;
               System.out.println("Balance:  "+balance);
           }
           sc.close();

       }
       catch (NavigationAmountException  e){
           System.out.println(e.getMessage());
       }

    }
}
