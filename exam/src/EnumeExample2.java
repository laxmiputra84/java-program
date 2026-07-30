enum Day1{
    sun,mon,tue,wen,thu,fri,sat;
}

public class EnumeExample2 {
    public static void main(String[] args) {
        Day1 d1 = Day1.fri;
        System.out.println(d1);
        for(Day1 day1:Day1.values()){
            System.out.println(day1);
        }
    }
}