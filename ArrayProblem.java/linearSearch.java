
public class linearSearch {
    public static int  search(int number[], int key){
        for(int i=0;i<=number.length-1;i++){
            if(number[i]==key){
                return i;
            }
        }
        return -1;

    }
    public static void main(String args[]){
        int number[]={1,3,5,9,12,123,4,55,66};
        int key=55;
        System.out.println("number is found at index-> "+search(number, key));


        }
         
    }
