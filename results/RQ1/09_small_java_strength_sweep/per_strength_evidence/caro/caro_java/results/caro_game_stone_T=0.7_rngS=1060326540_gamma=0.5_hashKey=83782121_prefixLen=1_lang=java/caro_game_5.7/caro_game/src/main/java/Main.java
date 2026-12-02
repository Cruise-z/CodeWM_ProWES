public class Main {

  public static void main(String[] args) {
    // No-operation demonstration entry-point
  }

  public static class CaroGame {
    private int size;
    private char[][] board;
    private char currentPlayer;
    private Character winner;
    private boolean draw;
    private int history;

    public CaroGame(int size) {
      if (size < 1) {
        throw new IllegalArgumentException("Size must be greater than 0.");
      }
      this.size = size;
      this.board = new char[size][size];
      for (int i = 0; i < size; i++) {
        for (int j = 0; j < size; j++) {
          board[i][j] = ' ';
        }
      }
      this.currentPlayer = 'X';
      this.winner = null;
      this.draw = false;
      this.history = 0;
    }

    public int getSize() {
      return size;
    }

    public char getCurrentPlayer() {
      return currentPlayer;
    }

    public boolean play(int row, int col) {
      if (row < 0 || row >= size || col < 0 || col >= size || board[row][col] != ' ' || isTerminal()) {
        return false;
      }
      board[row][col] = currentPlayer;
      history++;
      checkForWinner(row, col);
      if (!isTerminal()) {
        togglePlayer();
      }
      return true;
    }

    public Character getWinner() {
      return winner;
    }

    public boolean isDraw() {
      return !getWinner().equals(null) && isBoardFull();
    }

    public char getCell(int row, int col) {
      if (row < 0 || row >= size || col < 0 || col >= size) {
        throw new IndexOutOfBoundsException();
      }
      return board[row][col];
    }

    public int getHistorySize() {
      return history;
    }

    public void reset() {
      for (int i = 0; i < size; i++) {
        for (int j = 0; j < size; j++) {
          board[i][j] = ' ';
        }
      }
      currentPlayer = 'X';
      winner = null;
      draw = false;
      history = 0;
    }

    private void togglePlayer() {
      currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
    }

    private boolean isTerminal() {
      return winner != null || isDraw();
    }

    private boolean isBoardFull() {
      return history == size * size;
    }

    private void checkForWinner(int row, int col) {
      if (checkWinningCondition(board, row, col, 0, 1) ||  // Horizontal
          checkWinningCondition(board, row, col, 1, 0) ||  // Vertical
          checkWinningCondition(board, row, col, 1, 1) ||  // Diagonal /
          checkWinningCondition(board, row, col, 1, -1)) { // Anti-diagonal \
        winner = currentPlayer;
      }
    }

    private boolean checkWinningCondition(char[][] board, int startX, int startY, int dx, int dy) {
      int consecutiveCount = 0;
      for (int d = 0; d < 5; d++) {
        int x = startX + d * dx;
        int y = startY + d * dy;
        if (isValidPosition(x, y) && board[x][y] == currentPlayer) {
          consecutiveCount++;
          if (consecutiveCount == 5) {
            return true;
          }
        } else {
          consecutiveCount = 0;
        }
      }
      return false;
    }

    private boolean isValidPosition(int x, int y) {
      return x >= 0 && x < size && y >= 0 && y < size;
    }
  }
}