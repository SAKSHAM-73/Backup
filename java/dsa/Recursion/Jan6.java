package DSA.Recursion;

import java.util.Arrays;

public class Jan6 {
    public static void main(String[] args) {
        int[][] sudoku={
                {5, 3, 0, 0, 7, 0, 0, 0, 0},
                {6, 0, 0, 1, 9, 5, 0, 0, 0},
                {0, 9, 8, 0, 0, 0, 0, 6, 7},
                {8, 0, 0, 0, 6, 0, 0, 0, 3},
                {4, 0, 0, 8, 0, 3, 0, 0, 1},
                {7, 0, 0, 0, 2, 0, 0, 0, 6},
                {0, 6, 0, 0, 0, 0, 2, 8, 0},
                {0, 0, 0, 4, 1, 9, 0, 0, 5},
                {0, 0, 0, 0, 8, 0, 0, 7, 9}
        };
//        solve(sudoku);
        System.out.println(solve(sudoku));
        if (solve(sudoku) == true) {
            display(sudoku);
        }
    }
private static int[] blank(int[][] sudoku)
{
    int [] index= {-1,-1};
    for(int a=0;a<9;a++)
    {
        for(int b=0;b<9;b++)
        {
            if(sudoku[a][b]==0)
            {
                index[0]=a;
                index[1]=b;
                return index;
            }
        }
    }
    return index;
}
    private static boolean solve(int[][] sudoku) {
        int i=blank(sudoku)[0];
        int j=blank(sudoku)[1];
        if(i == -1 && j == -1){
//            display(sudoku);
            return true;}
        for (int k = 1; k < 10; k++) {
            if(isSafe(sudoku,i,j,k))
            {
                sudoku[i][j]=k;
                if(solve(sudoku))
                    return true;
                else
                    sudoku[i][j]=0;
            }

        }
        return false;
    }
    private static boolean solveSudoku(int[][] sudoku)
    {
        int n= sudoku.length;
        int row=-1;
        int col=-1;
        boolean emptyleft=true;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if(sudoku[i][j] == 0)
                {
                    row=i;
                    col=j;
                    emptyleft=false;
                    break;
                }
            }
            if (emptyleft== false)
                break;

        }
        if (emptyleft == true)
            return true;

        for (int i = 1; i < 10; i++) {
            if(isSafe(sudoku,row,col,i))
            {
                sudoku[row][col]=i;
                if (solveSudoku(sudoku))
                    return true;
                else{
                    sudoku[row][col]=0;
                }
            }
        }
        return false;
    }

    private static void display(int[][] sudoku) {
        for (int[] row:sudoku) {
            for (int val:row) {
                System.out.print(val+" ");
            }
            System.out.println("");
        }

    }

        private static boolean isSafe(int[][] sudoku, int row, int col, int num) {
            // Check the row
            for (int i = 0; i < 9; i++) {
                if (sudoku[row][i] == num) {
                    return false;
                }
            }
            // Check the column
            for (int i = 0; i < 9; i++) {
                if (sudoku[i][col] == num) {
                    return false;
                }
            }
            // Check the 3x3 subgrid
            int startRow = row - row % 3;
            int startCol = col - col % 3;
            for (int i = startRow; i < startRow + 3; i++) {
                for (int j = startCol; j < startCol + 3; j++) {
                    if (sudoku[i][j] == num) {
                        return false;
                    }
                }
            }
            return true;
        }
}
