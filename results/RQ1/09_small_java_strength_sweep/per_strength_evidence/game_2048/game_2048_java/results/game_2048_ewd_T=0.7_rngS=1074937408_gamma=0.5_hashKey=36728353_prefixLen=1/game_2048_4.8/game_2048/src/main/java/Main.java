import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

## src/main/java/Main.java
public class Main {

    ## Public static nested type: Direction
    public enum Direction { UP, DOWN, LEFT, RIGHT }

    ## Public static nested type: Game
    public static class Game {

        private final int BOARD_SIZE = 4;
        private final long DEFAULT_SEED = 123456789L;
        private final Random rng = new Random(DEFAULT_SEED);
        
        private final int[][] board = new int[BOARD_SIZE][BOARD_SIZE];
        private int score;
        private boolean spawnEnabled;
  
        ## A02 Constructor
        public Game() {
            score = 0;
            spawnEnabled = true;
            spawnTile();
            spawnTile();
        }

        ## A04 Getter for board
        public int[][] getBoard() {
            int[][] boardCopy = new int[BOARD_SIZE][BOARD_SIZE];
            for (int i = 0; i < BOARD_SIZE; i++) {
                System.arraycopy(board[i], 0, boardCopy[i], 0, BOARD_SIZE);
            }
            return boardCopy;
        }

        ## A05 Getter for score 
        public int getScore() {
            return score;
        }

        ## A06 Win check 
        public boolean isWon() {
            for (int row = 0; row < BOARD_SIZE; ++row) {
                for (int col = 0; col < BOARD_SIZE; ++col) {
                     if(board[row][col] == 2048) return true; 
                 }
             }
             return false;
        }  

        ## A07 Loss check 
        public boolean isLost() {            
            for (int row = 0; row < BOARD_SIZE; ++row) {               
                for (int col = 0; col < BOARD_SIZE-1; ++col){             
                     int currTile = board[row][col];                     
                      if(currTile==board[row][col+1]) return false;
                 }
             }

             // Transpose matrix for column-wise check 
              int[][] tempBoard = new int[BOARD_SIZE][BOARD_SIZE]; 
              for (int row = 0; row < BOARD_SIZE; ++row) {              
                 System.arraycopy(board[row], 0, tempBoard[row], 0, BOARD_SIZE);
              }
              for (int row = 0; row < BOARD_SIZE-1; ++row) {              
                 for (int col = 0; col < BOARD_SIZE; ++col){             
                     int currTile = board[row][col];                     
                      if(currTile==board[row+1][col]) return false;
                 }
             }

             // Check for any empty cell 
            for (int row = 0; row < BOARD_SIZE; ++row) {               
                for (int col = 0; col < BOARD_SIZE-1; ++col){             
                     int currTile = board[row][col];                     
                      if(currTile==0) return false;
                 }
             }

             // No empty cell and no adjacent same value
             // Hence game is lost
             return true; 

        }  

        ## A08 Apply a move 
        public boolean move(Direction dir) {            
            if(dir == Direction.RIGHT || dir == Direction.DOWN) {     
               transposeBoardIfVerticalMove(dir);                   
               reflectBoardIfHorizontalRight();             
            }  

             // Move logic, compress and merge tiles to left  
            List<List<Integer>> rowsList = new ArrayList<>(); 
            for(int row=0; row< BOARD_SIZE;++row){                 
              rowsList.add(processOneRow(row));                  
              }  

             // Update the board with new processed rows 
              for(int row=0; row< BOARD_SIZE;++row){                 
              for(int column=0; column< BOARD_SIZE;++column){                 
              board[row][column]=rowsList.get(row).get(column);
              }  
            }  

             // Reverse transformations if done earlier 
              if(dir == Direction.RIGHT || dir == Direction.DOWN) {     
               reflectBoardIfHorizontalRight();           
               transposeBoardIfVerticalMove(dir);                   
            }  

             // If board changed during move 
              for(List<Integer> newRow:rowsList){
                  if(Arrays.stream(newRow.toArray(new Integer[]{}))
                          .anyMatch(i -> (Integer)i!=0))
                  return true;            
             }

             // Spawn new tile if board changed
             if(spawnEnabled){
              spawnTile();  
            }  

             // If no tiles spawned or no movement happened 
              for(List<Integer> newRow:rowsList){
                  if(Arrays.stream(newRow.toArray(new Integer[]{}))
                          .anyMatch(i -> (Integer)i!=0))
                  return true;            
             }

             // No tile movement occurred 
              return false;
            
        }  

        ## A10 Set board fixture and spawn toggle
       public  void setBoardFixture(int[][] board, boolean spawnEnabled){
           for(int row=0;row < BOARD_SIZE;++row){
              System.arraycopy(board[row], 0, this.board[row], 0, this.board.length);
           }

           score = 0;          
          this.spawnEnabled=spawnEnabled;
            
        }  

        ## Reset board and state
         public  void reset(){         
           score=0;          
          Arrays.fill(board,new int[board.length]);       
          rng.setSeed(DEFAULT_SEED);          
          spawnTile();
          spawnTile();
        }  

        ## Private method to spawn tiles based on probability 4 with prob. 0.1 else 2 
       private void spawnTile(){
          int value =  rng.nextInt(10)==9  ? 4:  2 ; 
          int freePositionIndex = rng.nextInt(countFreeSpaces());
          int indexTracker = 0;

          int  x=0,y=0;

          while(indexTracker <= freePositionIndex ){
              x= (int)Math.floorDiv(indexTracker , board.length);
              y=((indexTracker)%board.length);

              if(board[x][y] == 0) {     
                   if(indexTracker == freePositionIndex) break;      
                   ++indexTracker;             
              } else {          
                indexTracker++;      
              }          
          }

          if(freePositionIndex <=countFreeSpaces()) board[x][y] = value ; 
         
        }  

        ## Private method to find total number of empty cells on board  
         private int countFreeSpaces(){
          int freeCount=0;          
          for(int i=0;i < BOARD_SIZE;++i){
              for(int j =0;j< BOARD_SIZE;++j) {     
                   if(board[i][j]==0) {     
                       freeCount++;
                  } 
              }
            }  
            return freeCount;          
        }  

        ## Private method to compress and merge tiles to left 
          private List<Integer> processOneRow(int row){
            List<Integer> nonZeroTiles = new ArrayList<>(); 
            for(Integer value:board[row]){                
                 if(value > 0) nonZeroTiles.add(value);
            }  

             // Compressed row with no zero tiles  
            List<Integer> mergedRow=new ArrayList<>(); 
            for(Integer value:nonZeroTiles){
                 if(!mergedRow.isEmpty() && 
                     mergedRow.get( mergedRow.size() -1 ) ==value)
                    {             
                     int lastTilePos = mergedRow.size() -1 ;           
                       int lastTileValue = mergedRow.remove(lastTilePos);

                      value += lastTileValue;                 
                      score += lastTileValue;                 
                      lastTilePos--;             
                  }

                  mergedRow.add(value);

            }  

             // Pads zero to end of the row making size equal to original row length   
             while( mergedRow.size()  != board.length) {              
              mergedRow.add(0);
            }  

             // Final processed/compressed row with tiles to left  
            return new ArrayList<>(mergedRow);
           
        }  

        ## Private method to reflect board horizontally  
        private void reflectBoardIfHorizontalRight(){
          int  temp;
            for(int row=0;row < BOARD_SIZE;++row){       
              for(int column=0;column <= Math.floorDiv(BOARD_SIZE,2) ; ++column){       
              int mirroredCellPos= board.length-column-1;            
            temp= board[row][column];
              board[row][column]=board[row][mirroredCellPos];
              board[row][mirroredCellPos]= temp;
            }  
            }  
        }  

        ## Private method to Transpose a board to convert vertical moves to horizontal ones 
       private void transposeBoardIfVerticalMove(Direction dir){         
          if(dir == Direction.UP) return;    
          int  temp;
            for(int row=0;row < BOARD_SIZE;++row){       
              for(int column=row+1;column < BOARD_SIZE;++column){       
              int mirroredCellPos= board.length-column-1;            
            temp= board[row][column];
              board[row][column]=board[column][row];
              board[column][row]= temp;
            }  
            }  
        }  
    }


    ## A01 Headless Entry point 
     public  static void main(String... args){         
        new Game();
     }  
}