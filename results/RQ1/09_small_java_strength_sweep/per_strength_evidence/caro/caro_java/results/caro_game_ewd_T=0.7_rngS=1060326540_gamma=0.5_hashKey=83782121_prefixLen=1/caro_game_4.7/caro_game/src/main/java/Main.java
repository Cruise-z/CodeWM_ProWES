import java.util.Arrays;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assumptions.*;
import static org.junit.jupiter.api.TestInstance.Lifecycle.PER_CLASS;

class Main {

  public static class CaroGame {
    private final int size;
    private final char[][] board;
    private char currentPlayer;
    private Character winner;
    private boolean draw;
    private int historySize;

    public CaroGame(int size) {
      if (size < 1) {
        throw new IllegalArgumentException("Size must be greater than 0.");
      }
      this.size = size;
      this.board = new char[size][size];
      for (char[] row : board) {
        Arrays.fill(row, ' ');
      }
      this.currentPlayer = 'X';
      this.winner = null;
      this.draw = false;
      this.historySize = 0;
    }

    public int getSize() {
      return size;
    }

    public char getCurrentPlayer() {
      return currentPlayer;
    }

    public boolean play(int row, int col) {
      if (row >= 0 && row < size && col >= 0 && col < size && board[row][col] == ' ' && winner == null) {
        board[row][col] = currentPlayer;
        historySize++;
        checkForWinner(row, col);
        if (winner == null) {
          checkForDraw();
        }
        if (winner == null) {
          togglePlayer();
        }
        return true;
      }
      return false;
    }

    private void checkForWinner(int row, int col) {
      char player = currentPlayer;
      for (int dirX = -1; dirX <= 1; dirX++) {
        for (int dirY = -1; dirY <= 1; dirY++) {
          if (dirX == 0 && dirY == 0) {
            continue; // skip no move
          }
          if (isWinnerDirection(player, row, col, dirX, dirY)) {
            winner = player;
            return;
          }
        }
      }
    }

    private boolean isWinnerDirection(char player, int startX, int startY, int dirX, int dirY) {
      for (int i = -4; i <= 0; i++) { // check starting at most 5 positions back in direction
        int total = 0;
        for (int j = 0; j < 5; j++) { // check next 5 positions
          int newRow = startX + i * dirX + j * dirX;
          int newCol = startY + i * dirY + j * dirY;
          if (newRow >= 0 && newRow < size && newCol >= 0 && newCol < size && board[newRow][newCol] == player) {
            total++;
          }
          if (total == 5) {
            return true;
          }
        }
      }
      return false;
    }

    private void checkForDraw() {
      draw = historySize == size * size && winner == null;
    }

    private void togglePlayer() {
      currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
    }

    public Character getWinner() {
      return winner;
    }

    public boolean isDraw() {
      return draw;
    }

    public char getCell(int row, int col) {
      if (row >= 0 && row < size && col >= 0 && col < size) {
        return board[row][col];
      } else {
        throw new IndexOutOfBoundsException();
      }
    }

    public int getHistorySize() {
      return historySize;
    }

    public void reset() {
      for (char[] row : board) {
        Arrays.fill(row, ' ');
      }
      currentPlayer = 'X';
      winner = null;
      draw = false;
      historySize = 0;
    }
  }

  public static void main(String[] args) {
    // No-operation entry point
  }
}

## src/test/java/MainTest.java
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.TestInstance.Lifecycle.PER_CLASS;

class MainTest {
  
  private Main.CaroGame caroGame10x10;
  private Main.CaroGame caroGame3x3;

  @BeforeEach
  public void setup() {
    caroGame10x10 = new Main.CaroGame(10);
    caroGame3x3 = new Main.CaroGame(3);
  }

  @Test
  public void testRowWinHorizontally() {
    assertTrue(caroGame10x10.play(0, 0));
    assertTrue(caroGame10x10.play(1, 0));
    assertTrue(caroGame10x10.play(0, 1));
    assertTrue(caroGame10x10.play(1, 1));
    assertTrue(caroGame10x10.play(0, 2));
    assertTrue(caroGame10x10.play(1, 2));
    assertTrue(caroGame10x10.play(0, 3));
    assertTrue(caroGame10x10.play(1, 3));
    assertTrue(caroGame10x10.play(0, 4));

    assertEquals(Character.valueOf('X'), caroGame10x10.getWinner());
    assertFalse(caroGame10x10.isDraw());
    assertEquals(9, caroGame10x10.getHistorySize());

    assertEquals('X', caroGame10x10.getCell(0, 0));
    assertEquals('X', caroGame10x10.getCell(0, 1));
    assertEquals('X', caroGame10x10.getCell(0, 2));
    assertEquals('X', caroGame10x10.getCell(0, 3));
    assertEquals('X', caroGame10x10.getCell(0, 4));
  }

  @Test
  public void testInvalidMoveInvariance() {
    assertTrue(caroGame3x3.play(0, 0));
    assertFalse(caroGame3x3.play(0, 0));

    assertEquals('O', caroGame3x3.getCurrentPlayer());
    assertEquals(1, caroGame3x3.getHistorySize());
    assertEquals('X', caroGame3x3.getCell(0, 0));
    assertNull(caroGame3x3.getWinner());
  }

  @Test
  public void testMainEntrypoint() {
    Main.main(new String[0]);  // Should return normally
  }
}