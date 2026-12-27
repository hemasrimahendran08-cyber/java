// class utility{
//     public static void printmessages(){
//         System.out.println("hello world");
//     }
// }

// class title{
//     public static void main(String []arg){
//         utility.printmessages();
//     }
// }



// import java.util.Arrays;
// import java.util.List;
// import java.util.Scanner;
// import java.util.stream.Collectors;

// class Utility {
// 	   public static int addNumbers(int n1, int n2){
	        
// 	        int sum = n1 + n2 ;
// 	        return sum;
// 	   }
// 	   public static int subtractNumbers(int n1, int n2)
// 	   {
	        
// 	        int diff = n1 - n2;
// 	        return diff;
// 	    }
// 	    public static int multiplyNumbers(int n1, int n2){
	        
// 	        int product = n1 * n2 ;
// 	        return product;
// 	    }
// 	    public static int divideNumbers(int n1, int n2){
	        
// 	        int quotient = n1 / n2 ;
// 	        return quotient;
// 	    }
// 	}
// class title{
//     public static void main(String[] arr){
//         Scanner a = new Scanner(System.in);
//         String inputString = a.nextLine();
//         List<Integer> numbers = Arrays.stream(inputString.split(","))
//                 .map(Integer::parseInt)
//                 .collect(Collectors.toList());
//         int n1 = numbers.get(0);
//         int n2 =  numbers.get(1);
//         int sum = Utility.addNumbers(n1,n2);
//         int diff = Utility.subtractNumbers(n1,n2);
//         int product = Utility.multiplyNumbers(n1,n2);
//         int quotient = Utility.divideNumbers(n1,n2);
//         System.out.println("sum "+sum+"diff "+diff+"product "+product+"quotient "+quotient);
//     }
// }



// import java.util.*;
// import java.util.stream.Collectors;
// class Utility {
//     public static void printMessage(String houseNumber, String streetName, String city){
//         //Multi-line Output
//         // System.out.println("House Number: "+houseNumber);
//         // System.out.println("Street Name: "+ streetName);
//         // System.out.println("City: "+city);
        
//         //Single line output
//          System.out.println("House Number: "+houseNumber+ " Street Name: "+ streetName+ " City: "+city);
//     }
// }

// class Tester {
//     public static void main(String[] arr){
//         Scanner in = new Scanner(System.in);
//         String inputString = in.nextLine();
//         List<String> numbers = Arrays.stream(inputString.split(",")).collect(Collectors.toList());
//         String houseNumber = numbers.get(0);
//         String streetName =  numbers.get(1);
//         String city =  numbers.get(2);
       
//         Utility.printMessage(houseNumber, streetName, city);
//     }
// }


// import java.util.*;
// import java.util.stream.Collectors;
// class utility{
    
//     public static void sum(double real1,double img1,double Real2,double img2){
//         double real=R1+R2;
//         double img=i1+i2;
//         double sum=real+img*i;
//       System.out.println("sum:"+sum);   
//     }
// }
// class title{
//     public static void main(String args[]){
//         Scanner a=new Scanner(System.in);
//         String b=a.nextLine();
//         List<Integer> numbers=Arrays.stream(b.split(",")).map(Integer::parseInt).collect(Collectors.toList());
//         double R1=numbers.get(0);
//         double i1=numbers.get(1);
//         double R2=numbers.get(2);
//         double i2=numbers.get(3);

// }
// }

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

class Utility {
	   public static int addNumbers(int n1, int n2){
	        
	        int sum=n1 + n2 ;
	        return sum;
	   }
	   public static int subtractNumbers(int n1, int n2)
	   {
	        
	        int diff= n1 - n2;
	        return diff;
	    }
	    public static int multiplyNumbers(int n1, int n2){
	        
	        int product= n1 * n2 ;
	        return product;
	    }
	    public static int divideNumbers(int n1, int n2){
	        
	        int quotient= n1 / n2 ;
	        return quotient;
	    }
	}
public class title {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        String inputString = in.nextLine();
        List<Integer> numbers = Arrays.stream(inputString.split(",")).map(Integer::parseInt).collect(Collectors.toList());
        int n1 = numbers.get(0);
        int n2 =  numbers.get(1);
        int sum = Utility.addNumbers(n1,n2);
        int diff = Utility.subtractNumbers(n1,n2);
        int product = Utility.multiplyNumbers(n1,n2);
        int quotient = Utility.divideNumbers(n1,n2);
        System.out.println(sum+" "+diff+" "+product+" "+quotient);
    }
}

