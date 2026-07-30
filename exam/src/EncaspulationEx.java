public class EncaspulationEx {
    private  int id=10;
    public void setId(int id){
        this.id=id;
    }
    public  int getId(int id){
        return id;
    }

    public static void main(String[] args) {
        EncaspulationEx e=new EncaspulationEx();
        System.out.println(e.id);
    }
}
