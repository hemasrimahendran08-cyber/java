// class methods{
//     static void welcome(){
//         System.out.println("Welcome");
//     }
//     public static void main(String[]args){
//         welcome();
//     }
// }

//  class methods{
//      static void greet(String name){
//          System.out.println("hello "+name);
//      }
//      public static void main(String[]args){
//          greet("hema");
//      }
// }

//  class methods{
//      static int getnumber(){
//          return 100;
//      }
//      public static void main(String[]args){
//          int x=getnumber();
//          System.out.println(x);
//      }
// }

// class methods{
//     static int sum(int a,int b){
//         return a+b;
//     }
//     public static void main(String[] args) {
//         int result= sum(10,20);
//         System.out.println(result); 
//     }
//     }

// class methods{
//     static int square(int n){
//         return n*n;
//     }
//     public static void main(String[]args){
//         int result=square(5);
//         System.out.println("Square of number is:"+result);
//     }
// }

// class methods{
//     static void display(){
//         System.out.println("hello hema");
//     }
//     public static void main(String[] args) {
//         display();    
//     }
// }

class methods{
    void display(){
        System.out.println("nonstatic method");
    }
    public static void main(String[] args) {
        methods obj=new methods();
        obj.display();
    }
    }




