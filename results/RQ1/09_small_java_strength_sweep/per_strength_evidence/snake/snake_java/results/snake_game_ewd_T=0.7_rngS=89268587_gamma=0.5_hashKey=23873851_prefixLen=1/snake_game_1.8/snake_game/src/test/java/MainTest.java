import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // A01 = public static void main(String[] args)
        // Execute the main method
        Main.main(new String[]{});
        // No assertions needed as main does not return anything and has no side effects
    }

    @Test
    public void testDirectionReversalIgnored() {
        // A02 = public SnakeGame(int width, int height)
        // A07 = public void changeDirection(Main.Direction direction)
        // A08 = public void move()
        // A04 = public Main.Point getHeadPosition()
        // A05 = public int getScore()
        // A06 = public boolean isGameOver()
        // A14 = public int getSnakeLength()

        // Fixture: new Main.SnakeGame(5, 5)
        Main.SnakeGame game = new Main.SnakeGame(5, 5);

        // Calls: A07 changeDirection(Main.Direction.LEFT); A08 move()
        game.changeDirection(Main.Direction.LEFT);
        game.move();

        // Expected: getHeadPosition() returns new Main.Point(3, 2); getScore() returns 0; isGameOver() returns false; getSnakeLength() returns 2
        assertEquals(new Main.Point(3, 2), game.getHeadPosition(), "Head position is incorrect");
        assertEquals(0, game.getScore(), "Score is incorrect");
        assertFalse(game.isGameOver(), "Game should not be over");
        assertEquals(2, game.getSnakeLength(), "Snake length is incorrect");
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        // A02 = public SnakeGame(int width, int height)
        // A09 = public void setFoodPosition(int x, int y)
        // A08 = public void move()
        // A04 = public Main.Point getHeadPosition()
        // A05 = public int getScore()
        // A14 = public int getSnakeLength()
        // A06 = public boolean isGameOver()

        // Fixture: new Main.SnakeGame(5, 5)
        Main.SnakeGame game = new Main.SnakeGame(5, 5);

        // Calls: A09 setFoodPosition(3, 2); A08 move()
        game.setFoodPosition(3, 2);
        game.move();

        // Expected: getHeadPosition() returns new Main.Point(3, 2); getScore() returns 1; getSnakeLength() returns 3; isGameOver() returns false
        assertEquals(new Main.Point(3, 2), game.getHeadPosition(), "Head position is incorrect");
        assertEquals(1, game.getScore(), "Score is incorrect");
        assertEquals(3, game.getSnakeLength(), "Snake length is incorrect");
        assertFalse(game.isGameOver(), "Game should not be over");
    }

    @Test
    public void testWallCollision() {
        // A02 = public SnakeGame(int width, int height)
        // A07 = public void changeDirection(Main.Direction direction)
        // A08 = public void move()
        // A06 = public boolean isGameOver()

        // Fixture: new Main.SnakeGame(5, 5)
        Main.SnakeGame game = new Main.SnakeGame(5, 5);

        // Change direction to LEFT and move until wall collision
        game.changeDirection(Main.Direction.LEFT);
        game.move(); // (1,2)
        game.move(); // (0,2)
        game.move(); // Collision at (-1,2)

        // Expected: isGameOver() returns true
        assertTrue(game.isGameOver(), "Game should be over due to wall collision");
    }

    @Test
    public void testSelfCollision() {
        // A02 = public SnakeGame(int width, int height)
        // A07 = public void changeDirection(Main.Direction direction)
        // A08 = public void move()
        // A06 = public boolean isGameOver()

        // Fixture: new Main.SnakeGame(5, 5)
        Main.SnakeGame game = new Main.SnakeGame(5, 5);

        // Initial state: [(2,2), (1,2)]
        // Change direction to RIGHT and move twice to create a self-collision
        game.changeDirection(Main.Direction.RIGHT);
        game.move(); // (3,2)
        game.move(); // (4,2)
        game.changeDirection(Main.Direction.DOWN);
        game.move(); // (4,3)
        game.changeDirection(Main.Direction.LEFT);
        game.move(); // (3,3)
        game.changeDirection(Main.Direction.UP);
        game.move(); // Self-collision at (3,2)

        // Expected: isGameOver() returns true
        assertTrue(game.isGameOver(), "Game should be over due to self collision");
    }
}