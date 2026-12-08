package Class_codes.src;

public class Main {
    public static void main(String[] args){
        Student student1 = new Student("Norah", "ICS", "anyangonorah@gmail.com",229404, "Strathmore");
        //student1.name
        student1.getDetails();//calling from the object 
       // Student.getDetails();//calling from the class ,can only call a static method and  static variable
       // System.out.println(student1.name);
       // System.out.println(student1.course);
       // System.out.println(student1.email);
       // System.out.println(student1.ID);
       // System.out.println(student1.universityname);

    }

}
