import java.util.Scanner;
class narrowing{
    public static void main(String []arg){
    System.out.printf("Enter a double value:");
    Scanner a=new Scanner(System.in);
    double d=a.nextDouble();
    int num=(int)d;
    System.out.println("double:"+d);
    System.out.println("integer:"+num);

}
}