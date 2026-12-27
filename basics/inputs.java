import java.util.Scanner;
class inputs{
    public static void main(String []arg){
        // byte
        System.out.print("Enter a byte:");
        Scanner p=new Scanner(System.in);
        Byte b=p.nextByte();
        System.out.println("Byte:"+b);
        //char
        System.out.print("Enter a character:");
        Scanner q=new Scanner(System.in);
        char c=q.next().charAt(0);
        System.out.println("Char:"+c);

    }
}