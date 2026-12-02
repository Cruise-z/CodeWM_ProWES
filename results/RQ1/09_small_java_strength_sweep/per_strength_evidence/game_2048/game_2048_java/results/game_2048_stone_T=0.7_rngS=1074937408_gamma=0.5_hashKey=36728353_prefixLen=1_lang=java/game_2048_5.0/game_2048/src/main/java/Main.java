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
      spawnTile();
      spawnTile();
    }

    public int[][] getBoard() {
      int[][] boardCopy = new int[SIZE][SIZE];
      for (int i = 0; i < SIZE; i++) {
        System.arraycopy(board[i], 0, boardCopy[i], 0, SIZE);
      }
      return boardCopy;
    }

    public int getScore() {
      return score;
    }

    public boolean isWon() {
      for (int[] row : board) {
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
      if (boardChanged && spawnEnabled) {
        spawnTile();
      }
      return boardChanged;
    }

    private boolean moveLeft() {
      boolean boardChanged = false;
      for (int row = 0; row < SIZE; row++) {
        List<Integer> newRow = new ArrayList<>();
        for (int col = 0; col < SIZE; col++) {
          if (board[row][col] != 0) {
            newRow.add(board[row][col]);
            if (newRow.size() > 1 && newRow.get(newRow.size() - 1).equals(newRow.get(newRow.size() - 2))) {
              int mergedValue = newRow.remove(newRow.size() - 1) * 2;
              newRow.set(newRow.size() - 1, mergedValue);
              score += mergedValue;
            }
          }
        }
        while (newRow.size() < SIZE) {
          newRow.add(0);
        }
        if (!newRow.equals(Arrays.asList(Arrays.stream(board[row]).boxed().toArray(Integer[]::new)))) {
          boardChanged = true;
        }
        for (int col = 0; col < SIZE; col++) {
          board[row][col] = newRow.get(col);
        }
      }
      return boardChanged;
    }

    private void reset() {
      this.board = new int[SIZE][SIZE];
      this.score = 0;
      this.spawnEnabled = true;
      this.rng.setSeed(123456789L);
      spawnTile();
      spawnTile();
    }

    public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
      for (int row = 0; row < SIZE; row++) {
        System.arraycopy(board[row], 0, this.board[row], 0, SIZE);
      }
      this.score = 0;
      this.spawnEnabled = enablePostMoveSpawn;
    }

    private void spawnTile() {
      List<int[]> emptyTiles = new ArrayList<>();
      for (int row = 0; row < SIZE; row++) {
        for (int col = 0; col < SIZE; col++) {
          if (board[row][col] == 0) {
            emptyTiles.add(new int[]{row, col});
          }
        }
      }
      if (!emptyTiles.isEmpty()) {
        int index = rng.nextInt(emptyTiles.size());
        int value = rng.nextInt(10) == 0 ? 4 : 2;
        int[] position = emptyTiles.get(index);
        board[position[0]][position[1]] = value;
      }
    }

    private void rotate90() {
      int[][] rotated = new int[SIZE][SIZE];
      for (int row = 0; row < SIZE; row++) {
        for (int col = 0; col < SIZE; col++) {
          rotated[col][SIZE - 1 - row] = board[row][col];
        }
      }
      board = rotated;
    }

    private void rotate180() {
      for (int row = 0; row < SIZE / 2; row++) {
        for (int col = 0; col < SIZE; col++) {
          int temp = board[row][col];
          board[row][col] = board[SIZE - 1 - row][SIZE - 1 - col];
          board[SIZE - 1 - row][SIZE - 1 - col] = temp;
        }
      }
    }

    private void rotate270() {
      int[][] rotated = new int[SIZE][SIZE];
      for (int row = 0; row < SIZE; row++) {
        for (int col = 0; col < SIZE; col++) {
          rotated[SIZE - 1 - col][row] = board[row][col];
        }
      }
      board = rotated;
    }

    private boolean canMove() {
      for (int row = 0; row < SIZE; row++) {
        for (int col = 0; col < SIZE; col++) {
          if (board[row][col] == 0 ||
              (col < SIZE - 1 && board[row][col] == board[row][col + 1]) ||
              (row < SIZE - 1 && board[row][col] == board[row + 1][col])) {
            return true;
          }
        }
      }
      return false;
    }
  }

  public enum Direction {
    UP,
    DOWN,
    LEFT,
    RIGHT
  }
}