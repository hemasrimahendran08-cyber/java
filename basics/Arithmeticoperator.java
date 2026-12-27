import java.util.Scanner;
class Arithmeticoperator{
    public static void main(String []arg){
        System.out.print("Enter two numbers:");
        Scanner a=new Scanner(System.in);
        int num1=a.nextInt();
        Scanner b=new Scanner(System.in);
        int num2=b.nextInt();
        System.out.println("addition:"+(num1+num2));
        System.out.println("subraction:"+(num1-num2));
        System.out.println("multiplication:"+(num1*num2));
        System.out.println("division:"+(num1/num2));
        System.out.println("modulus:"+(num1%num2));

    }
}