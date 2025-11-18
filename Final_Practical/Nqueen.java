//package Final_Practical;

public class Nqueen {
    private static int n;
    private static char[][] board;
    private static int solution;

    public static void main(String[] args){
        n=4;
        solution =0;
        if(n<=0){
            System.out.println("Invalid input");
            return;
        }
        if(n==2 || n==3 ){
            System.out.println("No solutionss");
            return;
        }
        board = new char[n][n];
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                board[i][j]='.';
            }
        }
        solveNQueen(0);
        System.out.println("Total no of solutions: "+solution);
    }
    private static void solveNQueen(int row){
        if(row==n){
            System.out.println("solution #"+(solution + 1));
            printBoard();
            solution++;
            return;
        }
        for(int col=0;col<n;col++){
            if(isSafe(row,col)){
                board[row][col]='Q';
                solveNQueen(row+1);
                board[row][col]='.';//backtrack
                //System.out.println("Backtracking from row"+row+", col "+col);
                //printBoard();        
            }
        }
    }
    private static void printBoard(){
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                System.out.print(board[i][j]+" ");
            }
            System.out.println();
        }
        System.out.println("-------------------------");
    }

    private static boolean isSafe(int row, int col){
        for(int i=0;i<row;i++){
            if(board[i][col]=='Q') return false;
        }
        for(int i=row-1,j=col-1 ; i>=0 && j>=0 ; i--,j--){
            if(board[i][col]=='Q') return false;
        }
        for(int i=row-1, j=col+1 ; i>=0 && j<n ; i--,j++){
            if(board[i][col]=='Q') return false;
        }
        return true;
    }
}
