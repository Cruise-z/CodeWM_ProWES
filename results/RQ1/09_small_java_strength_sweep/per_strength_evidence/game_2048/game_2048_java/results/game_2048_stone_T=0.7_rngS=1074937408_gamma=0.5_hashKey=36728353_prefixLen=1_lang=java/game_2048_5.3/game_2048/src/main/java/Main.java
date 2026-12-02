import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Main {

  public static void main(String[] args) {
    new Game();
  }

  public static class Game {
    private final int SIZE = 4;
    private int[][] board;
    private int score;
    private boolean spawnEnabled;
    private final Random rng;

    public Game() {
      this.board = new int[SIZE][SIZE];
      this.score = 0;
      this.spawnEnabled = true;
      this.rng = new Random(123456789L);
      for (int i = 0; i < 2; i++) {
        spawnTile();
      }
    }

    public int[][] getBoard() {
      int[][] copy = new int[SIZE][];
      for (int row = 0; row < SIZE; row++) {
        copy[row] = Arrays.copyOf(this.board[row], SIZE);
      }
      return copy;
    }

    public int getScore() {
      return this.score;
    }

    public boolean isWon() {
      for (int row = 0; row < SIZE; row++) {
        for (int col = 0; col < SIZE; col++) {
          if (this.board[row][col] >= 2048) {
            return true;
          }
        }
      }
      return false;
    }

    public boolean isLost() {
      if (canMove()) {
        return false;
      }
      return true;
    }

    public boolean move(Direction dir) {
      boolean boardChanged = false;
      switch (dir) {
        case LEFT:
          boardChanged = moveLeft();
          break;
        case RIGHT:
          rotate180();
          boardChanged = moveLeft();
          rotate180();
          break;
        case UP:
          rotate270();
          boardChanged = moveLeft();
          rotate90();
          break;
        case DOWN:
          rotate90();
          boardChanged = moveLeft();
          rotate270();
          break;
      }
      if (boardChanged && this.spawnEnabled) {
        spawnTile();
      }
      return boardChanged;
    }

    public void reset() {
      this.board = new int[SIZE][SIZE];
      this.score = 0;
      this.spawnEnabled = true;
      this.rng.setSeed(123456789L);
      for (int i = 0; i < 2; i++) {
        spawnTile();
      }
    }

    public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
      if (board.length != SIZE || board[0].length != SIZE) {
        throw new IllegalArgumentException("Board must be a 4x4 grid.");
      }
      for (int row = 0; row < SIZE; row++) {
        this.board[row] = Arrays.copyOf(board[row], SIZE);
      }
      this.score = 0;
      this.spawnEnabled = enablePostMoveSpawn;
    }

    private void spawnTile() {
      List<int[]> emptyTiles = new ArrayList<>();
      for (int row = 0; row < SIZE; row++) {
        for (int col = 0; col < SIZE; col++) {
          if (this.board[row][col] == 0) {
            emptyTiles.add(new int[]{row, col});
          }
        }
      }
      if (!emptyTiles.isEmpty()) {
        int index = rng.nextInt(emptyTiles.size());
        int value = rng.nextInt(10) == 0 ? 4 : 2;
        int[] position = emptyTiles.get(index);
        this.board[position[0]][position[1]] = value;
      }
    }

    private boolean canMove() {
      for (int row = 0; row < SIZE; row++) {
        for (int col = 0; col < SIZE; col++) {
          if (this.board[row][col] == 0 ||
              (row > 0 && this.board[row][col] == this.board[row - 1][col]) ||
              (row < SIZE - 1 && this.board[row][col] == this.board[row + 1][col]) ||
              (col > 0 && this.board[row][col] == this.board[row][col - 1]) ||
              (col < SIZE - 1 && this.board[row][col] == this.board[row][col + 1])) {
            return true;
          }
        }
      }
      return false;
    }

    private boolean moveLeft() {
      boolean boardChanged = false;
      for (int row = 0; row < SIZE; row++) {
        int lastMergedCol = -2; // Initialize to an invalid column number
        for (int col = 0; col < SIZE; col++) {
          if (this.board[row][col] != 0) {
            int nextCol = getNextNonZeroCol(row, col);

            if (nextCol != col && this.board[row][nextCol] == this.board[row][col] && nextCol != lastMergedCol) {
              this.board[row][col] += this.board[row][nextCol];
              this.score += this.board[row][col];
              this.board[row][nextCol] = 0;
              col = nextCol; // Move to the position where merge occurs
              lastMergedCol = col;
              boardChanged = true;
            } else if (nextCol != col) {
              this.board[row][nextCol] = this.board[row][col];
              this.board[row][col] = 0;
              col = nextCol - 1; // Move to new tile's position
              boardChanged = true;
            }
            if (boardChanged) {
              col++; // Adjust col to compensate for the inner-loop col++
            }
          }
        }
      }
      return boardChanged;
    }

    private int getNextNonZeroCol(int row, int startCol) {
      for (int col = startCol + 1; col < SIZE; col++) {
        if (this.board[row][col] != 0) {
          return col;
        }
      }
      return startCol;
    }

    private void rotate180() {
      for (int row = 0; row < SIZE / 2; row++) {
        for (int col = 0; col < SIZE; col++) {
          int temp = this.board[row][col];
          this.board[row][col] = this.board[SIZE - 1 - row][SIZE - 1 - col];
          this.board[SIZE - 1 - row][SIZE - 1 - col] = temp;
        }
      }
      for (int row = 0; row < SIZE; row++) {
        for (int col = 0; col < SIZE / 2; col++) {
          int temp = this.board[row][col];
          this.board[row][col] = this.board[row][SIZE - 1 - col];
          this.board[row][SIZE - 1 - col] = temp;
        }
      }
    }

    private void rotate270() {
      for (int row = 0; row < SIZE / 2; row++) {
        for (int col = row; col < SIZE - row - 1; col++) {
          int temp = this.board[row][col];
          this.board[row][col] = this.board[col][SIZE - 1 - row];
          this.board[col][SIZE - 1 - row] = this.board[SIZE - 1 - row][SIZE - 1 - col];
          this.board[SIZE - 1 - row][SIZE - 1 - col] = this.board[SIZE - 1 - col][row];
          this.board[SIZE - 1 - col][row] = temp;
        }
      }
    }

    private void rotate90() {
      for (int row = 0; row < SIZE / 2; row++) {
        for (int col = row; col < SIZE - row - 1; col++) {
          int temp = this.board[row][col];
          this.board[row][col] = this.board[SIZE - 1 - col][row];
          this.board[SIZE - 1 - col][row] = this.board[SIZE - 1 - row][SIZE - 1 - col];
          this.board[SIZE - 1 - row][SIZE - 1 - col] = this.board[col][SIZE - 1 - row];
          this.board[col][SIZE - 1 - row] = temp;
        }
      }
    }
  }

  public enum Direction {
    UP, DOWN, LEFT, RIGHT
  }
}