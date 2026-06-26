package Practice;
import java.util.*;
 class Animale{
    public int getLifespan(){
            return 0;

    }
}
class Elephant extends Animale{
    private int Lifespan;
    public Elephant(int Lifespan){
        this.Lifespan=Lifespan;
    }
    @Override
    public int getLifespan(){
        
        return this.Lifespan;
    }
}

public class InheritenceP {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        
    }
    
}
