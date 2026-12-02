
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // Fixture: None required beyond the JVM; call Main.main with empty args {}
        
        // Calls: A01 = public static void main(String[] args) with args = new String[]{};
        try {
            Main.main(new String[]{});
        } catch (Exception e) {
            fail("Main.main throws an exception: " + e.getMessage());
        }
        
        // Expected: no exception thrown; method returns; no external IO or System.exit; no persistent global state is modified
        // Verification is handled implicitly by the absence of an exception
    }

    @Test
    public void testDirectionReversalIgnored() {
        // Fixture: new Main.SnakeGame(5, 5)
        Main.SnakeGame snakeGame = new Main.SnakeGame(5, 5);

        // Calls: 
        // A07 = public void changeDirection(Main.Direction direction) - Requesting LEFT (opposite of default RIGHT)
        snakeGame.changeDirection(Main.Direction.LEFT);
        // A08 = public void move() - Moving the snake
        snakeGame.move();
        // A04 = public Point getHeadPosition() - Getting head position to check where it moved to 
        Main.Point headPosAfterMove = snakeGame.getHeadPosition();
        // A05 = public int getScore() - Getting current score 
        int scoreAfterMove = snakeGame.getScore();
        // A06 = public boolean isGameOver() - Getting current gameover state 
        boolean gameOverAfterMove = snakeGame.isGameOver();
        // A14 = public int getSnakeLength() - Getting current body size (should remain same after ignored reversal move)
        int lengthAfterMove = snakeGame.getSnakeLength();

        // Expected
        assertEquals(0, scoreAfterMove, "Score did not increment correctly after ignored reversal move.");
        assertEquals(2, lengthAfterMove, "Snake length changed incorrectly after ignored reversal move.");
        assertEquals(false, gameOverAfterMove, "Unexpected gameover state after ignored reversal move.");
        assertEquals(3, headPosAfterMove.x, "Head position X coordinate after ignored reversal move is incorrect.");
        assertEquals(2, headPosAfterMove.y, "Head position Y coordinate after ignored reversal move is incorrect.");
    }
    
    @Test
    public void testFoodConsumptionAndGrowth() {
        // Fixture: new Main.SnakeGame(5, 5)
        Main.SnakeGame snakeGame = new Main.SnakeGame(5, 5);
        // Setting food position to coordinates that are reachable within the next valid move 
        // A09 = public void setFoodPosition(int x, int y) - Setting food position to (3,2)
        snakeGame.setFoodPosition(3, 2);
        assertEquals(3, snakeGame.food.x, "Failed to set food position X coordinate correctly.");
        assertEquals(2, snakeGame.food.y, "Failed to set food position Y coordinate correctly.");
        
        // Calls: 
        // A08 = public void move() - Moving the snake towards the food position 
        snakeGame.move();
        // A04 = public Point getHeadPosition() - Getting current head position to check whether food has been eaten
        Main.Point currentHeadPosition = snakeGame.getHeadPosition();
        // A05 = public int getScore() - Getting current score 
        int updatedScoreAfterMove = snakeGame.getScore();
        // A06 = public boolean isGameOver() - Getting current gameover state 
        boolean updatedIsGameOverAfterMove = snakeGame.isGameOver();
        // A14 = public int getSnakeLength() - Getting current body size (should be grown after consumption) 
        int updatedSnakeBodyLength = snakeGame.getSnakeLength();
        
        // Expected
        assertEquals(0, snakeGame.food.x, "Failed to remove food after consumption.");  
        assertEquals(0, snakeGame.food.y, "Failed to remove food after consumption.");   
        assertEquals(3, updatedScoreAfterMove, "Score did not increment correctly after consumption.");        
        assertEquals(4, updatedSnakeBodyLength, "Snake length did not grow correctly after consumption.");   
        assertEquals(false, updatedIsGameOverAfterMove,"Unexpected gameover state after consumption.");         
        assertEquals(3, currentHeadPosition.x, "Head position X coordinate after consumption incorrect.");  
        assertEquals(2, currentHeadPosition.y, "Head position Y coordinate after consumption incorrect.");   
    }
}