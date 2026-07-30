public class static_keywordExample {
    static  int a=10;
    static  String s="appu";
    static {
        System.out.println(s);
        System.out.println(a);

    }
    static {
        int b=20;
        System.out.println(b);
    }

    public static void main(String[] args) {
        static_keywordExample s=new static_keywordExample();
    };
}

