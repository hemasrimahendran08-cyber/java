import java.util.Scanner;
class ifelse{
    public static void main(String []arg){
        System.out.print("enter age:");
        Scanner a=new Scanner(System.in);
        int age=a.nextInt();
        if (age>=18){
            System.out.println("eligible to vote");
        }
        else{
            System.out.println("not eligible to vote");
        }
    }
}