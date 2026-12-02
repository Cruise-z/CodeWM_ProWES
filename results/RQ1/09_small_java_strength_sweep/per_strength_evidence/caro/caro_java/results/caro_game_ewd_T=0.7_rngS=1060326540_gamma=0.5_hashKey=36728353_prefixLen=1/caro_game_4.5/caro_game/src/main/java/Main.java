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
          checkWinOrDraw(row, col);
          if (!draw && winner == null) {
              togglePlayer();
          }
          return true;
      }

      public Character getWinner() {
          return winner;
      }

      public boolean isDraw() {
          return draw;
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
          for (int row = 0; row < size; row++) {
              for (int col = 0; col < size; col++) {
                  board[row][col] = ' ';
              }
          }
      }

      private boolean isValidMove(int row, int col) {
          return isValidIndex(row, col) && board[row][col] == ' ' && winner == null;
      }

      private boolean isValidIndex(int row, int col) {
          return row >= 0 && col >= 0 && row < size && col < size;
      }

      private void checkWinOrDraw(int row, int col) {
          if (hasFiveInARow(row, col)) {
              winner = currentPlayer;
              draw = false;
              return;
          }
          draw = isBoardFull() && winner == null;
      }

      private boolean hasFiveInARow(int row, int col) {
          int playerValue = currentPlayer;
          int count;

          // Check horizontal
          count = 0;
          for (int c = 0; c < size; c++) {
              count = board[row][c] == playerValue ? count + 1 : 0;
              if (count == 5) return true;
          }

          // Check vertical
          count = 0;
          for (int r = 0; r < size; r++) {
              count = board[r][col] == playerValue ? count + 1 : 0;
              if (count == 5) return true;
          }

          // Check diagonal (bottom-left to top-right)
          int startRow, startCol;
          startRow = Math.min(Math.max(row + (4 - (row - (col - (4 < size - col - 4) * col % size))), row), size - 5);
          startCol = Math.min(Math.max(col - (4 - (row - (col - (4 < size - col - 4) * col % size))), row), size - 5);
          int end = Math.min(Math.abs(size - Math.min(startRow, startCol)), 5);
          if (end >= 5) {
              for (int d = 0; d < end; d++) {
                  count = board[startRow + d][startCol + d] == playerValue ? count + 1 : 0;
                  if (count == 5) return true;
              }
          }

          // Check diagonal (bottom-right to top-left)
          startRow = Math.min(Math.max(row + (4 - (4 < size - row - 4) * row % size), row), size - 5);
          startCol = Math.min(Math.max(col - (4 < size - (4 < size - col - 4) * col % size), row), size - 5);
          end = Math.min(Math.abs(size - Math.min(startRow, size - startCol - 5)), 5);
          if (end >= 5) {
              for (int d = 0; d < end; d++) {
                  count = board[startRow + d][startCol - d] == playerValue ? count + 1 : 0;
                  if (count == 5) return true;
              }
          }

          return false;
      }

      private boolean isBoardFull() {
          for (int row = 0; row < size; row++) {
              for (int col = 0; col < size; col++) {
                  if (board[row][col] == ' ') {
                      return false;
                  }
              }
          }
          return true;
      }

      private void togglePlayer() {
          if (currentPlayer == 'X') {
              currentPlayer = 'O';
          } else {
              currentPlayer = 'X';
          }
      }
  }
}