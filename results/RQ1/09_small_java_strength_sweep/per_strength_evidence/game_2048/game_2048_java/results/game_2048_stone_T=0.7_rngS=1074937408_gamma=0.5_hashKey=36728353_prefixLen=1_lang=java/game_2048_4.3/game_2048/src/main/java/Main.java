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
      int[][] boardCopy = new int[4][4];
      for (int i = 0; i < 4; i++) {
        System.arraycopy(board[i], 0, boardCopy[i], 0, 4);
      }
      return boardCopy;
    }

    public int getScore() {
      return score;
    }

    public boolean isWon() {
      for (int i = 0; i < 4; i++) {
        for (int j = 0; j < 4; j++) {
          if (board[i][j] >= 2048) {
            return true;
          }
        }
      }
      return false;
    }

    public boolean isLost() {
      if (hasZero()) {
        return false;
      }
      for (Direction dir : Direction.values()) {
        int[][] tempBoard = cloneBoard(board);
        if (moveTiles(dir)) {
          board = tempBoard;
          return false;
        }
      }
      return true;
    }

    public boolean move(Direction dir) {
      boolean moved = moveTiles(dir);
      if (moved && spawnEnabled) {
        spawnTile();
      }
      return moved;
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
      for (int i = 0; i < 4; i++) {
        System.arraycopy(board[i], 0, this.board[i], 0, 4);
      }
      this.score = 0;
      this.spawnEnabled = enablePostMoveSpawn;
    }

    private boolean hasZero() {
      for (int i = 0; i < 4; i++) {
        for (int j = 0; j < 4; j++) {
          if (board[i][j] == 0) {
            return true;
          }
        }
      }
      return false;
    }

    private void spawnTile() {
      List<int[]> emptyCells = new ArrayList<>();
      for (int i = 0; i < 4; i++) {
        for (int j = 0; j < 4; j++) {
          if (board[i][j] == 0) {
            emptyCells.add(new int[]{i, j});
          }
        }
      }
      if (!emptyCells.isEmpty()) {
        int index = rng.nextInt(emptyCells.size());
        int value = (rng.nextInt(10) == 0) ? 4 : 2;
        int[] pos = emptyCells.get(index);
        board[pos[0]][pos[1]] = value;
      }
    }

    private int[][] cloneBoard(int[][] original) {
      int[][] copy = new int[4][4];
      for (int i = 0; i < 4; i++) {
        System.arraycopy(original[i], 0, copy[i], 0, 4);
      }
      return copy;
    }

    private boolean moveTiles(Direction dir) {
      int[][] tempBoard = cloneBoard(board);
      boolean moved = false;
      switch (dir) {
        case LEFT:
        case RIGHT:
          for (int row = 0; row < 4; row++) {
            int[] currentRow = Arrays.copyOf(tempBoard[row], 4);
            int[] newRow = slide(currentRow, dir == Direction.RIGHT);
            if (!Arrays.equals(newRow, currentRow)) {
              System.arraycopy(newRow, 0, tempBoard[row], 0, 4);
              moved = true;
            }
          }
          break;
        case UP:
        case DOWN:
          for (int col = 0; col < 4; col++) {
            int[] currentCol = new int[4];
            for (int row = 0; row < 4; row++) {
              currentCol[row] = board[row][col];
            }
            int[] newCol = slide(currentCol, dir == Direction.DOWN);
            if (!Arrays.equals(newCol, currentCol)) {
              for (int row = 0; row < 4; row++) {
                tempBoard[row][col] = newCol[row];
              }
              moved = true;
            }
          }
          break;
      }
      if (moved) {
        board = tempBoard;
      }
      return moved;
    }

    private int[] slide(int[] cells, boolean reverse) {
      int n = cells.length;
      int[] compacted = new int[n];
      int nextPos = 0;
      for (int i = 0; i < n; i++) {
        int index = reverse ? n - 1 - i : i;
        if (cells[index] != 0) {
          compacted[nextPos] = cells[index];
          nextPos++;
        }
      }
      for (int i = 0; i < n - 1; i++) {
        if (compacted[i] == compacted[i + 1]) {
          compacted[i] *= 2;
          compacted[i + 1] = 0;
          if (reverse) {
            score += compacted[i] * (n - i - 1);
          } else {
            score += compacted[i] * (i + 1);
          }
        }
      }
      int nextNonzero = 0;
      for (int i = 0; i < n; i++) {
        if (compacted[i] != 0) {
          int temp = compacted[nextNonzero];
          compacted[nextNonzero] = compacted[i];
          compacted[i] = temp;
          nextNonzero++;
        }
      }
      return compacted;
    }
  }

  public static enum Direction {
    UP, DOWN, LEFT, RIGHT
  }
}