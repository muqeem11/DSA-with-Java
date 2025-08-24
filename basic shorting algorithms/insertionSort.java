public class insertionSort {
    public static void insertionsort(int array[]){
        for(int i=1;i<array.length;i++){
            int curr=array[i];
            int prev=i-1;
            //finding out coreact ppos to insert
            while(prev>=0 && array[prev]>curr){
                array[prev+1]=array[prev];
                prev--;

            }
            //insertion
            array[prev+1]=curr;

        }

    }
    public static void printarray(int array[]){
        for(int i=0;i<array.length;i++){
            System.out.print(array[i]+" ");        
        }
        System.out.println();
    }
    public static void main(String aargs[]){
        int array[]={1,2,3,8,5,2,9,7,5,6};
        insertionsort(array);
        printarray(array);

    }
    
}
