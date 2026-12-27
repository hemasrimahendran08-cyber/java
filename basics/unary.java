import java.util.Scanner;
class unary{
    public static void main(String []arg){
        System.out.print("Enter a number:");
        Scanner a=new Scanner(System.in);
        int b=a.nextInt();
        System.out.println("pre-increment:"+(++b));
        System.out.println("post-increment:"+(b++));
        System.out.println("pre-decrement:"+(--b));
        System.out.println("post-decrement:"+(b--));

    }
}