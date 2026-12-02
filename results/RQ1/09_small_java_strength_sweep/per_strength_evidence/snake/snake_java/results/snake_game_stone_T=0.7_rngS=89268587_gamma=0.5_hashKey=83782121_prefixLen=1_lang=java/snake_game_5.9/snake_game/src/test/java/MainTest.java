import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;

public class MainTest {

  @Test
  public void testMainEntrypoint() {
    // Fixture: none required beyond the JVM; call Main.main with empty args {}
    Main.main(new String[]{});
    // No assertions needed for this test as per the contract: method returns, no side effects, and leaves no persistent state
  }

  @Test
  public void testDirectionReversalIgnored() {
    // Fixture: new Main.SnakeGame(5, 5)
    Main.SnakeGame snakeGame = new Main.SnakeGame(5, 5);

    // Calls: A07 changeDirection(Main.Direction.LEFT); A08 move(); A04 getHeadPosition(); A05 getScore(); A06 isGameOver(); A14 getSnakeLength()
    snakeGame.changeDirection(Main.Direction.LEFT); // Should be ignored
    snakeGame.move();
    Main.Point headPosition = snakeGame.getHeadPosition();

    int score = snakeGame.getScore();
    boolean gameOver = snakeGame.isGameOver();
    int snakeLength = snakeGame.getSnakeLength();

    // Expected: headPosition is new Main.Point(3, 2)
    assertEquals(3, headPosition.getX());
    assertEquals(2, headPosition.getY());

    assertEquals(2, snakeLength);
    assertEquals(0, score);
    assertFalse(gameOver);
  }

  @Test
  public void testFoodConsumptionAndGrowth() {
    // Fixture: new Main.SnakeGame(5, 5)
    Main.SnakeGame snakeGame = new Main.SnakeGame(5, 5);

    // Calls: A09 setFoodPosition(3, 2); A08 move();
    snakeGame.setFoodPosition(3, 2);
    snakeGame.move();
    Main.Point headPosition = snakeGame.getHeadPosition();

    int score = snakeGame.getScore();
    int snakeLength = snakeGame.getSnakeLength();
    boolean gameOver = snakeGame.isGameOver();
  
    // Expected: headPosition is new Main.Point(3, 2)
    assertEquals(3, headPosition.getX());
    assertEquals(2, headPosition.getY());

    assertEquals(3, snakeLength);
    assertEquals(1, score);
    assertFalse(gameOver);
  }
}