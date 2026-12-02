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
      checkWinningCondition(row, col);
      if (!isTerminal()) {
        togglePlayer();
      }
      return true;
    }

    public Character getWinner() {
      return winner;
    }

    public boolean isDraw() {
      return !getBoard().contains(' ') && winner == null;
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

    private boolean checkFiveInARow(char symbol, int startRow, int startCol, int deltaRow, int deltaCol) {
      int consecutiveSymbols = 0;
      for (int i = 0; i < 5; i++) {
        int newRow = startRow + i * deltaRow;
        int newCol = startCol + i * deltaCol;
        if (newRow < 0 || newRow >= size || newCol < 0 || newCol >= size || board[newRow][newCol] != symbol) {
          return false;
        }
      }
      return true;
    }

    private void checkWinningCondition(int row, int col) {
      char symbol = board[row][col];
      for (int i = -4; i <= 0; i++) {
        for (int dir = 0; dir < 4; dir++) {
          int deltaRow = (dir == 0 || dir == 1) ? 0 : (dir == 2) ? -1 : 1;
          int deltaCol = (dir == 0 || dir == 3) ? 0 : (dir == 1) ? -1 : 1;
          if (checkFiveInARow(symbol, row + i * deltaRow, col + i * deltaCol, deltaRow, deltaCol)) {
            winner = Character.valueOf(symbol);
            return;
          }
        }
      }
      draw = (history == size * size && winner == null) ;
    }

  }
}