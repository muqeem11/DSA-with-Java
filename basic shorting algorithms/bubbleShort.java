public class bubbleShort {
    public static void bubblesort(int array[]){
        for(int turn=0;turn<array.length-1;turn++){
            for(int i=0;i<array.length-1-turn;i++){
                if(array[i]>array[i+1]){
                int temp=array[i];
                array[i]=array[i+1];
                array[i+1]=temp;

               }
             }
        }

    }
    public static void printArry(int array[]){
        for(int i=0;i<array.length;i++){
            System.out.print(array[i]+" ");
        }
        System.out.println();
    }
    public static void main(String args[]){
        int array[]={1,5,2,3,8,9,4,6,7};
        bubblesort(array);
        printArry(array);

        
    }
    
}
