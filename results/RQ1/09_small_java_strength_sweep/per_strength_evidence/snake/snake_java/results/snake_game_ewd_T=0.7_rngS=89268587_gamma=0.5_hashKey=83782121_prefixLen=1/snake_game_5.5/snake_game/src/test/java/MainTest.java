import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.awt.Color;

class MainTest {

  // Fixture: none required beyond the JVM
  // Calls: A01 = public static void main(String[] args) with args = new String[]{}
  // Expected: no exception thrown; method returns; no external IO or System.exit; no persistent global state modified
  // Derivation: By contract A01, main creates a demo SnakeGame, performs deterministic moves, and returns normally with no side effects
  @Test
  public void testMainEntrypoint() {
    Main.main(new String[]{});
  }
  
  // Fixture: new Main.SnakeGame(5, 5)
  // Calls: A07 changeDirection(Main.Direction.LEFT); A08 move(); then A04 getHeadPosition(); A05 getScore(); A06 isGameOver(); A14 getSnakeLength()
  // Expected: getHeadPosition() returns new Main.Point(3, 2); getScore() returns 0; isGameOver() returns false; getSnakeLength() returns 2
  // Derivation: From A02, initial head=(2,2), direction=RIGHT, length=2; A07 ignores immediate reversal LEFT; A08 moves RIGHT to (3,2); no food or collision; score unchanged; length unchanged; game continues
  @Test
  public void testDirectionReversalIgnored() {
    Main.SnakeGame snakeGame = new Main.SnakeGame(5, 5);
    snakeGame.changeDirection(Main.Direction.LEFT); // Should be ignored
    snakeGame.move();
    assertEquals(new Main.Point(3, 2), snakeGame.getHeadPosition(), "After move, head should be at (3, 2)");
    assertEquals(0, snakeGame.getScore(), "After move, score should remain 0");
    assertFalse(snakeGame.isGameOver(), "Game should not be over");
    assertEquals(2, snakeGame.getSnakeLength(), "After move, snake length should remain 2");
  }
  
  // Fixture: new Main.SnakeGame(5, 5)
  // Calls: A09 setFoodPosition(3, 2); A08 move(); then A04 getHeadPosition(); A05 getScore(); A14 getSnakeLength(); A06 isGameOver()
  // Expected: getHeadPosition() returns new Main.Point(3, 2); getScore() returns 1; getSnakeLength() returns 3; isGameOver() returns false
  // Derivation: From A02, initial head=(2,2), direction=RIGHT; setting food at (3,2) meets A09 preconditions; A08 moves RIGHT to (3,2), consumes food, increments score to 1, keeps tail to grow to length 3, and clears food; no collision so game continues
  @Test
  public void testFoodConsumptionAndGrowth() {
    Main.SnakeGame snakeGame = new Main.SnakeGame(5, 5);
    snakeGame.setFoodPosition(3, 2);
    snakeGame.move();
    assertEquals(new Main.Point(3, 2), snakeGame.getHeadPosition(), "After move, head should be at (3, 2)");
    assertEquals(1, snakeGame.getScore(), "After move, score should increase to 1");
    assertEquals(3, snakeGame.getSnakeLength(), "After move, snake length should increase to 3");
    assertFalse(snakeGame.isGameOver(), "Game should not be over");
  }
  
}