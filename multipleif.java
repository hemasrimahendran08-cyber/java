import java.util.Scanner;
class multipleif{
    public static void main(String[] args){
    System.out.print("enter age:");
    Scanner a=new Scanner(System.in);
    int age=a.nextInt();


    if(age>=18){
         
         System.out.println("enter yes or no for having licence?");
         Scanner l=new Scanner(System.in);
         String licence=l.next();
         if(licence.equals("yes")){
            System.out.println("Eligible to drive");
        }
        else if(licence.equals("no")){
            System.out.println("take licence first");
        }
       
    }
     else{
        System.out.println("Not eligible to drive");
    }
   
}
}
