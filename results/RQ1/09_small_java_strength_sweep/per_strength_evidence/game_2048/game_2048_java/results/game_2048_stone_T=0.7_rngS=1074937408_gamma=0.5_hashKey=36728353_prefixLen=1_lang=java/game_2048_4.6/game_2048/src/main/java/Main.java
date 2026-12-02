import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Main {

  public static void main(String[] args) {
    new Game();
  }

  public static class Game {
    private int[][] board;
    private final Random rng;
    private int score;
    private boolean spawnEnabled;

    public Game() {
      this.board = new int[4][4];
      this.rng = new Random(123456789L);
      this.score = 0;
      this.spawnEnabled = true;
      for (int i = 0; i < 2; i++) {
        spawnTile();
      }
    }

    public int[][] getBoard() {
      int[][] boardCopy = new int[4][];
      for (int i = 0; i < 4; i++) {
        boardCopy[i] = Arrays.copyOf(this.board[i], 4);
      }
      return boardCopy;
    }

    public int getScore() {
      return this.score;
    }

    public boolean isWon() {
      for (int[] row : this.board) {
        for (int cell : row) {
          if (cell >= 2048) {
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
      int initialHash = Arrays.deepHashCode(this.board);
      boolean moved = false;

      switch (dir) {
        case LEFT:
          moved = moveLeft();
          break;
        case RIGHT:
          moved = moveRight();
          break;
        case UP:
          moved = moveUp();
          break;
        case DOWN:
          moved = moveDown();
          break;
      }

      if (moved && this.spawnEnabled) {
        spawnTile();
      }

      return Arrays.deepHashCode(this.board) != initialHash;
    }

    public void reset() {
      this.board = new int[4][4];
      this.score = 0;
      this.spawnEnabled = true;
      this.rng.setSeed(123456789L);
      for (int i = 0; i < 2; i++) {
        spawnTile();
      }
    }

    public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
      for (int r = 0; r < 4; r++) {
        System.arraycopy(board[r], 0, this.board[r], 0, 4);
      }
      this.score = 0;
      this.spawnEnabled = enablePostMoveSpawn;
    }

    private void spawnTile() {
      List<int[]> emptyTiles = new ArrayList<>();
      for (int row = 0; row < 4; ++row) {
        for (int col = 0; col < 4; ++col) {
          if (this.board[row][col] == 0) {
            emptyTiles.add(new int[]{row, col});
          }
        }
      }
      if (!emptyTiles.isEmpty()) {
        int idx = rng.nextInt(emptyTiles.size());
        int value = rng.nextInt(10) == 0 ? 4 : 2;
        int[] pos = emptyTiles.get(idx);
        this.board[pos[0]][pos[1]] = value;
      }
    }

    private boolean canMove() {
      for (int row = 0; row < 4; ++row) {
        for (int col = 0; col < 4; ++col) {
          if (this.board[row][col] == 0) {
            return true;
          }
          if (row < 3 && this.board[row][col] == this.board[row + 1][col]) {
            return true;
          }
          if (col < 3 && this.board[row][col] == this.board[row][col + 1]) {
            return true;
          }
        }
      }
      return false;
    }

    private boolean moveLine(int[] line) {
      int lastMergedPosition = -2;
      boolean moved = false;
      for (int curPos = 0; curPos < 4; ++curPos) {
        if (line[curPos] == 0) {
          continue;
        }
        int searchPos = curPos + 1;
        while (searchPos < 4 && line[searchPos] == 0) {
          ++searchPos;
        }
        if (searchPos < 4 && line[curPos] == line[searchPos] && lastMergedPosition != searchPos - 1) {
          line[curPos] += line[searchPos];
          this.score += line[curPos];
          line[searchPos] = 0;
          lastMergedPosition = curPos;
          moved = true;
        } else if (searchPos != curPos + 1) {
          line[curPos + 1] = line[curPos];
          line[curPos] = 0;
          moved = true;
        }
      }
      return moved;
    }

    private boolean moveLines(int[][] lines) {
      boolean moved = false;
      for (int row = 0; row < 4; ++row) {
        moved |= moveLine(lines[row]);
      }
      return moved;
    }

    private boolean transpose() {
      boolean moved = false;
      for (int row = 0; row < 4; ++row) {
        for (int col = row + 1; col < 4; ++col) {
          if (this.board[row][col] != this.board[col][row]) {
            moved = true;
            int temp = this.board[row][col];
            this.board[row][col] = this.board[col][row];
            this.board[col][row] = temp;
          }
        }
      }
      return moved;
    }

    private boolean reverseRows() {
      boolean moved = false;
      for (int row = 0; row < 4; ++row) {
        for (int col = 0; col < 2; ++col) {
          if (this.board[row][col] != this.board[row][3 - col]) {
            moved = true;
            int temp = this.board[row][col];
            this.board[row][col] = this.board[row][3 - col];
            this.board[row][3 - col] = temp;
          }
        }
      }
      return moved;
    }

    private boolean moveLeft() {
      return moveLines(new int[][]{
              this.board[0],
              this.board[1],
              this.board[2],
              this.board[3]
      });
    }

    private boolean moveRight() {
      reverseRows();
      boolean moved = moveLines(new int[][]{
              this.board[0],
              this.board[1],
              this.board[2],
              this.board[3]
      });
      reverseRows();
      return moved;
    }

    private boolean moveUp() {
      transpose();
      boolean moved = moveLines(new int[][]{
              this.board[0],
              this.board[1],
              this.board[2],
              this.board[3]
      });
      transpose();
      return moved;
    }

    private boolean moveDown() {
      transpose();
      reverseRows();
      boolean moved = moveLines(new int[][]{
              this.board[0],
              this.board[1],
              this.board[2],
              this.board[3]
      });
      reverseRows();
      transpose();
      return moved;
    }
  }

  public enum Direction {
    UP, DOWN, LEFT, RIGHT
  }
}