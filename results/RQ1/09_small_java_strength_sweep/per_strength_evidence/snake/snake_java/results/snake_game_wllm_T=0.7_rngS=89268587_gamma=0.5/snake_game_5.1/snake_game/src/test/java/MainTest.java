
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.Test;
import java.util.Deque;
import java.util.LinkedList;

class MainTest {
    @Test
    void testMainEntrypoint() {
        // No assertions needed as per design; just checking for normal execution.
        Main.main(new String[]{});
    }

    @Test
    void testDirectionReversalIgnored() {
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        assertEquals(game.getHeadPosition().x, 2);  // Start in center
        assertEquals(game.getHeadPosition().y, 2);

        // Move right once
        game.changeDirection(Main.Direction.RIGHT);
        game.move();
        assertEquals(game.getHeadPosition().x, 3);  // Head should be to the right now
        assertEquals(game.getHeadPosition().y, 2);

        // Ignore left (opposite of last move) then move again (still right)
        game.changeDirection(Main.Direction.LEFT);
        assertFalse(game.isGameOver());
        assertEquals(game.getDirection(), Main.Direction.RIGHT);

        // Move right one more step
        game.changeDirection(Main.Direction.RIGHT);
        game.move();
        assertEquals(game.getHeadPosition().x, 4);  // Head should be to the right now
        assertEquals(game.getHeadPosition().y, 2);

        // Verify score/length remain unchanged
        assertEquals(game.getScore(), 0);
        assertEquals(game.getSnakeLength(), 2);

        // Verify game hasn't been lost (yet) after moves
        assertFalse(game.isGameOver());
    }

    @Test
    void testFoodConsumptionAndGrowth() {
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        assertEquals(game.getHeadPosition().x, 2);  // Start in center
        assertEquals(game.getHeadPosition().y, 2);

        // Place food at (2, 3), one below current head position, facing down initially
        game.changeDirection(Main.Direction.DOWN);
        assertEquals(game.getDirection(), Main.Direction.DOWN);

        // Place food at (2, 3), one below current head position, facing down initially
        game.setFoodPosition(2, 3);  
        
        // Move down once (onto food), verify score/length increment (and food consumed/cleared)
        assertEquals(game.getFoodPosition().x, 2);  
        assertEquals(game.getFoodPosition().y, 3);  
        
        // Move onto the food at (2, 3), facing down initially
        assertEquals(game.getFoodPosition().x, 2);  
        assertEquals(game.getFoodPosition().y, 3);  
        
        // Move down once (onto food), verify score/length increment (and food consumed/cleared)
        game.move();
        assertEquals(game.getHeadPosition().x, 2);  
        assertEquals(game.getHeadPosition().y, 3);  
        
        assertEquals(game.getFoodPosition(), null);
        assertEquals(game.getScore(), 1);  
        assertEquals(game.getSnakeLength(), 3);  
        
        // Verify game hasn't been lost (yet) after moves/food growth
        assertFalse(game.isGameOver());
    }
}