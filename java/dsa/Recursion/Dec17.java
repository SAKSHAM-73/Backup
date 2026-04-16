package DSA.Recursion;

import java.util.ArrayList;

public class Dec17 {
    public static void main(String[] args) {
        //Backtracking
//        Mazedia("",3,3);
        boolean[][] maze={{true,true,true},{true,true,true},{true,true,true},{true,true,true}};
        mazeAllBackTrack("",0,0,maze);


    }

    private static void mazeAllBackTrack(String pro, int r, int c,boolean[][] maze)
    {
        if (r == maze.length-1 && c == maze[0].length-1) {
            System.out.println(pro);
            return;
        }
        if(!maze[r][c])
            return;
        maze[r][c]=false;
        if(c<maze[0].length-1 )
            mazeAllBackTrack(pro+'R',r,c+1,maze);
        if(r<maze.length-1)
            mazeAllBackTrack(pro+'D',r+1,c,maze);
        if(r>0)
            mazeAllBackTrack(pro+'U',r-1,c,maze);
        if(c>0)
            mazeAllBackTrack(pro+'B',r,c-1,maze);

        maze[r][c]=true;
    }
    private static void Maze(String pro, int r, int c)
    {
        if (r == 1 && c == 1) {
            System.out.println(pro);
            return;
        }
        if(c>1)
            Maze(pro+'R',r,c-1);
        if(r>1)
            Maze(pro+'D',r-1,c);
    }
    private static void Mazeobs(String pro,int x,int y, int r, int c,boolean[][] ma)
    {
        if (y == c && x == r) {
            System.out.println(pro);
            return;
        }
        if(y<c && ma[x][y+1])
            Mazeobs(pro+'R',x,y+1,r,c,ma);
        if(x<r && ma[x+1][y])
            Mazeobs(pro+'D',x+1,y,r,c,ma);
    }
    private static void Mazedia(String pro, int r, int c)
    {
        if (r == 1 && c == 1) {
            System.out.println(pro);
            return;
        }

        if(c>1)
            Mazedia(pro+'>',r,c-1);
        if(r>1)
            Mazedia(pro+'V',r-1,c);
        if(r>1 && c>1)
            Mazedia(pro+'D',r-1,c-1);
    }

    private static ArrayList<String> MazeRet(String pro, int r, int c)
    {
        ArrayList<String> temp=new ArrayList<>();
        if (r == 1 && c == 1) {
            temp.add(pro);
            return temp;
        }
        if(c>1){
            temp.addAll(MazeRet(pro+'R',r,c-1));
        }
        if(r>1){
            temp.addAll(MazeRet(pro+'D',r-1,c));
        }
        return temp;
    }
    private static void MazeSelf(String pro, int r, int c) {
        if (r == 1 || c == 1) {
            if (r == 1 && c == 1) {
                System.out.println(pro);
                return;
            }
            if (r == 1)
                MazeSelf(pro + 'R', r, c - 1);
            if (c == 1)
                MazeSelf(pro + 'D', r - 1, c);
            return;
        }
        MazeSelf(pro + 'R', r, c - 1);
        MazeSelf(pro + 'D', r - 1, c);
    }



}


