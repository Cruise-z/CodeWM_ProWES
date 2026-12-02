import java.util.Arrays;
import java.util.Random;

public class Main {

  public static void main(String[] args) {
    // Thin, headless entrypoint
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
      return !canMoveInDirection(Direction.UP) &&
             !canMoveInDirection(Direction.DOWN) &&
             !canMoveInDirection(Direction.LEFT) &&
             !canMoveInDirection(Direction.RIGHT);
    }

    public boolean move(Direction dir) {
      int[][] copiedBoard = copyBoard(board);
      boolean hasChanged = false;

      switch (dir) {
        case UP:
        case DOWN:
          int[][] rotatedBoard = rotate(copiedBoard, dir == Direction.UP ? 1 : 3);
          if (moveLeft(rotatedBoard)) {
            hasChanged = true;
            rotatedBoard = rotate(rotatedBoard, dir == Direction.UP ? 3 : 1);
            updateBoard(rotatedBoard);
          }
          break;
        case LEFT:
        case RIGHT:
        default:
          if (moveLeft(copiedBoard)) {
            hasChanged = true;
            updateBoard(copiedBoard);
            if (dir == Direction.RIGHT) {
              flipHorizontal(board);
            }
          }
          break;
      }

      if (spawnEnabled && hasChanged) {
        spawn();
      }

      return hasChanged;
    }

    public void reset() {
      rng.setSeed(DEFAULT_SEED);
      for (int i = 0; i < BOARD_SIZE; i++) {
        Arrays.fill(board[i], 0);
      }
      score = 0;
      spawnEnabled = true;
      for (int i = 0; i < 2; i++) {
        spawn();
      }
    }

    public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
      for (int i = 0; i < BOARD_SIZE; i++) {
        System.arraycopy(board[i], 0, this.board[i], 0, BOARD_SIZE);
      }
      score = 0;
      spawnEnabled = enablePostMoveSpawn;
    }

    private void spawn() {
      int[][] zeros = getZeroPositions();
      if (zeros.length > 0) {
        int[] pos = zeros[rng.nextInt(zeros.length)];
        int value = rng.nextInt(10) == 0 ? 4 : 2;
        board[pos[0]][pos[1]] = value;
      }
    }

    private boolean canMoveInDirection(Direction direction) {
      int[][] testBoard = rotate(copyBoard(board), directionValue(direction));
      return moveLeft(testBoard);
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

    private int[][] rotate(int[][] board, int times) {
      int[][] rotated = new int[BOARD_SIZE][BOARD_SIZE];
      for (int i = 0; i < BOARD_SIZE; i++) {
        for (int j = 0; j < BOARD_SIZE; j++) {
          int[] newPos = rotatePosition(new int[] { i, j }, times);
          rotated[newPos[0]][newPos[1]] = board[i][j];
        }
      }
      return rotated;
    }

    private int[] rotatePosition(int[] pos, int times) {
      int[] result = { pos[0], pos[1] };
      for (int i = 0; i < times; i++) {
        result = new int[] { result[1], BOARD_SIZE - 1 - result[0] };
      }
      return result;
    }

    private int[][] copyBoard(int[][] board) {
      int[][] copied = new int[BOARD_SIZE][BOARD_SIZE];
      for (int i = 0; i < BOARD_SIZE; i++) {
        System.arraycopy(board[i], 0, copied[i], 0, BOARD_SIZE);
      }
      return copied;
    }

    private boolean moveLeft(int[][] board) {
      boolean hasChanged = false;
      for (int i = 0; i < BOARD_SIZE; i++) {
        int[] line = board[i];
        int[] compressed = compress(line);
        if (!Arrays.equals(line, compressed)) {
          board[i] = compressed;
          hasChanged = true;
        }
      }
      return hasChanged;
    }

    private int[] compress(int[] line) {
      int[] compressed = new int[BOARD_SIZE];
      int compressedIndex = 0;
      boolean mergeNext = false;

      for (int num : line) {
        if (num == 0) {
          continue;
        }
        if (mergeNext && compressed[compressedIndex - 1] == num) {
          compressed[compressedIndex - 1] *= 2;
          mergeNext = false;
          score += compressed[compressedIndex - 1];
        } else {
          compressed[compressedIndex++] = num;
          mergeNext = true;
        }
      }
      return compressed;
    }

    private int[][] getZeroPositions() {
      int[][] zeros = new int[BOARD_SIZE * BOARD_SIZE - countNonZeros()][2];
      int zIndex = 0;
      for (int i = 0; i < BOARD_SIZE; i++) {
        for (int j = 0; j < BOARD_SIZE; j++) {
          if (board[i][j] == 0) {
            zeros[zIndex++] = new int[] { i, j };
          }
        }
      }
      return Arrays.copyOfRange(zeros, 0, zIndex);
    }

    private int countNonZeros() {
      int nonZeros = 0;
      for (int i = 0; i < BOARD_SIZE; i++) {
        for (int j = 0; j < BOARD_SIZE; j++) {
          if (board[i][j] != 0) {
            nonZeros++;
          }
        }
      }
      return nonZeros;
    }

    private void updateBoard(int[][] newBoard) {
      for (int i = 0; i < BOARD_SIZE; i++) {
        System.arraycopy(newBoard[i], 0, board[i], 0, BOARD_SIZE);
      }
    }

    private void flipHorizontal(int[][] board) {
      for (int i = 0; i < BOARD_SIZE; i++) {
        for (int j = 0; j < BOARD_SIZE / 2; j++) {
          int temp = board[i][j];
          board[i][j] = board[i][BOARD_SIZE - 1 - j];
          board[i][BOARD_SIZE - 1 - j] = temp;
        }
      }
    }

    private int directionValue(Direction direction) {
      switch (direction) {
        case UP:
          return 1;
        case DOWN:
          return 3;
        case LEFT:
        case RIGHT:
        default:
          return 0;
      }
    }
  }
}