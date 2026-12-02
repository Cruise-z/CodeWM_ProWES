
public class Main {

  public static class CaroGame {
      private static final int MIN_SIZE = 5; // Minimum board size to achieve a 5-in-a-row win

      private int size;
      private char[][] board;
      private char currentPlayer;
      private Character winner;
      private boolean draw;
      private int history;

      public CaroGame(int size) {
          if (size < MIN_SIZE) {
              throw new IllegalArgumentException("Board size must be at least 5x5 to achieve a 5-in-a-row win");
          }
          this.size = size;
          this.board = new char[size][size];
          initializeBoard();
          this.currentPlayer = 'X';
          this.winner = null;
          this.draw = false;
          this.history = 0;
      }

      private void initializeBoard() {
          for (int i = 0; i < size; i++) {
              for (int j = 0; j < size; j++) {
                  board[i][j] = ' ';
              }
          }
      }

      public int getSize() {
          return this.size;
      }

      public char getCurrentPlayer() {
          return this.currentPlayer;
      }

      public boolean play(int row, int col) {
          if (!isValidMove(row, col)) {
              return false;
          }
          board[row][col] = currentPlayer;
          incrementHistoryAndAlternator(row, col);
          return true;
      }

      private boolean isValidMove(int row, int col) {
          return row >= 0 && row < size && col >= 0 && col < size && board[row][col] == ' '
              && winner == null;
      }

      private void incrementHistoryAndAlternator(int row, int col) {
          history++;
          winner = checkForWinner(row, col);
          if (winner == null) {
              if (isBoardFull()) {
                  draw = true;
              } else {
                  alternatePlayer();
              }
          }
      }

      private boolean isBoardFull() {
          return history == size * size;
      }

      private void alternatePlayer() {
          currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
      }

      private Character checkForWinner(int row, int col) {
          return checkLines(row, col, 1, 0) || checkLines(row, col, 0, 1)
                  || checkLines(row, col, 1, 1) || checkLines(row, col, 1, -1)
                  ? currentPlayer
                  : null;
      }

      private boolean checkLines(int row, int col, int deltaRow, int deltaCol) {
          return countConsecutive(row, col, deltaRow, deltaCol) == 5
                  || countConsecutive(row, col, -deltaRow, -deltaCol) == 4;
      }

      private boolean countConsecutive(int row, int col, int deltaRow, int deltaCol) {
          int count = 0;
          int newRow = row;
          int newCol = col;

          while (isInBounds(newRow, newCol) && board[newRow][newCol] == currentPlayer) {
              count++;
              newRow += deltaRow;
              newCol += deltaCol;
          }
          return count > 4; // Check if there are at least 4 after starting with current move
      }

      private boolean isInBounds(int row, int col) {
          return row >= 0 && row < size && col >= 0 && col < size;
      }

      public Character getWinner() {
          return this.winner;
      }

      public boolean isDraw() {
          return this.draw;
      }

      public char getCell(int row, int col) {
          if (row < 0 || row >= size || col < 0 || col >= size) {
              throw new IndexOutOfBoundsException("Invalid cell indices: row=" + row + ", col=" + col);
          }
          return this.board[row][col];
      }

      public int getHistorySize() {
          return this.history;
      }

      public void reset() {
          initializeBoard();
          this.currentPlayer = 'X';
          this.winner = null;
          this.draw = false;
          this.history = 0;
      }
  }

  public static void main(String[] args) {
      // No-operation demonstration entry point
  }
}