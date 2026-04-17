public class Matrices {

//searching element  in matrix
    public static boolean SearchElement(int matrix[][],int key){
     for(int i=0;i<matrix.length;i++){
        for(int j=0;j<matrix[0].length;j++){
            if(matrix[i][j]==key){
                System.out.println("found at cell:("+i+","+j+")");
                return true;
            }

        }

     }
     System.out.println("key not found");
     return false;
    }

    //finding smallest or largest element
    public static void checkElement(int matrix[][]){
        int largest=Integer.MIN_VALUE;
        int smallest=Integer.MAX_VALUE;
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[0].length;j++){
            largest=Math.max(largest,matrix[i][j]);
            smallest=Math.min(smallest,matrix[i][j]);
            }
        }
        System.out.println("largest element is:"+largest);
        System.out.println("smallest element is:"+smallest);
    }


    //spiral matrix
    public static void spiralmatrix(int arr[][]){
        int startRow=0;
        int endRow=arr.length-1;
        int startCol=0;
        int endCol=arr[0].length-1;

        while(startRow<=endRow && startCol<=endCol){
        // for top
        for(int j=startCol;j<=endCol;j++){
            System.out.print(arr[startRow][j]+" ");
        }
        //for right
        for(int i=startRow+1;i<=endRow;i++){
            System.out.print(arr[i][endCol]+" ");
        }
        //for down

        for(int j=endCol-1;j>=startCol;j--){
            if(startRow==endRow){
                break;
            }
          System.out.print(arr[endRow][j]+" ");

        }
        //for left
        for(int i=endRow-1;i>=startRow+1;i--){
            if(startCol==endCol){
                break;
            }
            System.out.print(arr[i][startCol]+" ");
        }
        startRow++;
        startCol++;
        endRow--;
        endCol--;
    }
    }

    //diagonal sum
public static void diagonalSum(int matrix[][]){
    int sum=0;
    for(int i=0;i<matrix.length;i++){
        //for primary diagonal
        sum+=matrix[i][i];

        //for secondary diagonal
        if(i!=matrix.length-1-i){
            sum+=matrix[i][matrix.length-i-1];
        }
    }
    System.out.println(sum);

}

// search in sorted array
public static boolean staircaseSearch(int matrix[][],int key){
    int row = 0, col = matrix[0].length-1;

    while(row<=matrix.length-1 && col>=0){
        if(matrix[row][col]==key){
            System.out.print("key found at index : ("+row+","+col+")");
            return true;
        }
        else if(key<matrix[row][col]){
            col--;
        }
        else{
            row++;
        }
    }
    System.out.print("key not found");
    return false;

}

//transpose of matrix
public static void checkTranspose(int matrix[][]){
    int row=matrix.length;
    int col=matrix[0].length;
    int[][] transpose=new int[col][row];
    for(int i=0;i<matrix.length;i++){
        for(int j=0;j<matrix[0].length;j++){
            transpose[j][i]=matrix[i][j];
            //for non square matrix
            // if(i!=j){
            //     int temp=matrix[i][j];
            //     matrix[i][j]=matrix[j][i];
            //     matrix[j][i]=temp;

            // }     
               }
    }
    for (int i = 0; i < transpose.length; i++) {
        for(int j=0;j<transpose[0].length;j++){
            System.out.print(transpose[i][j]+" ");
        }
        System.out.println();
    }
}

    public static void main(String[] args) {
        // int matrix[][]=new int[3][3];
        // int n=matrix.length;
        // int m=matrix[0].length;
        // Scanner sc=new Scanner(System.in);
        // for(int i=0;i<n;i++){
        //     for(int j=0;j<m;j++){
        //         matrix[i][j]=sc.nextInt();
        //     }
        // }
            int matrix[][]={{10,20,30,40},{15,25,35,45}};
            checkTranspose(matrix);
        //      System.out.println();
        // for(int i=0;i<matrix.length;i++){
        //     for(int j=0;j<matrix[0].length;j++){
        //         System.out.print(matrix[i][j]+" "); 
        //     }
        //     System.out.println();
        // }

    //     SearchElement(matrix, 5);
    //     checkElement(matrix);

    // int arr[][]={{1,2,3,4,5},{6,7,8,9,10},{11,12,13,14,15},{16,17,18,19,20},{21,22,23,24,25}};
    // spiralmatrix(arr);


    // diagonalSum(matrix);
    // staircaseSearch(matrix, 33);
  
    }
    
    
    
}
