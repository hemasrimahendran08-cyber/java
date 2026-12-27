import java.util.Scanner;
class switchs{
public static void main(String[] args) {
    System.out.print("enter day in numbers:");
    Scanner a=new Scanner(System.in);
    int day=a.nextInt();
    switch (day){
        case 1 -> System.out.println("monday");
        case 2 -> System.out.println("tuesday");
        case 3 -> System.out.println("wednesday");
        case 4 -> System.out.println("thursday");
        case 5 -> System.out.println("friday");
        case 6 -> System.out.println("saturday");
        case 7 -> System.out.println("sunday");
        default -> System.out.println("not a valid");
    }     

}
}
