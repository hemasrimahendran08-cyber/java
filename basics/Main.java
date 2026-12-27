//  class students{
//     private String name;
//     private int age;
//     public void setname(String name){
//         this.name=name;
//     }
//     public void setage(int age){
//         this.age=age;
//     }
//     public String getname(){
//         return name;
//     }
//     public int getage(){
//         return age;
//     }
// }
// public class Main{
//     public static void main(String [] args){
//          students s=new students();
//          s.setname("nithilan");
//          s.setage(17);
//          System.out.println("name:"+s.getname());
//          System.out.println("age:"+s.getage());

// }
// }

// class animal{
//     void sound(){
//         System.out.println("Animal makes sounds");
//     }

// }
// class dog extends animal{
//     void barks(){
//         System.out.println("dog barks");
//     }
// }
// public class Main{
//     public static void main(String []args){
//         dog d=new dog();
//         d.sound();
//         d.barks();
//     }
// }

// class animal{
//     void sound(){
//         System.out.println("Animal makes sounds");
//     }

// }
// class dog extends animal{
//     void barks(){
//         System.out.println("Dog barks");
//     }
// }
// class puppy extends dog{
//     void weeps(){
//         System.out.println("Puppy weeps");
//     }
// }
// public class Main{
//     public static void main(String [] args){
//         puppy p=new puppy();
//         p.sound();
//         p.barks();
//         p.weeps();

//     }
// }

class animal{
    void sound(){
        System.out.println(" animal makes sounds");
    }
}
class dog extends animal{
    void barks(){
        System.out.println("dog barks");
    }
}
class cat extends animal{
    void meaw(){
        System.out.print("cat meaws");
    }
}
public class Main{
    public static void main(String []args){
        dog d=new dog();
        d.sound();
        d.barks();
        cat c=new cat();
        c.sound();
        c.meaw();
    }
}