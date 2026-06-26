package apnaclg_javaProg.oop;

public class inher {
    public static void main(String[] args) {
      Mammal ele= new Mammal();
      ele.name="Elephant";  
      ele.eat();
      ele.destroy();
      System.out.println(ele.name);
    }
    
}
class Animal{
    String name;
    void eat(){
        System.out.println("Eating");

    }
    void breath(){
        System.out.println("breathing");
    }
}
class Mammal extends Animal{
    int height;
    void destroy(){
        System.out.println("Destroying");
    }
}