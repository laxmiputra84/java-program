import java.util.Scanner;

public class StringExample {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the first string");
        String s1=sc.nextLine();
        System.out.println("Enter the  two string");
        String s2=sc.nextLine();
        char[] a=s1.toCharArray();
        char[] b=s2.toCharArray();
        for(int i=0;i<a.length;i++){
            System.out.print(a[i]);
        }
        for(int i=0;i<s2.length();i++){
            System.out.print(b[i]);
        }

    }
}
