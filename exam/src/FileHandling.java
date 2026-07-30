import java.io.*;

public class FileHandling {
    public static void main(String[] args) throws IOException {
        try {
          FileWriter f=new FileWriter("src/Appu.csv") ;
          f.write("Appu.csv");
            System.out.println(f);
            f.close();
        }
        catch (Exception e){
            System.out.println(e.getMessage());
        }
        finally {
            System.out.println("final");
        }
    }
}
