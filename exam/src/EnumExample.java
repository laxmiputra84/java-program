enum day{
    sun,mon,tu,we,thr,fri,sat;
}
public  class EnumExample {
    public static void main(String[] args) {
      for(day d:day.values()){
          System.out.println(d);
      }

    }
}