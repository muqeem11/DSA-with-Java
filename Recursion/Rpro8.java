public class Rpro8 {
    public static int lastoccurence(int arr[], int key, int i){
        
        //base case
        if(i==arr.length-1){
            return -1;
            
        }
        // look forword
        int isFound=lastoccurence(arr, key, i+1);
        // compair it self
        if(key==arr[i] && isFound==-1 ){
            return i;
        }
        return isFound;
    }    
    public static void main(String args[]){
    int arr[]={1,2,3,5,8,4,8,5,8}; 
    int key=5,i=0;
   
    System.out.println(lastoccurence(arr, key, i));  
    }
}