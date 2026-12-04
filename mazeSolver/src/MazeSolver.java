import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;

class Position{
    int row;
    int column;
    Position(int row, int column){
        this.row = row;
        this.column = column;
    }
}
public class MazeSolver {
    static char[][] maze = new char[21][21];
    
    public static void main(String[] args){
        ArrayList<Position> stack = new ArrayList<>();
        try{
            Scanner input = new Scanner(new File("src/maze.txt"));
            for(int row = 0; row < maze.length; row++){
                char[] line = input.nextLine().toCharArray();
                for(int column = 0; column < line.length; column++){
                    maze[row][column] = line[column];
                    System.out.print(line[column]);
                }
                System.out.println();
            }
            input.close();
        }catch(FileNotFoundException fnf){
            System.out.println("file not found");
        }
        stack.add(new Position(1,1));
        while(true){
            int row = stack.get(stack.size()-1).row;
            int column = stack.get(stack.size()-1).column;
            char sign = maze[row][column];
            if(sign != 'E' && sign != 'S'){
                maze[row][column] = 'V';
            }
            
            if(sign == 'S'){
                break;
            }
            if(maze[row-1][column] == ' ' || maze[row-1][column] == 'S'){
                stack.add(new Position(row-1, column));
                continue;
            }
            else if(maze[row+1][column] == ' ' || maze[row+1][column] == 'S'){
                stack.add(new Position(row+1, column));
                continue;
            }
            else if(maze[row][column-1] == ' ' || maze[row][column-1] == 'S'){
                stack.add(new Position(row, column-1));
                continue;
            }
            else if(maze[row][column+1] == ' ' || maze[row][column+1] == 'S'){
                stack.add(new Position(row, column+1));
                continue;
            }
            else{
                stack.remove(stack.size()-1);
                continue;
            }  
        }
        for(Position pos: stack){
            if(maze[pos.row][pos.column] == 'V'){
                maze[pos.row][pos.column] = 'P';
            }
            
        }
        for(int row = 0; row < maze.length; row++){
            for(int column = 0; column < maze[row].length; column++){
                System.out.print(maze[row][column]+ " ");
            }
            System.out.println();
        }

        
    }
    
}


