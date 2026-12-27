import java.util.Scanner;
class assignment{
    public static void main(String []arg){
        System.out.print("Enter a number:");
        Scanner a=new Scanner(System.in);
        int b=a.nextInt();
        b+=2;
        System.out.println(b);
        b-=1;
        System.out.println(b);
        b*=2;
        System.out.println(b);
        b/=2;
        System.out.println(b);
        b%=2;
        System.out.println(b);
    }
}