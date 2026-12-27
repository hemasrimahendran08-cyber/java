import java.util.Scanner;
class narrowingQ{
    public static void main(String []arg){
        System.out.print("Enter a double value:");
        Scanner a=new Scanner(System.in);
        double d=a.nextDouble();
        short n=(short)d;
        byte b=(byte)d;
        float f=(float)d;
        long l=(long)d;
        System.out.println("dounle:"+d);
        System.out.println("short:"+n);
        System.out.println("byte:"+b);
        System.out.println("float:"+f);
        System.out.println("long:"+l);
    }
}