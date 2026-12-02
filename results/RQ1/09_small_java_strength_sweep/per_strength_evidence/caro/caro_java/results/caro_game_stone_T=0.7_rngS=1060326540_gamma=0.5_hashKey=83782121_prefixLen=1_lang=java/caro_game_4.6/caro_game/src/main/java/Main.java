public class Main {

  public static void main(String[] args) {
    // No-op demonstration; may run future non-IO, non-persistent state actions.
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
        throw new IllegalArgumentException("Board size must be greater than 0.");
      }
      this.size = size;
      this.board = new char[size][size];
      for (int i = 0; i < size; ++i) {
        for (int j = 0; j < size; ++j) {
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
      if (row < 0 || row >= size || col < 0 || col >= size || board[row][col] != ' ' || winner != null || draw) {
        return false;
      }
      board[row][col] = currentPlayer;
      history++;
      checkWin(row, col);
      if (winner == null) {
        checkDraw();
      }
      if (winner == null && !draw) {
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
      if (row < 0 || row >= size || col < 0 || col >= size) {
        throw new IndexOutOfBoundsException();
      }
      return board[row][col];
    }

    public int getHistorySize() {
      return history;
    }

    public void reset() {
      for (int i = 0; i < size; ++i) {
        for (int j = 0; j < size; ++j) {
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

    private void checkWin(int row, int col) {
      if (checkDirection(row, col, 1, 0) ||  // Horizontal
          checkDirection(row, col, 0, 1) ||  // Vertical
          checkDirection(row, col, 1, 1) ||  // Diagonal /
          checkDirection(row, col, 1, -1)) { // Diagonal \  
          winner = Character.valueOf(currentPlayer);
      }
    }

    private boolean checkDirection(int row, int col, int dr, int dc) {
      int count = 1;  // Count the starting cell
      int newRow, newCol;

      newRow = row - dr;
      newCol = col - dc;
      while (newRow >= 0 && newRow < size && newCol >= 0 && newCol < size && board[newRow][newCol] == currentPlayer) {
        count++;
        newRow -= dr;
        newCol -= dc;
      }

      newRow = row + dr;
      newCol = col + dc;
      while (newRow >= 0 && newRow < size && newCol >= 0 && newCol < size && board[newRow][newCol] == currentPlayer) {
        count++;
        newRow += dr;
        newCol += dc;
      }

      return count >= 5;
    }

    private void checkDraw() {
      draw = history == size * size;
    }
  }
}