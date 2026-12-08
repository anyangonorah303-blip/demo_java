package Class_codes.src;

public class Student {
    String name;  //instance variable
    String course;
    String email;
    int ID;
    static String universityname;

    Student(String name,String course,String email, int ID,String universityname){  //constructor parameter
        this.name = name;
        this.course=course;
        this.email=email;
        this.universityname=universityname;
        //this.ID=ID;
        setID(ID);
    
    }
    //validation part or validate if correct we initialize esle otherwise
    void setID (int ID){
        if (ID==229404){
            this.ID=ID;
            System.out.println("Correct ID");
        }else{
            System.out.println("Wrong ID");
        }
    }
    void getDetails(){
        System.out.println("Name: "+name);
        System.out.println("Course: "+this.course);
        System.out.println("Email: "+email);
        System.out.println("ID: "+ID);
        System.out.println("Universityname: "+universityname);
        //allows the combination without changung the data type

    }
}
