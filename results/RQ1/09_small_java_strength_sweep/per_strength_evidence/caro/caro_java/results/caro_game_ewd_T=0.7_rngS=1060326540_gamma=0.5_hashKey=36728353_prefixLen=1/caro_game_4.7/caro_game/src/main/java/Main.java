public class Main {

  public static void main(String[] args) {
      // No-op demonstration or setup
  }

  public static class CaroGame {
      private final int size;
      private final char[][] board;
      private char currentPlayer;
      private Character winner;
      private boolean draw;
      private int historySize;

      public CaroGame(int size) {
          if (size < 1) {
              throw new IllegalArgumentException("Board size must be greater than 0");
          }
          this.size = size;
          this.board = new char[size][size];
          initializeBoard();
          this.currentPlayer = 'X';
          this.winner = null;
          this.draw = false;
          this.historySize = 0;
      }

      public int getSize() {
          return size;
      }

      public char getCurrentPlayer() {
          return currentPlayer;
      }

      public boolean play(int row, int col) {
          if (!isValidMove(row, col)) {
              return false;
          }
          board[row][col] = currentPlayer;
          historySize++;
          if (checkWin(row, col)) {
              winner = currentPlayer;
              draw = false;
              return true;
          }
          if (isDraw()) {
              draw = true;
              return true;
          }
          togglePlayer();
          return true;
      }

      public Character getWinner() {
          return winner;
      }

      public boolean isDraw() {
          return !winnerPresent() && boardIsFull();
      }

      public char getCell(int row, int col) {
          if (!isValidIndex(row, col)) {
              throw new IndexOutOfBoundsException("Index out of bounds");
          }
          return board[row][col];
      }

      public int getHistorySize() {
          return historySize;
      }

      public void reset() {
          initializeBoard();
          currentPlayer = 'X';
          winner = null;
          draw = false;
          historySize = 0;
      }

      private void initializeBoard() {
          for (int row = 0; row < size; ++row) {
              for (int col = 0; col < size; ++col) {
                  board[row][col] = ' ';
              }
          }
      }

      private boolean isValidMove(int row, int col) {
          return isValidIndex(row, col) && board[row][col] == ' ' && !winnerPresent();
      }

      private boolean isValidIndex(int row, int col) {
          return row >= 0 && col >= 0 && row < size && col < size;
      }

      private boolean checkWin(int row, int col) {
          char symbol = board[row][col];
          if (symbol != currentPlayer) return false;
          
          if(checkDirection(row, col, -1, 0) ||
             checkDirection(row, col, -1, -1)||
             checkDirection(row, col, -1, +1)||
             checkDirection(row, col, 0, -1)) {
               return true;    
          }
          
          return false;
      }

      private boolean checkDirection(int row, int col, int dRow, int dCol) {
          int directionCount = 0;

          int tempRow, tempCol;
          
          directionCount += findConsecutiveInDirection(row + dRow, col + dCol, -dRow, -dCol);
          
          directionCount += findConsecutiveInDirection(row + (-dRow), col + (-dCol), dRow, dCol);
          
          directionCount++; // Count the current stone as well

          if(directionCount >= 5){
              return true;    
          }
          
          return false;
          
       }

       private int findConsecutiveInDirection(int row, int col, int dRow, int dCol) {
           int directionCount = 0;

          while (isValidIndex(row + (directionCount) * dRow, 
                                col + (directionCount) * dCol) &&
                 board[(int) row][(int) col] == 
                 board[(int) row + (int) dRow + (int) dCol * directionCount][
                 (int) col + (int) dCol + (int) dRow * directionCount]) {

              directionCount++;
          }

          directionCount--;

          if(board[row][col]!='X'&&
             board[row][col]!='O'){
               return 0;    
          }

          if(board[row][col]!=board[row +
                                     dRow + 
                                     dCol * directionCount][col +
                                                           dCol + 
                                                            dRow * directionCount]){

               return 0;    
          }

          if(board[row][col]!='X'&&
             board[row][col]!='O'){
               return 0;    
          }

          if(board[row][col]!='X'&&
             board[row][col]!='O'){
               return 0;    
          }
          
          return (int) Math.min(4, directionCount);

       }

      private boolean winnerPresent() {
          return winner != null;
      }

      private boolean boardIsFull() {
          return historySize == size * size;
      }

      private void togglePlayer() {
          if (!winnerPresent()) {
              currentPlayer = currentPlayer == 'X' ? 'O' : 'X';
          }
      }

  }
}