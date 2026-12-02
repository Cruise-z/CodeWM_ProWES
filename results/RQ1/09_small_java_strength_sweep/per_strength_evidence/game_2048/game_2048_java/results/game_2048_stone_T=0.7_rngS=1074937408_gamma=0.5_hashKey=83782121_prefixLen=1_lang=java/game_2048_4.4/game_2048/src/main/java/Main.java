import java.util.Arrays;
import java.util.Random;

public class Main {

  public static void main(String[] args) {
    // Thin, headless entrypoint
    new Game();
  }

  public static class Direction {
    public static final Direction UP = new Direction(0);
    public static final Direction DOWN = new Direction(1);
    public static final Direction LEFT = new Direction(2);
    public static final Direction RIGHT = new Direction(3);

    private final int value;

    private Direction(int value) {
      this.value = value;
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
      rng = new Random(DEFAULT_SEED);
      board = new int[BOARD_SIZE][BOARD_SIZE];
      score = 0;
      spawnEnabled = true;
      for (int i = 0; i < 2; i++) {
        spawn();
      }
    }

    public int[][] getBoard() {
      return copyBoard(board);
    }

    public int getScore() {
      return score;
    }

    public boolean isWon() {
      for (int i = 0; i < BOARD_SIZE; i++) {
        for (int j = 0; j < BOARD_SIZE; j++) {
          if (board[i][j] >= 2048) {
            return true;
          }
        }
      }
      return false;
    }

    public boolean isLost() {
      if (isAvailableSpace()) {
        return false;
      }
      for (int i = 0; i < BOARD_SIZE; i++) {
        for (int j = 0; j < BOARD_SIZE - 1; j++) {
          if (board[i][j] == board[i][j + 1] || board[j][i] == board[j + 1][i]) {
            return false;
          }
        }
      }
      return true;
    }

    public boolean move(Direction dir) {
      boolean changed = false;
      switch (dir.value) {
        case 0:
          changed = moveUp();
          break;
        case 1:
          changed = moveDown();
          break;
        case 2:
          changed = moveLeft();
          break;
        case 3:
          changed = moveRight();
          break;
        default:
          throw new IllegalArgumentException("Invalid direction");
      }
      if (changed && spawnEnabled) {
        spawn();
      }
      return changed;
    }

    public void reset() {
      rng.setSeed(DEFAULT_SEED);
      Arrays.stream(board).forEach(arr -> Arrays.fill(arr, 0));
      score = 0;
      spawnEnabled = true;
      for (int i = 0; i < 2; i++) {
        spawn();
      }
    }

    public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
      if (board.length != BOARD_SIZE || board[0].length != BOARD_SIZE) {
        throw new IllegalArgumentException("Invalid board dimensions");
      }
      for (int i = 0; i < BOARD_SIZE; i++) {
        System.arraycopy(board[i], 0, this.board[i], 0, BOARD_SIZE);
      }
      score = 0;
      this.spawnEnabled = enablePostMoveSpawn;
    }

    private void spawn() {
      int value = rng.nextInt(10) == 0 ? 4 : 2;
      int[] emptyCells = getEmptyCells();
      if (emptyCells.length > 0) {
        int index = rng.nextInt(emptyCells.length);
        int cellIndex = emptyCells[index];
        board[cellIndex / BOARD_SIZE][cellIndex % BOARD_SIZE] = value;
      }
    }

    private int[] getEmptyCells() {
      int[] result = new int[BOARD_SIZE * BOARD_SIZE];
      int count = 0;
      for (int i = 0; i < BOARD_SIZE; i++) {
        for (int j = 0; j < BOARD_SIZE; j++) {
          if (board[i][j] == 0) {
            result[count++] = i * BOARD_SIZE + j;
          }
        }
      }
      return Arrays.copyOfRange(result, 0, count);
    }

    private boolean isAvailableSpace() {
      for (int i = 0; i < BOARD_SIZE; i++) {
        for (int j = 0; j < BOARD_SIZE; j++) {
          if (board[i][j] == 0) {
            return true;
          }
        }
      }
      return false;
    }

    private boolean moveUp() {
      boolean changed = false;
      for (int col = 0; col < BOARD_SIZE; col++) {
        int[] column = new int[BOARD_SIZE];
        int destIndex = 0;
        for (int row = 0; row < BOARD_SIZE; row++) {
          if (board[row][col] != 0) {
            column[destIndex++] = board[row][col];
          }
        }
        for (int i = 0; i < BOARD_SIZE - 1; i++) {
          if (column[i] == column[i + 1] && column[i] != 0) {
            column[i] *= 2;
            column[i + 1] = 0;
            score += column[i];
            i++;
          }
        }
        for (int i = 0; i < BOARD_SIZE; i++) {
          if (board[i][col] != column[i]) {
            changed = true;
            board[i][col] = column[i];
          }
        }
      }
      return changed;
    }

    private boolean moveDown() {
      boolean changed = false;
      for (int col = 0; col < BOARD_SIZE; col++) {
        int[] column = new int[BOARD_SIZE];
        int destIndex = BOARD_SIZE - 1;
        for (int row = BOARD_SIZE - 1; row >= 0; row--) {
          if (board[row][col] != 0) {
            column[destIndex--] = board[row][col];
          }
        }
        for (int i = BOARD_SIZE - 1; i > 0; i--) {
          if (column[i] == column[i - 1] && column[i] != 0) {
            column[i] *= 2;
            column[i - 1] = 0;
            score += column[i];
            i--;
          }
        }
        for (int i = 0; i < BOARD_SIZE; i++) {
          if (board[BOARD_SIZE - 1 - i][col] != column[i]) {
            changed = true;
            board[BOARD_SIZE - 1 - i][col] = column[i];
          }
        }
      }
      return changed;
    }

    private boolean moveLeft() {
      boolean changed = false;
      for (int row = 0; row < BOARD_SIZE; row++) {
        int[] line = new int[BOARD_SIZE];
        int destIndex = 0;
        for (int col = 0; col < BOARD_SIZE; col++) {
          if (board[row][col] != 0) {
            line[destIndex++] = board[row][col];
          }
        }
        for (int i = 0; i < BOARD_SIZE - 1; i++) {
          if (line[i] == line[i + 1] && line[i] != 0) {
            line[i] *= 2;
            line[i + 1] = 0;
            score += line[i];
            i++;
          }
        }
        for (int i = 0; i < BOARD_SIZE; i++) {
          if (board[row][i] != line[i]) {
            changed = true;
            board[row][i] = line[i];
          }
        }
      }
      return changed;
    }

    private boolean moveRight() {
      boolean changed = false;
      for (int row = 0; row < BOARD_SIZE; row++) {
        int[] line = new int[BOARD_SIZE];
        int destIndex = BOARD_SIZE - 1;
        for (int col = BOARD_SIZE - 1; col >= 0; col--) {
          if (board[row][col] != 0) {
            line[destIndex--] = board[row][col];
          }
        }
        for (int i = BOARD_SIZE - 1; i > 0; i--) {
          if (line[i] == line[i - 1] && line[i] != 0) {
            line[i] *= 2;
            line[i - 1] = 0;
            score += line[i];
            i--;
          }
        }
        for (int i = 0; i < BOARD_SIZE; i++) {
          if (board[row][BOARD_SIZE - 1 - i] != line[i]) {
            changed = true;
            board[row][BOARD_SIZE - 1 - i] = line[i];
          }
        }
      }
      return changed;
    }

    private int[][] copyBoard(int[][] source) {
      int[][] destination = new int[source.length][source[0].length];
      for (int i = 0; i < source.length; i++) {
        System.arraycopy(source[i], 0, destination[i], 0, source[i].length);
      }
      return destination;
    }
  }
}