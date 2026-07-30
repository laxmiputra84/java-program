public class StringBuilderExampl {
public static void main(String[] args) {
    //StringBuilder sb=new StringBuilder("appu");
    //sb.append("bhima");
    //System.out.println(sb);
    StringBuffer sc=new StringBuffer();
    sc.append("appumnabnbnc bnvc v");
    sc.insert(4,"bhima");
    System.out.println(sc);
    System.out.println(sc.delete(4,9));
StringBuilder sb=new StringBuilder();
sb.append("Laxmiputra");
    System.out.println(sb.reverse());


    }
}
