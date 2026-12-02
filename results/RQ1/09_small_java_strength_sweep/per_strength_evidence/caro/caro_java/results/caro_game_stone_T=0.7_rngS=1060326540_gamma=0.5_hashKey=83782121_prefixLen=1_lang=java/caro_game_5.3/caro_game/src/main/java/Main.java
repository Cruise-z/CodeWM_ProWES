public class Main {

  public static void main(String[] args) {
    // No-operation demonstration entry point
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
      checkWin(row, col);
      if (!isTerminal()) {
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
        throw new IndexOutOfBoundsException("Invalid cell coordinates.");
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
      return winner != null || draw;
    }

    private void checkWin(int row, int col) {
      if (checkDirections(row, col, 1, 0) ||  // Horizontal
          checkDirections(row, col, 0, 1) ||  // Vertical
          checkDirections(row, col, 1, 1) ||  // Diagonal /
          checkDirections(row, col, 1, -1)) {  // Diagonal \
        winner = currentPlayer;
      } else if (history == size * size) {
        draw = true;
      }
    }

    private boolean checkDirections(int row, int col, int dr, int dc) {
      int count = 1;
      for (int i = 1; count < 5 && isValidMove(row + i * dr, col + i * dc) && board[row][col] == board[row + i * dr][col + i * dc]; i++) {
        count++;
      }
      for (int i = 1; count < 5 && isValidMove(row - i * dr, col - i * dc) && board[row][col] == board[row - i * dr][col - i * dc]; i++) {
        count++;
      }
      return count >= 5;
    }

    private boolean isValidMove(int row, int col) {
      return row >= 0 && row < size && col >= 0 && col < size;
    }
  }
}