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
      for (int r = 0; r < 4; r++) {
        for (int c = 0; c < 4; c++) {
          if (this.board[r][c] == 0) {
            emptyTiles.add(new int[]{r, c});
          }
        }
      }
      if (!emptyTiles.isEmpty()) {
        int idx = rng.nextInt(emptyTiles.size());
        int value = (rng.nextInt(10) == 0) ? 4 : 2;
        int[] pos = emptyTiles.get(idx);
        this.board[pos[0]][pos[1]] = value;
      }
    }

    private boolean canMove() {
      for (int r = 0; r < 4; r++) {
        for (int c = 0; c < 4; c++) {
          if (this.board[r][c] == 0) {
            return true;
          }
          if (r < 3 && this.board[r][c] == this.board[r + 1][c]) {
            return true;
          }
          if (c < 3 && this.board[r][c] == this.board[r][c + 1]) {
            return true;
          }
        }
      }
      return false;
    }

    private boolean mergeLine(int[] line) {
      boolean merged = false;
      int lastMergedPos = -2; // Initialize to an invalid position
      for (int j = 0; j < 3; j++) {
        if (line[j] != 0 && line[j] == line[j + 1] && lastMergedPos != j) {
          line[j] *= 2;
          line[j + 1] = 0;
          score += line[j];
          merged = true;
          lastMergedPos = j + 1; // Prevent merging the newly formed tile in this pass
        }
      }
      return merged;
    }

    private boolean shiftLineRight(int[] line) {
      boolean moved = false;
      for (int j = 3; j > 0; j--) {
        if (line[j] == 0 && line[j - 1] != 0) {
          line[j] = line[j - 1];
          line[j - 1] = 0;
          moved = true;
        }
      }
      return moved;
    }

    private boolean shiftLineLeft(int[] line) {
      boolean moved = false;
      for (int j = 0; j < 3; j++) {
        if (line[j] == 0 && line[j + 1] != 0) {
          line[j] = line[j + 1];
          line[j + 1] = 0;
          moved = true;
        }
      }
      return moved;
    }

    private boolean moveLineRight(int[] line) {
      boolean moved = false;
      boolean merged = false;
      do {
        moved |= shiftLineRight(line);
        merged |= mergeLine(line);
        moved |= shiftLineRight(line);
      } while (moved || merged);
      return moved || merged;
    }

    private boolean moveLineLeft(int[] line) {
      boolean moved = false;
      boolean merged = false;
      do {
        moved |= shiftLineLeft(line);
        merged |= mergeLine(line);
        moved |= shiftLineLeft(line);
      } while (moved || merged);
      return moved || merged;
    }

    private boolean moveLeft() {
      boolean moved = false;
      for (int r = 0; r < 4; r++) {
        moved |= moveLineLeft(this.board[r]);
      }
      return moved;
    }

    private boolean moveRight() {
      boolean moved = false;
      for (int r = 0; r < 4; r++) {
        moved |= moveLineRight(this.board[r]);
      }
      return moved;
    }

    private boolean moveUp() {
      boolean moved = false;
      for (int c = 0; c < 4; c++) {
        int[] col = new int[4];
        for (int r = 0; r < 4; r++) {
          col[r] = this.board[r][c];
        }
        boolean movedOrMerged = moveLineLeft(col);
        if (movedOrMerged) {
          moved = true;
        }
        for (int r = 0; r < 4; r++) {
          this.board[r][c] = col[r];
        }
      }
      return moved;
    }

    private boolean moveDown() {
      boolean moved = false;
      for (int c = 0; c < 4; c++) {
        int[] col = new int[4];
        for (int r = 0; r < 4; r++) {
          col[r] = this.board[r][c];
        }
        boolean movedOrMerged = moveLineRight(col);
        if (movedOrMerged) {
          moved = true;
        }
        for (int r = 0; r < 4; r++) {
          this.board[r][c] = col[r];
        }
      }
      return moved;
    }
  }

  public enum Direction {
    UP,
    DOWN,
    LEFT,
    RIGHT
  }
}