import java.util.*;

public class spiralMAtrix {

  
    public static void creationMatrix(){
        int matrix[][]= new int[3][3];
        int n=matrix.length,m=matrix[0].length;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                Scanner c= new Scanner(System.in);
                matrix[i][j]= c.nextInt();



            }
        }
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                System.out.print(matrix[i][j]+" ");
            }
            System.out.println();
        }

    } 
    //spiral matrix problem
    public static void main(String args[]){
        int matrix[][]={{ 1,2,3,4},{5,6,7,8,},{9,10,11,12},{13,14,15,16}};
        int n=matrix.length,startRow=0,startcol=0,endRow=n-1,endcol=n-1;
        while(startRow<=endRow &&  startcol<=endcol){
            //top
            for(int i=startcol;i<=endcol;i++){
                System.out.print(matrix[startRow][i]+" ");

            }
            //right
            for(int j=startRow+1;j<=endRow;j++){
                System.out.print(matrix[j][endcol]+" ");
            }
            //BOTTOM
            for(int k=endcol-1;k>=startcol;k--){
                System.out.print(matrix[endRow][k]+" ");
            }
            //left

            for(int l=endRow-1;l>=startRow+1;l--){
                System.out.print(matrix[l][startcol]+" ");
            }
            startRow++;
            startcol++;
            endRow--;
            endcol--;
        }


    


    }
}
