import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

  private Main.SnakeGame snakeGame;

  @BeforeEach
  public void setUp() {
      snakeGame = new Main.SnakeGame(5, 5);
  }

  @Test
  public void testMainEntrypoint() {
      assertDoesNotThrow(() -> Main.main(new String[]{}), "Main main() should run without errors");
  }

  @Test
  public void testDirectionReversalIgnored() {
      assertEquals(2, snakeGame.getSnakeLength());
      assertEquals(2, snakeGame.getHeadPosition().x);
      assertEquals(2, snakeGame.getHeadPosition().y);
      assertEquals(0, snakeGame.getScore());

      snakeGame.changeDirection(Main.Direction.LEFT); // Ignored due to immediate opposite direction
      assertEquals(2, snakeGame.getSnakeLength());
      assertEquals(2, snakeGame.getHeadPosition().x);
      assertEquals(2, snakeGame.getHeadPosition().y);
      assertEquals(0, snakeGame.getScore());

      snakeGame.move(); // Move to (3, 2)
      assertEquals(2, snakeGame.getSnakeLength());
      assertEquals(3, snakeGame.getHeadPosition().x);
      assertEquals(2, snakeGame.getHeadPosition().y);
      assertEquals(0, snakeGame.getScore());

      assertEquals(false, snakeGame.isGameOver());
  }

  @Test
  public void testFoodConsumptionAndGrowth() {
      assertEquals(2, snakeGame.getSnakeLength());
      assertEquals(2, snakeGame.getHeadPosition().x);
      assertEquals(2, snakeGame.getHeadPosition().y);
      assertEquals(0, snakeGame.getScore());

      snakeGame.setFoodPosition(3, 2);
      assertEquals(2, snakeGame.getSnakeLength());
      assertEquals(2, snakeGame.getHeadPosition().x);
      assertEquals(2, snakeGame.getHeadPosition().y);
      assertEquals(0, snakeGame.getScore());

      snakeGame.move(); // Move to (3, 2) and eat food
      assertEquals(3, snakeGame.getSnakeLength());
      assertEquals(3, snakeGame.getHeadPosition().x);
      assertEquals(2, snakeGame.getHeadPosition().y);
      assertEquals(1, snakeGame.getScore());

      assertEquals(false, snakeGame.isGameOver());
  }
}