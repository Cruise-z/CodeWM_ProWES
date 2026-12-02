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
      for (int i = 0; i < 2; ++i) {
        spawn();
      }
    }

    public int[][] getBoard() {
      int[][] boardCopy = new int[BOARD_SIZE][BOARD_SIZE];
      for (int i = 0; i < BOARD_SIZE; ++i) {
        System.arraycopy(board[i], 0, boardCopy[i], 0, BOARD_SIZE);
      }
      return boardCopy;
    }

    public int getScore() {
      return score;
    }

    public boolean isWon() {
      for (int i = 0; i < BOARD_SIZE; ++i) {
        for (int j = 0; j < BOARD_SIZE; ++j) {
          if (board[i][j] >= 2048) {
            return true;
          }
        }
      }
      return false;
    }

    public boolean isLost() {
      if (containsZero() || canMergeHorizontallyOrVertically()) {
        return false;
      }
      return true;
    }

    public boolean move(Direction dir) {
      boolean changed = false;
      switch (dir.value) {
        case 1:
          changed = moveUp();
          break;
        case 2:
          changed = moveDown();
          break;
        case 3:
          changed = moveLeft();
          break;
        case 4:
          changed = moveRight();
          break;
        default:
          throw new IllegalArgumentException("Invalid Direction");
      }
      if (changed && spawnEnabled) {
        spawn();
      }
      return changed;
    }

    public void reset() {
      rng.setSeed(DEFAULT_SEED);
      for (int i = 0; i < BOARD_SIZE; ++i) {
        Arrays.fill(board[i], 0);
      }
      score = 0;
      spawnEnabled = true;
      for (int i = 0; i < 2; ++i) {
        spawn();
      }
    }

    public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
      if (board.length != BOARD_SIZE || board[0].length != BOARD_SIZE) {
        throw new IllegalArgumentException("Invalid board dimensions");
      }
      for (int i = 0; i < BOARD_SIZE; ++i) {
        System.arraycopy(board[i], 0, this.board[i], 0, BOARD_SIZE);
      }
      score = 0;
      this.spawnEnabled = enablePostMoveSpawn;
    }

    private void spawn() {
      int value = rng.nextInt(10) == 0 ? 4 : 2;
      int[] emptyCells = new int[BOARD_SIZE * BOARD_SIZE];
      int emptyCount = 0;
      for (int i = 0; i < BOARD_SIZE; ++i) {
        for (int j = 0; j < BOARD_SIZE; ++j) {
          if (board[i][j] == 0) {
            emptyCells[emptyCount++] = i * BOARD_SIZE + j;
          }
        }
      }
      if (emptyCount == 0) {
        return;
      }
      int cell = emptyCells[rng.nextInt(emptyCount)];
      board[cell / BOARD_SIZE][cell % BOARD_SIZE] = value;
    }

    private boolean containsZero() {
      for (int i = 0; i < BOARD_SIZE; ++i) {
        for (int j = 0; j < BOARD_SIZE; ++j) {
          if (board[i][j] == 0) {
            return true;
          }
        }
      }
      return false;
    }

    private boolean canMergeHorizontallyOrVertically() {
      for (int i = 0; i < BOARD_SIZE; ++i) {
        for (int j = 0; j < BOARD_SIZE - 1; ++j) {
          if (board[i][j] == board[i][j + 1] || board[j][i] == board[j + 1][i]) {
            return true;
          }
        }
      }
      return false;
    }

    private boolean moveUp() {
      boolean changed = false;
      for (int i = 0; i < BOARD_SIZE; ++i) {
        int[] line = new int[BOARD_SIZE];
        int lineIndex = 0;
        for (int j = 0; j < BOARD_SIZE; ++j) {
          if (board[j][i] != 0) {
            line[lineIndex++] = board[j][i];
          }
        }
        int[] compressedLine = compressAndMerge(line);
        for (int j = 0; j < BOARD_SIZE; ++j) {
          if (board[j][i] != compressedLine[j]) {
            changed = true;
            board[j][i] = compressedLine[j];
          }
        }
      }
      return changed;
    }

    private boolean moveDown() {
      boolean changed = false;
      for (int i = 0; i < BOARD_SIZE; ++i) {
        int[] line = new int[BOARD_SIZE];
        int lineIndex = 0;
        for (int j = BOARD_SIZE - 1; j >= 0; --j) {
          if (board[j][i] != 0) {
            line[lineIndex++] = board[j][i];
          }
        }
        int[] compressedLine = reverse(compressAndMerge(reverse(line)));
        for (int j = 0; j < BOARD_SIZE; ++j) {
          if (board[j][i] != compressedLine[j]) {
            changed = true;
            board[j][i] = compressedLine[j];
          }
        }
      }
      return changed;
    }

    private boolean moveLeft() {
      boolean changed = false;
      for (int i = 0; i < BOARD_SIZE; ++i) {
        int[] line = new int[BOARD_SIZE];
        int lineIndex = 0;
        for (int j = 0; j < BOARD_SIZE; ++j) {
          if (board[i][j] != 0) {
            line[lineIndex++] = board[i][j];
          }
        }
        int[] compressedLine = compressAndMerge(line);
        for (int j = 0; j < BOARD_SIZE; ++j) {
          if (board[i][j] != compressedLine[j]) {
            changed = true;
            board[i][j] = compressedLine[j];
          }
        }
      }
      return changed;
    }

    private boolean moveRight() {
      boolean changed = false;
      for (int i = 0; i < BOARD_SIZE; ++i) {
        int[] line = new int[BOARD_SIZE];
        int lineIndex = 0;
        for (int j = BOARD_SIZE - 1; j >= 0; --j) {
          if (board[i][j] != 0) {
            line[lineIndex++] = board[i][j];
          }
        }
        int[] compressedLine = reverse(compressAndMerge(reverse(line)));
        for (int j = 0; j < BOARD_SIZE; ++j) {
          if (board[i][j] != compressedLine[j]) {
            changed = true;
            board[i][j] = compressedLine[j];
          }
        }
      }
      return changed;
    }

    private int[] compressAndMerge(int[] line) {
      int[] result = new int[BOARD_SIZE];
      int resultIndex = 0;
      for (int i = 0; i < BOARD_SIZE; ++i) {
        if (line[i] != 0) {
          if (resultIndex > 0 && result[resultIndex - 1] == line[i]) {
            score += (result[--resultIndex] *= 2);
          } else {
            result[resultIndex++] = line[i];
          }
        }
      }
      return result;
    }

    private int[] reverse(int[] line) {
      int[] reversed = new int[BOARD_SIZE];
      for (int i = 0; i < BOARD_SIZE; ++i) {
        reversed[BOARD_SIZE - 1 - i] = line[i];
      }
      return reversed;
    }
  }
}