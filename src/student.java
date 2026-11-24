import java.util.Scanner;


public class student {
    static String name = "Norah";
    int ID=16303;
    String email = "anyangonorah@gmail.com";

    public static void main(String[] args){

        student std1 = new student();
       // Scanner scanner = new Scanner (System.in);

        System.out.print(name);
        System.out.print(std1.ID);
        System.out.print(std1.email);
       std1.getAdmin();
    }

        void getAdmin(){
            System.out.println("Non-static method");
        }



    

}
