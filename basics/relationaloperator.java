import java.util.Scanner;
class relationaloperator{
    public static void main(String []arg){
        System.out.print("Enter two numbers to compare:");
        Scanner a=new Scanner(System.in);
        int num1=a.nextInt();
        Scanner b=new Scanner(System.in);
        int num2=b.nextInt();
        System.out.println("Equal:"+(num1==num2));
        System.out.println("not equal:"+(num1!=num2));
        System.out.println("greater than:"+(num1>num2));
        System.out.println("less than:"+(num1<num2));
        System.out.println("grater than Equal to:"+(num1>=num2));
        System.out.println("less than Equal to:"+(num1<=num2));
        }
}