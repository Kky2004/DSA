



public class backtrack  {
public static void changeArr(int arr[],int i,int val){
    if(i==arr.length){
        printArr(arr);
        return;
    }
    arr[i]=val;
    changeArr(arr, i+1, val+1);
    arr[i]=arr[i]-2; 
}
public static void printArr(int arr[]){
    for(int i=0;i<arr.length;i++){
        System.out.print(arr[i]);
    }
    System.out.println();
}


// find subset of string
public static void findSubset(String str,StringBuilder ans,int i){
    //base case hit
    if(i==str.length()){
        if(ans.length()==0){
            System.out.println("null");
        } else{
            System.out.println(ans);
            ans.deleteCharAt(ans.length()-1-0);
        }
    return;
    }
    findSubset(str, ans.append(str.charAt(i)), i+1);//for yes choice
    findSubset(str, ans, i+1); // for no choice
}

//find combination of string
public static void findPurmuntation(String str,String ans){
 if(str.length()==0){
    System.out.println(ans);
    return;
 }
    for(int i=0;i<str.length();i++){
      char curr=str.charAt(i);
     String newStr= str.substring(0,i)+str.substring(i+1);
     findPurmuntation(newStr, ans+curr);

    }
}
//Nqueens problem
static int count=0;
public static boolean Nqueens(char board[][],int row ){
    if(row==board.length){
        System.out.println("----chess board---");
        count++;
        // printArray(board);
        return true;
    }
 for(int j=0;j<board.length;j++){
    if(isSafe(board, row, j)){
    board[row][j]='Q';
   if(Nqueens(board, row+1)){
    return true;
   }
    board[row][j]='X';
    }
 }
 return false;
}
public static void printArray(char board[][]){
    for(int i=0;i<board.length;i++){
        for(int j=0;j<board.length;j++){
            System.out.print(board[i][j]+" ");
        }
        System.out.println();
    }
}

 public static boolean  isSafe(char board[][],int row,int col){
    //for checking in vertical up
    for(int i=row-1;i>=0;i--){
        if(board[i][col]=='Q'){
            return false;
        }
    }

    //for checking diagonal left up
    for(int i=row-1,j=col-1;i>=0 && j>=0;i--,j--){
        if(board[i][j]=='Q'){
            return false;
        }
    }
    // for checking diagonal right up
    for(int i=row-1,j=col+1;i>=0 && j<board.length;i--,j++){
        if(board[i][j]=='Q'){
            return false;
        }
    }
    return true;
 }

 //count number of grid ways for reaching from 0 0 to n,m
//time complexity 2^(n+m) 
 public static int gridways(int i,int j,int n,int m){
    if(i==n-1 && j==m-1){
       return 1;
    } else if(i==n || j==m){
        return 0;
    }
    // for right direction
    int w1=gridways(i, j+1, n, m);
    // for down direction 
    int w2=gridways(i+1, j, n, m);
    return w1+w2;
 }

 //sudoku solver
 public static boolean isSafe(int sudoku[][],int row,int col,int digit){
    // for column
    for(int i=0;i<=8;i++){
        if(sudoku[i][col]==digit){
            return false;
        }
    } 
    // for row
    for(int j=0;j>=8;j++){
        if(sudoku[row][j]==digit){
            return false;
        }
    }


    //for grid 3*3
    int sr=(row/3)*3;
    int sc=(col/3)*3;
    for(int i=sr;i<sr+3;i++){
        for(int j=sc;j<sc+3;j++){
            if(sudoku[i][j]==digit){
                return false;
            }
        }
    }

    return true;
 }
 public static boolean sudokuSolver(int sudoku[][],int row,int col){
    if(row==9){
        return true;
    }
    int nextRow=row,nextCol=col+1;
    if(col+1==9){
        nextRow=row+1;
        nextCol=0;
    }
    if(sudoku[row][col]!=0){
        sudokuSolver(sudoku, nextRow, nextCol);
    }
    for(int digit=1;digit<=9;digit++){
        if(isSafe(sudoku,row,col,digit)){
          sudoku[row][col]=digit;
        if(sudokuSolver(sudoku, nextRow, nextCol)){
            return true;
        }
         sudoku[row][col]=0;
        }
       

    }
    return false;
 }
//for print sudoku
public static void printSudoku(int sudoku[][]){
    for(int i=0;i<=8;i++){
        for(int j=0;j<=8;j++){
            System.out.print(sudoku[i][j]+" ");
        }
        System.out.println();
    }
}


// grid ways for rat in maze











    public static void main(String[] args) {
         int arr[]=new int[5];
         int n=2;
         char board[][]=new char[n][n];
          int sudoku[][]={{0,0,8,0,0,0,0,0,0},
          {4,9,0,1,5,7,0,0,2},
          {0,0,3,0,0,4,1,9,0},
         {1,8,5,0,6,0,0,2,0},
         {0,0,0,0,2,0,0,6,0},
         {9,6,0,4,0,5,3,0,0},
         {0,3,0,0,7,2,0,0,4},
         {0,4,9,0,3,0,0,5,7},
         {8,2,7,0,0,9,0,1,3}
    };
 
          for(int i=0;i<board.length;i++){
            for(int j=0;j<board.length;j++){
                board[i][j]='X';
            }
          }
        //  changeArr(arr, 0, 1);
        //  printArr(arr);
        //  String str="abc";
        //  findSubset(str, new StringBuilder(""), 0);
        //  findPurmuntation(str, "");
    //    if(Nqueens(board, 0)){
    //     System.out.println("solution is possible");
    //     printArray(board);
    //    }
    //    else{
    //     System.out.println("solution is not possible");
    //    }
    //     System.out.println("total ways for solving nQueens is "+count);
    //     System.out.println(gridways(0, 0, 3, 3));
         if(sudokuSolver(sudoku, 0, 0)){
            System.out.println("solution exist");
            printSudoku(sudoku);
         }else{
            System.out.println("solution does not exist");
         }
    
    }
    
    
}
