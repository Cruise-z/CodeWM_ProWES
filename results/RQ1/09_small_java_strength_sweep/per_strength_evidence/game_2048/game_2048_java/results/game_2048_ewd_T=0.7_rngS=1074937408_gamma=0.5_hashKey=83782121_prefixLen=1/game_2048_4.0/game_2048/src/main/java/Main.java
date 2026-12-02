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
      for (Direction dir : Direction.values()) {
        if (move(dir)) {
          reset();
          return false;
        }
      }
      return !isEmptyCellAvailable();
    }

    public boolean move(Direction dir) {
      boolean hasChanged = false;
      switch (dir) {
        case UP:
          hasChanged = moveUp();
          break;
        case DOWN:
          hasChanged = moveDown();
          break;
        case LEFT:
          hasChanged = moveLeft();
          break;
        case RIGHT:
          hasChanged = moveRight();
          break;
      }
      if (hasChanged && spawnEnabled) {
        spawn();
      }
      return hasChanged;
    }

    public void reset() {
      Arrays.stream(board).forEach(arr -> Arrays.fill(arr, 0));
      score = 0;
      spawnEnabled = true;
      rng.setSeed(DEFAULT_SEED);
      for (int i = 0; i < 2; i++) {
        spawn();
      }
    }

    public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
      this.board = copyBoard(board);
      score = 0;
      spawnEnabled = enablePostMoveSpawn;
    }

    private boolean isEmptyCellAvailable() {
      for (int i = 0; i < BOARD_SIZE; i++) {
        for (int j = 0; j < BOARD_SIZE; j++) {
          if (board[i][j] == 0) {
            return true;
          }
        }
      }
      return false;
    }

    private void spawn() {
      if (!isEmptyCellAvailable()) {
        return;
      }
      int value = rng.nextInt(10) == 0 ? 4 : 2;
      int[] emptyCells = getEmptyCells();
      int randomIndex = rng.nextInt(emptyCells.length);
      board[emptyCells[randomIndex] / BOARD_SIZE][emptyCells[randomIndex] % BOARD_SIZE] = value;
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

    private boolean moveUp() {
      boolean hasChanged = false;
      for (int col = 0; col < BOARD_SIZE; col++) {
        hasChanged |= slideColumn(col, true);
      }
      return hasChanged;
    }

    private boolean moveDown() {
      boolean hasChanged = false;
      for (int col = 0; col < BOARD_SIZE; col++) {
        hasChanged |= slideColumn(col, false);
      }
      return hasChanged;
    }

    private boolean moveLeft() {
      boolean hasChanged = false;
      for (int row = 0; row < BOARD_SIZE; row++) {
        hasChanged |= slideRow(row, true);
      }
      return hasChanged;
    }

    private boolean moveRight() {
      boolean hasChanged = false;
      for (int row = 0; row < BOARD_SIZE; row++) {
        hasChanged |= slideRow(row, false);
      }
      return hasChanged;
    }

    private boolean slideColumn(int column, boolean reverse) {
      boolean hasChanged = false;
      for (int i = (reverse ? BOARD_SIZE - 1 : 0); i >= 0 && i < BOARD_SIZE; i += (reverse ? -1 : 1)) {
        if (board[i][column] == 0) {
          int nonZeroIndex = findNonZeroIndex(i, column, reverse, true);
          if (nonZeroIndex != -1) {
            hasChanged = true;
            board[i][column] = board[nonZeroIndex][column];
            board[nonZeroIndex][column] = 0;
            i += (reverse ? 1 : -1);
          }
        } else {
          int mergeIndex = findNonZeroIndex(i, column, reverse, false);
          if (mergeIndex != -1 && board[i][column] == board[mergeIndex][column]) {
            hasChanged = true;
            score += board[i][column] + board[mergeIndex][column];
            board[i][column] *= 2;
            board[mergeIndex][column] = 0;
            i += (reverse ? 1 : -1);
          }
        }
      }
      return hasChanged;
    }

    private boolean slideRow(int row, boolean reverse) {
      boolean hasChanged = false;
      for (int i = (reverse ? BOARD_SIZE - 1 : 0); i >= 0 && i < BOARD_SIZE; i += (reverse ? -1 : 1)) {
        if (board[row][i] == 0) {
          int nonZeroIndex = findNonZeroIndex(i, row, reverse, true);
          if (nonZeroIndex != -1) {
            hasChanged = true;
            board[row][i] = board[row][nonZeroIndex];
            board[row][nonZeroIndex] = 0;
            i += (reverse ? 1 : -1);
          }
        } else {
          int mergeIndex = findNonZeroIndex(i, row, reverse, false);
          if (mergeIndex != -1 && board[row][i] == board[row][mergeIndex]) {
            hasChanged = true;
            score += board[row][i] + board[row][mergeIndex];
            board[row][i] *= 2;
            board[row][mergeIndex] = 0;
            i += (reverse ? 1 : -1);
          }
        }
      }
      return hasChanged;
    }

    private int findNonZeroIndex(int start, int fixedCoord, boolean reverse, boolean findNonZeroOnly) {
      for (int i = (reverse ? start - 1 : start + 1);
           i >= 0 && i < BOARD_SIZE;
           i += (reverse ? -1 : 1)) {
        if (findNonZeroOnly && board[fixedCoord][(fixedCoord == start) ? i : start] != 0 ||
            !findNonZeroOnly && board[(fixedCoord == start) ? i : start][fixedCoord] != 0) {
          return (fixedCoord == start) ? i : start;
        }
      }
      return -1;
    }

    private int[][] copyBoard(int[][] boardToCopy) {
      int[][] copiedBoard = new int[BOARD_SIZE][BOARD_SIZE];
      for (int i = 0; i < BOARD_SIZE; i++) {
        System.arraycopy(boardToCopy[i], 0, copiedBoard[i], 0, BOARD_SIZE);
      }
      return copiedBoard;
    }
  }
}