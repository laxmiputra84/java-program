import java.util.ArrayList;

public class Student {
    String name;
    String department;
    String semester;
    String college;
    Student(String name,String department,String semester,String college){
        this.name=name;
        this.department=department;
        this.semester=semester;
        this.college=college;
    }

    public  String toString(){
        return ("name=  "+name +"department = "+department+"semester =  "+semester+"college = "+college);
    }


    public static void main(String[] args) {
        ArrayList<Student>s=new ArrayList<>();
        s.add( new Student("Laxmiputra","cse","iv","reva"));
        s.add(new Student("Satish", "CSE", "IV", "REVA"));
        s.add(new Student("Ravi", "ECE", "IV", "REVA"));
        s.add(new Student("Kiran", "ISE", "IV", "REVA"));
        s.add(new Student("Manju", "AIML", "IV", "REVA"));
        for(Student st:s){
            System.out.println(st);
        }
    }
}
