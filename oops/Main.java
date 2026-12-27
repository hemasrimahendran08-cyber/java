// class student{
//     String name;
//     int age;
//     void display(){
//         System.out.println("Name:"+name);
//         System.out.println("Age"+age);
//     }
// }
// public class Main{
// public static void main(String []args){
//     student s1=new student();
//     s1.name="hema";
//     s1.age=18;
//     s1.display();
// }
// }

// class student{
//     String name;
//     int age;
//     void setname(String name){
//         this.name=name;
//     }
//     void setage(int age){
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
//     public static void main(String[] args) {
//         student s1=new student();
//         s1.setname("hema");
//         s1.setage(18);
//         System.out.println("Name:"+s1.name);
//         System.out.println("Age:"+s1.age);
             
//     }
//     }

// class student{
//     String name;
//     int age;
//     student(String name,int age){
//         this.name=name;
//         this.age=age;
//     }
//     void display(){
//         System.out.println("Name:"+name);
//         System.out.println("Age:"+age);
//     }

// }
// public class Main{
//     public static void main(String[] args) {
//         student s=new student("hema",18);
//         s.display();
//          }
// }

// class student{
//     student(){
//         System.out.println("constructor class excecuted");
//     }
// }
// public class Main{
// public static void main(String[] args) {
//     student s=new student();

// }
// }

// class animal{
//     void sound(){
//         System.out.println("Animal makes sound");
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
//     void eat(){
//         System.out.println("Animal eats");
//     }
// }
// class dog extends animal{
//     void barks(){
//         System.out.println("dog barks");
//     }
// }
// class puppy extends dog{
//     void weeps(){
//         System.out.println("puppy weeps");
//     }
// }
// public class Main{
//     public static void main(String [] args){
//         puppy p=new puppy();
//         p.eat();
//         p.barks();
//         p.weeps();

//     }
// }

// class Animal{
//     void sound(){
//         System.out.println("Animal makes sound");
//     }
// }
// class dog extends Animal{
//     void barks(){
//         System.out.println("dog barks");
//     }
// }
// class cat extends Animal{
//     void meaw(){
//         System.out.println("cat sounds meaw");
//     }
// }
// public class Main{
//     public static void main(String[] args) {
//        cat c=new cat();
//        c.sound();
//        c.meaw();
//        dog d=new dog();
//        d.sound();
//        d.barks();
//     }}

interface A{
    void diaplayA();
}
interface B{
    void displayB();
}
class Demo implements A,B{
    public void displayA(){
        System.out.println("implements A");
    }
    public void displayB(){
        System.out.println("implements B");
    }
}
public class Main{
    public static void main(String [] args){
        Demo d=new Demo();
        d.displayA();
        d.displayB();
    }
}