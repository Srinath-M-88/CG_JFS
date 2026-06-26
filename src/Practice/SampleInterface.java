package Practice;
import java.util.*;

interface Calculate{
    int Calculate();
}
interface Display{
    int Display();
}

public class SampleInterface implements Calculate,Display{
    private int num;
    public SampleInterface(int num){
        this.num=num;
    }
    public int Calculate(){
        return num*num;
    }
    public int Display(){
        return num;
    }
     
    
}
class Mainy{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int a=scanner.nextInt();
        SampleInterface s = new SampleInterface(a);
        System.out.println(s.Calculate());
        System.out.println(s.Display());
    }
}
