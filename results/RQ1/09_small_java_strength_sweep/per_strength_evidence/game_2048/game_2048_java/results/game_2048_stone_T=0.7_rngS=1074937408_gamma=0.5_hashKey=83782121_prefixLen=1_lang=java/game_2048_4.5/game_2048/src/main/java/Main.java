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
          hasChanged = verticalSlide(dir == Direction.DOWN ? -1 : 1);
          break;
        case LEFT:
        case RIGHT:
          hasChanged = horizontalSlide(dir == Direction.RIGHT ? -1 : 1);
          break;
      }

      if (hasChanged) {
        score += calculateMoveScore(board, copiedBoard);
      }

      if (spawnEnabled && hasChanged) {
        spawn();
      }

      return hasChanged;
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
      this.board = copyBoard(board);
      score = 0;
      spawnEnabled = enablePostMoveSpawn;
    }

    private boolean canMoveInDirection(Direction direction) {
      switch (direction) {
        case UP:
        case DOWN:
          return verticalSlideCheck(direction == Direction.DOWN ? -1 : 1);
        case LEFT:
        case RIGHT:
          return horizontalSlideCheck(direction == Direction.RIGHT ? -1 : 1);
      }
      return false;
    }

    private boolean horizontalSlideCheck(int direction) {
      for (int i = 0; i < BOARD_SIZE; i++) {
        for (int j = direction == -1 ? 0 : BOARD_SIZE - 1; direction == -1 ? j < BOARD_SIZE - 1 : j > 0; j += direction) {
          if (board[i][j] == 0 && board[i][j + direction] != 0) {
            return true;
          }
          if (board[i][j] != 0 && board[i][j] == board[i][j + direction]) {
            return true;
          }
        }
      }
      return false;
    }

    private boolean verticalSlideCheck(int direction) {
      for (int i = direction == -1 ? 0 : BOARD_SIZE - 1; direction == -1 ? i < BOARD_SIZE - 1 : i > 0; i += direction) {
        for (int j = 0; j < BOARD_SIZE; j++) {
          if (board[i][j] == 0 && board[i + direction][j] != 0) {
            return true;
          }
          if (board[i][j] != 0 && board[i][j] == board[i + direction][j]) {
            return true;
          }
        }
      }
      return false;
    }

    private boolean horizontalSlide(int direction) {
      boolean hasChanged = false;

      for (int i = 0; i < BOARD_SIZE; i++) {
        int[] line = board[i].clone();
        int[] compressedLine = compress(line, direction);

        if (!Arrays.equals(line, compressedLine)) {
          board[i] = compressedLine;
          hasChanged = true;
        }
      }

      return hasChanged;
    }

    private boolean verticalSlide(int direction) {
      boolean hasChanged = false;

      for (int i = 0; i < BOARD_SIZE; i++) {
        int[] line = new int[BOARD_SIZE];
        for (int j = 0; j < BOARD_SIZE; j++) {
          line[j] = board[j][i];
        }
        int[] compressedLine = compress(line, direction);

        if (!Arrays.equals(line, compressedLine)) {
          hasChanged = true;
          for (int j = 0; j < BOARD_SIZE; j++) {
            board[j][i] = compressedLine[j];
          }
        }
      }

      return hasChanged;
    }

    private int[] compress(int[] line, int direction) {
      int[] result = new int[BOARD_SIZE];
      int[] temp = Arrays.stream(line).filter(x -> x != 0).toArray();

      int resultIndex = direction == -1 ? 0 : BOARD_SIZE - 1;
      for (int i = 0; i < temp.length; ) {
        int value = temp[i];
        int mergeIndex = resultIndex + direction;

        if (mergeIndex >= 0 && mergeIndex < BOARD_SIZE && result[mergeIndex] == temp[i]) {
          result[resultIndex] = value * 2;
          result[mergeIndex] = 0;
          resultIndex += (2 * direction);
          i += 2;
        } else {
          result[resultIndex] = value;
          resultIndex += direction;
          i++;
        }
      }

      return result;
    }

    private void spawn() {
      int[][] emptyCells = getEmptyCells();
      if (emptyCells.length == 0) {
        return;
      }

      int[] position = emptyCells[rng.nextInt(emptyCells.length)];
      int value = rng.nextInt(10) == 0 ? 4 : 2;
      board[position[0]][position[1]] = value;
    }

    private int[][] getEmptyCells() {
      int[][] empties = new int[countEmptyCells()][2];
      int index = 0;

      for (int i = 0; i < BOARD_SIZE; i++) {
        for (int j = 0; j < BOARD_SIZE; j++) {
          if (board[i][j] == 0) {
            empties[index++] = new int[]{i, j};
          }
        }
      }

      return empties;
    }

    private int countEmptyCells() {
      int count = 0;
      for (int i = 0; i < BOARD_SIZE; i++) {
        for (int j = 0; j < BOARD_SIZE; j++) {
          if (board[i][j] == 0) {
            count++;
          }
        }
      }
      return count;
    }

    private boolean isAvailableSpace() {
      return countEmptyCells() > 0;
    }

    private int[][] copyBoard(int[][] source) {
      int[][] destination = new int[source.length][source[0].length];
      for (int i = 0; i < source.length; i++) {
        System.arraycopy(source[i], 0, destination[i], 0, source[i].length);
      }
      return destination;
    }

    private int calculateMoveScore(int[][] newBoard, int[][] oldBoard) {
      int score = 0;
      for (int i = 0; i < BOARD_SIZE; i++) {
        for (int j = 0; j < BOARD_SIZE; j++) {
          if (newBoard[i][j] != oldBoard[i][j] && newBoard[i][j] == (2 * oldBoard[i][j])) {
            score += newBoard[i][j];
          }
        }
      }
      return score;
    }
  }
}