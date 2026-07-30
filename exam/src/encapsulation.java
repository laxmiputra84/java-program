public  class encapsulation {
    private int id;
    private String name;
    public void setId(int id){
        this.id=id;
    }
    public  int getId(){
        return  id;
    }
    public  String setName(String name){
        this.name=name;
        return name;
    }

    public String getName(){
        return  name;

    }

    public static void main(String[] args) {
        encapsulation s1=new encapsulation();
        s1.setName("Appu");
        s1.setId(10);
        System.out.println("name   =  "+s1.getName());
        System.out.println("id  =    "+s1.getId());
    }
}