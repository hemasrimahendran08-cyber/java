import java.util.Scanner;
class ternary{
    public static void main(String []arg){
    System.out.print("Enter age:");
    Scanner a=new Scanner(System.in);
    int age=a.nextInt();
    String  result=(age>=18)?"Eligible to vote":"not eligible to vote";
    System.out.println(result);
    }
}