package Practice;
import java.util.Scanner;

public class StringConcat {
    public static void main(String[] args) {
        Scanner scanner= new Scanner(System.in);
        String s1=scanner.nextLine();
        String s2=scanner.nextLine();
        String seperator= scanner.nextLine();
        s1.trim();
        s2.trim();
        System.out.println(s1+seperator+s2);
    }
    
}
