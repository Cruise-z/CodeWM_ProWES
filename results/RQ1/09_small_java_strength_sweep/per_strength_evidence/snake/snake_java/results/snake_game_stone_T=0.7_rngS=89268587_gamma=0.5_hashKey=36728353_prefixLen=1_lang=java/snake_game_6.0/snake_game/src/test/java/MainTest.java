import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

@DisplayName("Snake Game Unit Test")
public class MainTest {

    @Nested
    @DisplayName("Entry point test")
    class EntryPointTest {
        @Test
        @DisplayName("Main main() should return normally without external IO or state change")
        void testMainEntrypoint() {
            // Arrange & Act
            Main.main(new String[]{});

            // Assert: Since the function is expected to return normally without
            // affecting outside state, this test primarily ensures no exception is thrown.
            // No additional assertions needed as per contract.
        }
    }

    @Nested
    @DisplayName("Game rule tests")
    class RuleTest {
        private Main.SnakeGame snakeGame;

        @BeforeEach
        void setUp() {
            // Initialize snake game with a 5x5 grid for deterministic testing
            this.snakeGame = new Main.SnakeGame(5, 5);
        }

        @Test
        @DisplayName("Immediate directional reversal should be ignored, head should advance right and no score increment, and no game over condition")
        void testDirectionReversalIgnored() {
            // Arrange
            // Initial state: direction=RIGHT, head at (2,2), length=2

            // Act
            this.snakeGame.changeDirection(Main.Direction.LEFT); // Ignored
            this.snakeGame.move(); // Move to (3,2)

            // Assert
            Main.Point expectedPosition = new Main.Point(3, 2);
            Main.Point head = this.snakeGame.getHeadPosition();

            // Check head position
            assertEquals(expectedPosition, head, "Head position should be (3,2)");

            // Check that the head moved right and no score increment
            assertEquals(2, this.snakeGame.getSnakeLength(),
                    "Snake body should remain length 2 since no food was eaten");
            assertEquals(0, this.snakeGame.getScore(), "Score should remain 0 as no food was eaten");
            assertFalse(this.snakeGame.isGameOver(),
                    "Should still be alive and well, not game over");
        }

        @Test
        @DisplayName("Eating a positioned food should increase score and snake length, and no game over condition")
        void testFoodConsumptionAndGrowth() {
            // Arrange
            // Initial state: direction=RIGHT, head at (2,2)
            this.snakeGame.changeDirection(Main.Direction.RIGHT);

            // Food at (4,2) - head will go here on 3rd move
            this.snakeGame.setFoodPosition(4, 2);

            // Act
            this.snakeGame.move(); // Move to (3,2)
            this.snakeGame.move(); // Move to (4,2) and eat food

            // Assert
            Main.Point expectedPosition = new Main.Point(4, 2);
            Main.Point head = this.snakeGame.getHeadPosition();

            // Check head position
            assertEquals(expectedPosition, head, "Head position should be (4,2)");

            // Check that the head ate food and snake grew in length
            assertEquals(3, this.snakeGame.getSnakeLength(),
                    "Snake body should be 3 long after eating food");

            // Check that the head ate food and scored accordingly
            assertEquals(1, this.snakeGame.getScore(), "Should gain 1 point for food");

            // Check that the head ate food and no game over condition
            assertFalse(this.snakeGame.isGameOver(),
                    "Should still be alive and well, not game over");
        }
    }
}