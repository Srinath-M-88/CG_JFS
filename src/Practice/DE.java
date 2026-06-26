package Practice;
import java.util.*;

import java.util.Locale.Category;

final class DE {

    String category;
    DE(String category){
        this.category= category;
    }
   public String getValue(){
    if(category.equals("Novel")){
        return "Story";

    }
    else return "comedy";

   }
   public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    String category= scanner.nextLine();
    DE de= new DE(category);
    System.out.println(de.getValue());
   }

    
}
