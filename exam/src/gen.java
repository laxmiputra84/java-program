class  gen<T>{
    T obj;
    gen(T obj){
        this.obj=obj;
    }
    void show(){
        System.out.println(obj);
    }

    public static void main(String[] args) {
        gen<Integer>s1=new gen<Integer>(50);
        s1.show();
        gen<String>s2=new gen<String>("Laxmiputra");
        s2.show();
    }
}