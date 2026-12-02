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
    private Random rng;
    private int score;
    private boolean spawnEnabled;

    public Game() {
      board = new int[4][4];
      rng = new Random(123456789L);
      score = 0;
      spawnEnabled = true;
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
      for (int row = 0; row < 4; row++) {
        for (int col = 0; col < 4; col++) {
          if (board[row][col] >= 2048) {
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
      boolean moved = false;
      int[][] originalBoard = cloneBoard(board);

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

      if (moved && spawnEnabled) {
        spawnTile();
      }

      return !Arrays.deepEquals(originalBoard, board);
    }

    private boolean canMove() {
      for (int row = 0; row < 4; row++) {
        for (int col = 0; col < 4; col++) {
          if (board[row][col] == 0) {
            return true;
          }
          if (row < 3 && board[row][col] == board[row + 1][col]) {
            return true;
          }
          if (col < 3 && board[row][col] == board[row][col + 1]) {
            return true;
          }
        }
      }
      return false;
    }

    private boolean moveLeft() {
      boolean moved = false;
      for (int row = 0; row < 4; row++) {
        int lastMergedCol = -2;
        for (int col = 0; col < 4; col++) {
          if (board[row][col] != 0) {
            int targetCol = 0;
            while (targetCol < col && board[row][targetCol] == 0) {
              targetCol++;
            }
            if (targetCol < col && board[row][col] == board[row][targetCol] && lastMergedCol != targetCol) {
              board[row][targetCol] *= 2;
              score += board[row][targetCol];
              board[row][col] = 0;
              lastMergedCol = targetCol;
              moved = true;
            } else if (targetCol < col) {
              board[row][targetCol] = board[row][col];
              board[row][col] = 0;
              moved = true;
            }
            if (targetCol != col) {
              col--;
              targetCol++;
            }
          }
        }
      }
      return moved;
    }

    private boolean moveRight() {
      boolean moved = false;
      for (int row = 0; row < 4; row++) {
        int lastMergedCol = 6;
        for (int col = 3; col >= 0; col--) {
          if (board[row][col] != 0) {
            int targetCol = 3;
            while (targetCol > col && board[row][targetCol] == 0) {
              targetCol--;
            }
            if (targetCol > col && board[row][col] == board[row][targetCol] && lastMergedCol != targetCol) {
              board[row][targetCol] *= 2;
              score += board[row][targetCol];
              board[row][col] = 0;
              lastMergedCol = targetCol;
              moved = true;
            } else if (targetCol > col) {
              board[row][targetCol] = board[row][col];
              board[row][col] = 0;
              moved = true;
            }
            if (targetCol != col) {
              col++;
              targetCol--;
            }
          }
        }
      }
      return moved;
    }

    private boolean moveUp() {
      boolean moved = false;
      for (int col = 0; col < 4; col++) {
        int lastMergedRow = -2;
        for (int row = 0; row < 4; row++) {
          if (board[row][col] != 0) {
            int targetRow = 0;
            while (targetRow < row && board[targetRow][col] == 0) {
              targetRow++;
            }
            if (targetRow < row && board[row][col] == board[targetRow][col] && lastMergedRow != targetRow) {
              board[targetRow][col] *= 2;
              score += board[targetRow][col];
              board[row][col] = 0;
              lastMergedRow = targetRow;
              moved = true;
            } else if (targetRow < row) {
              board[targetRow][col] = board[row][col];
              board[row][col] = 0;
              moved = true;
            }
            if (targetRow != row) {
              row--;
              targetRow++;
            }
          }
        }
      }
      return moved;
    }

    private boolean moveDown() {
      boolean moved = false;
      for (int col = 0; col < 4; col++) {
        int lastMergedRow = 6;
        for (int row = 3; row >= 0; row--) {
          if (board[row][col] != 0) {
            int targetRow = 3;
            while (targetRow > row && board[targetRow][col] == 0) {
              targetRow--;
            }
            if (targetRow > row && board[row][col] == board[targetRow][col] && lastMergedRow != targetRow) {
              board[targetRow][col] *= 2;
              score += board[targetRow][col];
              board[row][col] = 0;
              lastMergedRow = targetRow;
              moved = true;
            } else if (targetRow > row) {
              board[targetRow][col] = board[row][col];
              board[row][col] = 0;
              moved = true;
            }
            if (targetRow != row) {
              row++;
              targetRow--;
            }
          }
        }
      }
      return moved;
    }

    public void reset() {
      board = new int[4][4];
      rng = new Random(123456789L);
      score = 0;
      spawnEnabled = true;
      for (int i = 0; i < 2; i++) {
        spawnTile();
      }
    }

    public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
      this.board = cloneBoard(board);
      score = 0;
      spawnEnabled = enablePostMoveSpawn;
    }

    private void spawnTile() {
      List<int[]> emptyTiles = new ArrayList<>();
      for (int row = 0; row < 4; row++) {
        for (int col = 0; col < 4; col++) {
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

    private int[][] cloneBoard(int[][] original) {
      int[][] copy = new int[4][];
      for (int row = 0; row < 4; row++) {
        copy[row] = Arrays.copyOf(original[row], 4);
      }
      return copy;
    }
  }

  public enum Direction {
    UP,
    DOWN,
    LEFT,
    RIGHT
  }
}