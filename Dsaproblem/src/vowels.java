public  class vowels {
    public static void main(String[] args) {
        String str="hello";
        String revers="";
        for(int i=str.length()-1;i>=0;i--) {
            revers=revers +str.charAt(i);
        }
        if(str.equals(revers)){
            System.out.println("palidrom");
        }
        System.out.println("not palidrom");
    }
}