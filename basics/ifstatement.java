import java.util.Scanner;
class ifstatement{
    public static void main(String []arg){
        System.out.print("Enter age:");
        Scanner a=new Scanner(System.in);
        int age=a.nextInt();
        if (age>=18){
            System.out.println("Eligible to drive");

        }
    System.out.println("program end");
        
    }
}