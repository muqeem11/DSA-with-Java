public class practicsQus {
    // arrange dec by bubble sort
    public static void bubbleShort(int array[]){
      for(int turn=0;turn<array.length-1;turn++){
        for(int i=0;i<array.length-1-turn;i++){
            if(array[i]<array[i+1]){
                int temp=array[i];
                array[i]=array[i+1];
                array[i+1]=temp;

            }

        }
      }
    }
    // decsending order by selection sort
    public static void selectionsort(int array[]){
        for(int i=0;i<array.length-1;i++){
            int maxPos=i;
            for(int j=i+1;j<array.length;j++){
                if(array[maxPos]<array[j]){
                    maxPos=j;
                }
            }
            int temp=array[i];
            array[i]=array[maxPos];
            array[maxPos]=temp;
        }

    }
    public static void insertionSort(int array[]){
        for(int i=1;i<array.length;i++){
            int curr=array[i];
            int prev=i-1;
            while (prev>=0 && array[prev]<curr) {

                array[prev+1]=array[prev];
                prev--;
                
            }
            array[prev+1]=curr;
        }
    }
 public static void print(int array[]){
        for(int i=0;i<array.length-1;i++){
            System.out.print(array[i]);
        }
    }
 public static void main(String args[]){
    int array[]={3,6,2,1,8,7,4,5,3,1};
   insertionSort(array);
    print(array);

 }   
}
