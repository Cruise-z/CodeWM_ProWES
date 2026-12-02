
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
          incrementHistory();
          if (isGameOver()) {
              winner = currentPlayer;
          } else if (isBoardFull()) {
              draw = true;
          } else {
              currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
          }
          return true;
      }

      private boolean isValidMove(int row, int col) {
          return row >= 0 && row < size && col >= 0 && col < size && board[row][col] == ' ';
      }

      private boolean isGameOver() {
          return checkForWinner();
      }

      private boolean checkForWinner() {
          return checkRows() || checkColumns() || checkDiagonals();
      }

      private boolean checkRows() {
          return checkLines(true, false);
      }

      private boolean checkColumns() {
          return checkLines(false, true);
      }

      private boolean checkDiagonals() {
          return checkLines(true, true) || checkLines(true, false) || checkLines(false, true) || checkLines(false, false);
      }

      private boolean checkLines(boolean rowMajor, boolean ascendingDirection) {
          for (int start = -(size - MIN_SIZE); start <= size - MIN_SIZE; start++) {
              for (int offset = 0; offset + Math.abs(start) < MIN_SIZE; offset++) {
                  int xStart = (ascendingDirection || rowMajor ? (start > 0 ? start + offset : offset) :
                                  (!ascendingDirection || rowMajor ? (start > 0 ? offset + size - start - MIN_SIZE : size - offset - start - MIN_SIZE - 1)
                                                      : (start > 0 ? (offset + size - start - MIN_SIZE - 1) : offset)));
                  int yStart = (ascendingDirection || !rowMajor ? (start > 0 ? (offset + size - start - MIN_SIZE - 1) : size - offset - start - MIN_SIZE - 1)
                                      : (ascendingDirection || rowMajor ? (start > 0 ? (offset + size - start - MIN_SIZE - 1) : size - offset - start - MIN_SIZE - 1)
                                          : (start > 0 ? (start + offset) : offset)));
                  char player = getPlayerAtCoordinates(xStart, yStart);
                  boolean isLineWon = (player != ' ') && countConsecutive(player, xStart, yStart, (rowMajor ? (ascendingDirection ? 1 : 0) : (ascendingDirection ? 1 : 0)),
                          (ascendingDirection || rowMajor ? (ascendingDirection ? 0 : 1) : (ascendingDirection ? (ascendingDirection ? 1 : 0) : (ascendingDirection ? 1 : 0)))) >= MIN_SIZE - 1;
                  if (isLineWon) {
                      return true;
                  }
              }
          }
          return false;
      }

      private boolean isBoardFull() {
          return getHistorySize() == size * size;
      }

      private boolean isWithinBounds(int x, int y) {
          return x >= 0 && x < size && y >= 0 && y < size;
      }

      private int getPlayerAtCoordinates(int xStart, int yStart) {
          return board[xStart][yStart];
      }

      private int countConsecutive(char player, int xStart, int yStart, int xInc, int yInc) {
          int count = 0;
          for (int offset = 0; offset < MIN_SIZE - 1; offset++) {
              if (isWithinBounds(xStart + offset * xInc, yStart + offset * yInc) &&
                  board[xStart + offset * xInc][yStart + offset * yInc] == player) {
                  ++count;
              } else {
                  return count;
              }
          }
          return count;
      }

      private void incrementHistory() {
          ++this.history;
      }

      public int getHistorySize() {
          return this.history;
      }

      public Character getWinner() {
          return this.winner;
      }

      public boolean isDraw() {
          return this.draw;
      }

      public char getCell(int row, int col) {
          return board[row][col];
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
      // No-op main method, performs no IO or side effects.
      System.out.println("No-op main method, performs no IO or side effects.");
    }
}