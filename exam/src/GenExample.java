public class GenExample<T> {
    T object;
    GenExample(T object){
        this.object=object;
    }
    void display(){
        System.out.println(object);
    }

    public static void main(String[] args) {
        GenExample<Integer> a=new GenExample<Integer>(10);
        a.display();
    }

}
