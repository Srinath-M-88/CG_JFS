package Practice;

public class Max_array {


    public static void main(String[] args) {
        
        int arr[]= {4,5,3,2,6};
        int max=arr[0];
        for(int i=0;i<arr.length;i++){
            if(arr[i]>max){
                max=arr[i];
            }
            System.err.println(max);
        } 
    
    
    }
    
}
