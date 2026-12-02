import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // Fixture: none required beyond the JVM; call Main.main with empty args {}
        String[] args = new String[]{};
        // Calls: A01 = public static void main(String[] args) with args = new String[]{}
        Main.main(args);
        // Expected: no exception thrown; method returns; no external IO or System.exit; no persistent global state is modified
        // Derivation: By contract A01, main creates a demo SnakeGame, performs deterministic moves, and returns normally with no side effects
    }

    @Test
    public void testDirectionReversalIgnored() {
        // Fixture: new Main.SnakeGame(5, 5)
        Main.SnakeGame snakeGame = new Main.SnakeGame(5, 5);
        assertEquals(2, snakeGame.getSnakeLength());
        assertEquals(2, snakeGame.getHeadPosition().x);
        assertEquals(2, snakeGame.getHeadPosition().y);

        // Calls: A07 changeDirection(Main.Direction.LEFT); A08 move(); then A04 getHeadPosition(); A05 getScore(); A06 isGameOver(); A14 getSnakeLength()
        snakeGame.changeDirection(Main.Direction.LEFT); // Should be ignored
        snakeGame.move();
        Main.Point headPosition = snakeGame.getHeadPosition();

        assertEquals(3, headPosition.x); // Moves RIGHT instead of LEFT
        assertEquals(2, headPosition.y);
        assertEquals(2, snakeGame.getSnakeLength());
        assertEquals(0, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        // Fixture: new Main.SnakeGame(5, 5)
        Main.SnakeGame snakeGame = new Main.SnakeGame(5, 5);
        assertEquals(2, snakeGame.getSnakeLength());
        assertEquals(2, snakeGame.getHeadPosition().x);
        assertEquals(2, snakeGame.getHeadPosition().y);

        // Calls: A09 setFoodPosition(3, 2); A08 move(); then A04 getHeadPosition(); A05 getScore(); A14 getSnakeLength(); A06 isGameOver()
        snakeGame.setFoodPosition(3, 2);
        snakeGame.move();
        Main.Point headPosition = snakeGame.getHeadPosition();

        assertEquals(3, headPosition.x); // Moves RIGHT to (3, 2)
        assertEquals(2, headPosition.y);
        assertEquals(3, snakeGame.getSnakeLength()); // Length increased after eating food
        assertEquals(1, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
    }

    @Test
    public void testWallCollision() {
        // Fixture: new Main.SnakeGame(5, 5)
        Main.SnakeGame snakeGame = new Main.SnakeGame(5, 5);
        
        // Initialize head position near the wall
        snakeGame.reset();
        snakeGame.body.clear();
        snakeGame.body.add(new Main.Point(1, 0));
        snakeGame.body.add(new Main.Point(2, 0));

        assertEquals(2, snakeGame.getSnakeLength());
        assertEquals(1, snakeGame.getHeadPosition().x);
        assertEquals(0, snakeGame.getHeadPosition().y);

        snakeGame.setFoodPosition(3, 0); // Place food to ensure no other conditions interfere
        snakeGame.changeDirection(Main.Direction.LEFT); // Change direction to LEFT towards wall
        snakeGame.move();
        
        assertTrue(snakeGame.isGameOver(), "Game should end due to wall collision");        
    }

    @Test
    public void testSelfCollision() {
        // Fixture: new Main.SnakeGame(5, 5)
        Main.SnakeGame snakeGame = new Main.SnakeGame(5, 5);

        // Initialize head position towards body
        snakeGame.reset();
        snakeGame.body.clear();
        snakeGame.body.add(new Main.Point(2, 1));
        snakeGame.body.add(new Main.Point(2, 0));
        snakeGame.body.add(new Main.Point(1, 0));

        assertEquals(3, snakeGame.getSnakeLength());
        assertEquals(2, snakeGame.getHeadPosition().x);
        assertEquals(1, snakeGame.getHeadPosition().y);

        snakeGame.setFoodPosition(3, 0); // Place food to ensure no other conditions interfere
        snakeGame.changeDirection(Main.Direction.UP); // Change direction to LEFT towards body
        snakeGame.move();
        
        assertTrue(snakeGame.isGameOver(), "Game should end due to self collision");        
    }
}