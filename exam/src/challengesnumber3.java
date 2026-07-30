class Animal{
    void sound(){
        System.out.println("brak");
    }
}
class Dog extends Animal{
    @Override
    void sound(){
        System.out.println("brak");
    }
}
public class challengesnumber3 {
    public static void main(String[] args) {
        Dog d=new Dog();
        d.sound();

    }
}
