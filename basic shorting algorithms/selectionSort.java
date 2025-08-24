public class selectionSort {
    public static void selectionsort(int array[]){
        for(int i=0;i<array.length;i++){
            int minPos=i;
            for(int j=i+1;j<array.length;j++){
                if(array[minPos]>array[j])
                {
                    minPos=j;
                }
            }
            //swap
            int temp=array[i];
            array[i]=array[minPos];
            array[minPos]=temp;

        }
        
    }
    public static void printarray(int array[]){
        for(int i=0;i<array.length;i++){
            System.out.print(array[i]+" ");
        }
        System.out.println();
    }
    public static void main(String args[]){
        int array[]={1,5,2,5,2,8,3,7,61,0};
     selectionsort(array);
     printarray(array);


    }
    
}
