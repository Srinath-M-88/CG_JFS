package Practice;
import java.util.*;
interface Printable {
    String print();    
}
interface Displayable{
    String display();
}

public class Doc implements Printable,Displayable{
    private String content;
    public Doc(String content){
        if(content== null||content.trim().isEmpty()){

            throw new IllegalArgumentException("Content must be non zero");
        }
        this.content= content;
    }
    public String print(){
        return "Print :"+content;
    }
    public String display(){
        return "Display :"+content;
    }

    
}
class Mainx{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String content= scanner.nextLine();
        try{

        
        Doc d= new Doc(content);
        
        System.out.println(d.print());
        System.out.println(d.display());
        }catch(IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
        
    }
}
