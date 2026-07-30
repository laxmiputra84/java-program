import java.util.Scanner;

public class SuerfaceFormula {
  public   static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
      System.out.println("Enter 2 choice");
      int choice=sc.nextInt();
      switch (choice){
          case 1:
              System.out.println("Enter the phi value:");
              double phi=sc.nextDouble();
              System.out.println("Enter the r:");
              int r=sc.nextInt();
              System.out.println("Enter h number");
              int h=sc.nextInt();
              System.out.println("sqrt:");
              double d=sc.nextDouble();
              double s=Math.sqrt(d);
              System.out.println("Find the area suerface");
               double a=phi*r*(h*h+r*r);
              System.out.println(a);
               break;
          case 2:
              System.out.println("Enter the phi value:");
              double phi1=sc.nextDouble();
              System.out.println("Enter the r:");
              int r1=sc.nextInt();
              System.out.println("Enter h number");
              int h1=sc.nextInt();
              System.out.println("c value");
              double c1= sc.nextDouble();
              System.out.println("sqrt:");

              double e=c1*phi1*r1*r1*h1;
      }
    }
}

