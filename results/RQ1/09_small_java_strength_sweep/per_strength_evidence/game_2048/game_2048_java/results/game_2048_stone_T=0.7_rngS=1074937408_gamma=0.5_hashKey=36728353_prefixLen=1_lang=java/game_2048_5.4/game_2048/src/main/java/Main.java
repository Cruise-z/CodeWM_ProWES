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
        case RIGHT:
          int shiftFactor = dir == Direction.RIGHT ? -1 : 1;
          boardChanged = moveTilesHorizontally(shiftFactor);
          break;
        case UP:
        case DOWN:
          rotateBoardBy90();
          if (moveTilesHorizontally(dir == Direction.DOWN ? -1 : 1)) {
            boardChanged = true;
            rotateBoardBy270();
          } else {
            rotateBoardBy270();
          }
          break;
      }
      if (boardChanged && this.spawnEnabled) {
        spawnTile();
      }
      return boardChanged;
    }

    private boolean canMove() {
      for (int row = 0; row < SIZE; row++) {
        for (int col = 0; col < SIZE; col++) {
          if (this.board[row][col] == 0) {
            return true;
          }
          if ((col < SIZE - 1 && this.board[row][col] == this.board[row][col + 1]) ||
              (row < SIZE - 1 && this.board[row][col] == this.board[row + 1][col])) {
            return true;
          }
        }
      }
      return false;
    }

    private boolean moveTilesHorizontally(int direction) {
      boolean boardChanged = false;
      for (int row = 0; row < SIZE; row++) {
        int lastMergedCol = direction > 0 ? -2 : 3;
        for (int col = 0; col < SIZE; col++) {
          int c = Math.min(Math.abs(col - 3), 3 - Math.abs(col - 3));
          if (this.board[row][c] != 0) {
            int nextCol = getNextNonzeroColumn(row, c, direction, Math.min(Math.abs(col - 3), 3 - Math.abs(col - 3)));
            if (nextCol != col) {
              this.board[row][nextCol] = this.board[row][col];
              this.board[row][col] = 0;
              col += (nextCol - c) * direction;
              boardChanged = true;
            }
            if (nextCol != lastMergedCol && nextCol != 0 && nextCol != SIZE - 1 &&
                this.board[row][nextCol] == this.board[row][nextCol + direction]) {
              this.board[row][nextCol + direction] *= 2;
              this.board[row][nextCol] = 0;
              this.score += this.board[row][nextCol + direction];
              col += (nextCol - c) * direction;
              lastMergedCol = nextCol + direction;
              boardChanged = true;
            }
          }
        }
      }
      return boardChanged;
    }

    private int getNextNonzeroColumn(int row, int start, int direction, int end) {
      for (int col = start + direction; col >= 0 && col < SIZE; col += direction) {
        if (this.board[row][col] != 0) {
          return col;
        }
      }
      return start;
    }

    private void rotateBoardBy270() {
      for (int times = 0; times < 3; times++) {
        rotateBoardBy90();
      }
    }

    private void rotateBoardBy90() {
      int temp;
      for (int row = 0; row < SIZE / 2; row++) {
        for (int col = row; col < SIZE - 1 - row; col++) {
          int lastRow = 3 - row;
          int lastCol = 3 - col;
          
          // Move bottom left element into the top left element
          temp = this.board[lastRow][col];
          this.board[lastRow][col] = this.board[lastCol][lastRow];

          // Move bottom right element into the bottom left element
          this.board[lastCol][lastRow] = this.board[row][lastCol];

          // Move top right element into the bottom right element
          this.board[row][lastCol] = this.board[col][row];

          // Move temporary value into the top right element
          this.board[col][row] = temp;
        }
      }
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
      this.board = Arrays.copyOf(board, this.board.length);
      for (int row = 0; row < this.board.length; row++) {
        this.board[row] = Arrays.copyOf(this.board[row], this.board[row].length);
      }
      this.score = 0;
      this.spawnEnabled = enablePostMoveSpawn;
    }

    private void spawnTile() {
      List<Integer> freePositions = new ArrayList<>();
      for (int row = 0; row < SIZE; row++) {
        for (int col = 0; col < SIZE; col++) {
          if (this.board[row][col] == 0) {
            freePositions.add(row * SIZE + col);
          }
        }
      }
      if (!freePositions.isEmpty()) {
        int spawnIndex = freePositions.get(rng.nextInt(freePositions.size()));
        int spawnTileValue = rng.nextInt(10) == 0 ? 4 : 2;
        this.board[spawnIndex / SIZE][spawnIndex % SIZE] = spawnTileValue;
      }
    }
  }

  public enum Direction {
    UP, DOWN, LEFT, RIGHT
  }
}