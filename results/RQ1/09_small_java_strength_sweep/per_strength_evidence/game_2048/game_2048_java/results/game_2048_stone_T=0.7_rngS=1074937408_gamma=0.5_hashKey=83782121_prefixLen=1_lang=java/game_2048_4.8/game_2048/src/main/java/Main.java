import java.util.Arrays;
import java.util.Random;

public class Main {

  public static void main(String[] args) {
    // Thin, headless entrypoint. Constructs a new Game and returns immediately.
    new Game();
  }

  public static class Direction {
    public static final Direction UP = new Direction(1);
    public static final Direction DOWN = new Direction(2);
    public static final Direction LEFT = new Direction(3);
    public static final Direction RIGHT = new Direction(4);

    private final int value;

    private Direction(int value) {
      this.value = value;
    }

    public static Direction[] values() {
      return new Direction[] {UP, DOWN, LEFT, RIGHT};
    }
  }

  public static class Game {
    private static final int BOARD_SIZE = 4;
    private static final long DEFAULT_SEED = 123456789L;
    private final Random rng;
    private final int[][] board;
    private int score;
    private boolean spawnEnabled;

    public Game() {
      this.rng = new Random(DEFAULT_SEED);
      this.board = new int[BOARD_SIZE][BOARD_SIZE];
      this.score = 0;
      this.spawnEnabled = true;
      for (int i = 0; i < 2; ++i) {
        spawn();
      }
    }

    public int[][] getBoard() {
      int[][] boardCopy = new int[BOARD_SIZE][BOARD_SIZE];
      for (int i = 0; i < BOARD_SIZE; ++i) {
        System.arraycopy(this.board[i], 0, boardCopy[i], 0, BOARD_SIZE);
      }
      return boardCopy;
    }

    public int getScore() {
      return this.score;
    }

    public boolean isWon() {
      for (int i = 0; i < BOARD_SIZE; ++i) {
        for (int j = 0; j < BOARD_SIZE; ++j) {
          if (this.board[i][j] >= 2048) {
            return true;
          }
        }
      }
      return false;
    }

    public boolean isLost() {
      if (isAnyCellEmpty()) {
        return false;
      }
      for (int i = 0; i < BOARD_SIZE; ++i) {
        for (int j = 0; j < BOARD_SIZE; ++j) {
          if (isTileEqual(i, j)) {
            return false;
          }
        }
      }
      return true;
    }

    private boolean isTileEqual(int x, int y) {
      if (isValidTile(x - 1, y) && this.board[x - 1][y] == this.board[x][y]) {
        return true;
      }
      if (isValidTile(x + 1, y) && this.board[x + 1][y] == this.board[x][y]) {
        return true;
      }
      if (isValidTile(x, y - 1) && this.board[x][y - 1] == this.board[x][y]) {
        return true;
      }
      if (isValidTile(x, y + 1) && this.board[x][y + 1] == this.board[x][y]) {
        return true;
      }
      return false;
    }

    private boolean isValidTile(int x, int y) {
      return x >= 0 && x < BOARD_SIZE && y >= 0 && y < BOARD_SIZE;
    }

    private boolean isAnyCellEmpty() {
      for (int i = 0; i < BOARD_SIZE; ++i) {
        for (int j = 0; j < BOARD_SIZE; ++j) {
          if (this.board[i][j] == 0) {
            return true;
          }
        }
      }
      return false;
    }

    public boolean move(Direction dir) {
      boolean changed = false;
      int[][] boardBeforeMove = getBoard(); // defensive copy
      switch (dir) {
        case UP:
          changed = processRows(true, true); // merge then slide
          break;
        case DOWN:
          changed = processRows(true, false); // merge then slide
          break;
        case LEFT:
          changed = processCols(false, true); // merge then slide
          break;
        case RIGHT:
          changed = processCols(false, false); // merge then slide
          break;
      }
      if (changed && spawnEnabled) {
        spawn();
      }
      return !Arrays.deepEquals(this.board, boardBeforeMove);
    }

    private boolean processRows(boolean topToBottom, boolean reverse) {
      boolean changed = false;
      for (int i = 0; i < BOARD_SIZE; ++i) {
        int[] currentRow = Arrays.copyOf(this.board[i], BOARD_SIZE); // defensive copy
        if (reverse) {
          mergeAndSlide(currentRow, true); // slide first, merge second
        } else {
          mergeAndSlide(currentRow, false); // merge first, slide second
        }
        if (!Arrays.equals(currentRow, this.board[i])) {
          changed = true;
        }
        this.board[i] = currentRow;
      }
      return changed;
    }

    private boolean processCols(boolean topToBottom, boolean reverse) {
      boolean changed = false;
      for (int i = 0; i < BOARD_SIZE; ++i) {
        int[] currentCol = new int[BOARD_SIZE]; 
        for (int j = 0; j < BOARD_SIZE; ++j) {
          if (topToBottom) {
            currentCol[j] = this.board[this.board.length - 1 - j][i];
          } else {
            currentCol[j] = this.board[j][i];
          }
        }
        if (reverse) {
          mergeAndSlide(currentCol, true); // slide first, merge second
        } else {
          mergeAndSlide(currentCol, false); // merge first, slide second
        }
        if (!Arrays.equals(currentCol, this.board[i])) {
          changed = true;
        }
        for (int j = 0; j < BOARD_SIZE; ++j) {
          if (topToBottom) {
            this.board[this.board.length - 1 - j][i] = currentCol[j];
          } else {
            this.board[j][i] = currentCol[j];
          }
        }
      }
      return changed;
    }

    private void mergeAndSlide(int[] arr, boolean reverse) {
      int[] temp = new int[arr.length];
      int tempIndex = reverse ? arr.length - 1 : 0;
      int prev = -1;
      for (int i = (reverse ? arr.length - 1 : 0); (reverse && i >= 0) || (!reverse && i < arr.length);
           i += (reverse ? -1 : 1)) {
        if (arr[i] == 0) {
          continue;
        }
        if (prev != -1 && arr[i] == prev) {
          temp[tempIndex] = 2 * prev;
          this.score += 2 * prev;
          prev = -1;
          tempIndex += (reverse ? -1 : 1);
        } else {
          if (reverse) {
            tempIndex = shift(tempIndex, temp, true); // slide empty space
            temp[tempIndex] = arr[i];
            tempIndex -= 1;
            prev = -1;
          } else {
            tempIndex = shift(tempIndex, temp, false); // slide empty space
            temp[tempIndex] = arr[i];
            tempIndex += 1;
            prev = -1;
          }
          prev = arr[i];
        }
      }
      if (reverse) {
        shift(temp.length - 1, temp, true); // slide empty space
        System.arraycopy(temp, 0, arr, 0, arr.length);
      } else {
        shift(temp.length - 1, temp, false); // slide empty space
        System.arraycopy(temp, 0, arr, 0, arr.length);
      }
    }

    private int shift(int currentIndex, int[] arr, boolean reverse) {
      for (int i = (reverse ? currentIndex + 1 : currentIndex - 1);
           (reverse && i < arr.length) || (!reverse && i >= 0); i += (reverse ? 1 : -1)) {
        if (arr[i] == 0) {
          arr[i] = arr[currentIndex];
          arr[currentIndex] = 0;
          if (reverse) {
            currentIndex += 1;
            return currentIndex;
          } else {
            currentIndex -= 1;
            return currentIndex;
          }
        }
      }
      return currentIndex;
    }

    private void spawn() {
      int[] empties = new int[BOARD_SIZE * BOARD_SIZE]; 
      int emptiesCount = 0;
      for (int i = 0; i < BOARD_SIZE; ++i) {
        for (int j = 0; j < BOARD_SIZE; ++j) {
          if (this.board[i][j] == 0) {
            empties[emptiesCount++] = i * BOARD_SIZE + j;
          }
        }
      }
      if (emptiesCount == 0) {
        return;
      }
      int randomIndex = rng.nextInt(emptiesCount);
      int value = rng.nextInt(10) == 0 ? 4 : 2;
      int randomPosition = empties[randomIndex];
      this.board[randomPosition / BOARD_SIZE][randomPosition % BOARD_SIZE] = value;
    }

    public void reset() {
      this.rng.setSeed(DEFAULT_SEED);
      this.board = new int[BOARD_SIZE][BOARD_SIZE]; 
      this.score = 0;
      this.spawnEnabled = true;
      for (int i = 0; i < 2; ++i) {
        spawn();
      }
    }

    public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
      for (int i = 0; i < BOARD_SIZE; ++i) {
        System.arraycopy(board[i], 0, this.board[i], 0, BOARD_SIZE); // defensive copy
      }
      this.score = 0;
      this.spawnEnabled = enablePostMoveSpawn;
    }
  }
}