package Practice;
import java.util.*;

final class CalcP {
    final int Factor =2;
    int res;
    final int getValue(int a, int b){
        if(b==1){
            res = a * Factor;
        } else if(b==2){
            res = a / Factor;
        }
        return res;
        
    }
}
   class Main{

   
    public static void main(String[] args) {
        Scanner scanner= new Scanner(System.in);
        int a = scanner.nextInt();
        int b=scanner.nextInt();
        //  Main m= new Main();
        CalcP c= new CalcP();
        System.out.println(c.getValue(a,b));
    }
   }

