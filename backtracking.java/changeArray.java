public class changeArray{
    
    public static void changeArr(int array[],int i,int val) {
        //base case 
        if(i==array.length){
            print(array);
            return;
        }
        //recursion kaam
         array[i]=val;
         changeArr(array, i+1, val+1);// recursion call
         array[i]=array[i]-1;// backtracking Steps' 
    }
    public static void print(int array[]){
        for(int i=0;i<array.length;i++){
            System.out.print(array[i]+" ");
        }
        System.out.println();
    } 
    public static void main(String args[]){
        int array[]= new int[5];
        changeArr(array, 0, 1);
        print(array);
    }
    
}
