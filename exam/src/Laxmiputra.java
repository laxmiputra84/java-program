public class Laxmiputra {
    public <T>void appu(T data){
        System.out.println(data);

    }

    public static void main(String[] args) {
        Laxmiputra value=new Laxmiputra();
        value.appu(10);
        value.appu(10.5);
        value.appu("Laxmiputra");
    }

}
