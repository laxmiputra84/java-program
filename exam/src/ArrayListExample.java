import java.util.ArrayList;

public class ArrayListExample {
    public static void main(String[] args) {
        ArrayList<String> s1 = new ArrayList<String>();
        s1.add("Appu");
        s1.add("Laxmiputra");
        s1.add("Java");
        s1.add("Student");
        s1.add("reva");
        s1.remove("reva");
        System.out.println(s1);
        int count = 0;

        System.out.println(s1.size());
            if (s1.contains("Java")) {
                System.out.println("Found");


            } else {
                System.out.println(" Not Found");
            }
        }
    }
