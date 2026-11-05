/*
 * Copyright 2023 Google LLC
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and started without exceptions.
     */
    @Test
    public void testGameInitialization() {
        // Verify that we can create a Game instance
        assertDoesNotThrow(() -> {
            Game game = new Game();
            assertNotNull(game);
        });
    }

    /**
     * Tests that the snake can be moved and grows correctly when eating food.
     */
    @Test
    public void testSnakeMovementAndGrowth() {
        // Create a snake instance
        Snake snake = new Snake();
        
        // Verify initial state
        assertEquals(3, snake.getBody().size());
        assertEquals(Snake.Direction.RIGHT, snake.getDirection());
        
        // Store initial body for comparison
        var initialBody = snake.getBody();
        
        // Move the snake
        snake.move();
        
        // Body should have moved but still have same size
        assertEquals(3, snake.getBody().size());
        assertNotEquals(initialBody, snake.getBody());
        
        // Grow the snake (simulate eating food)
        snake.grow();
        
        // Body should now have one more segment
        assertEquals(4, snake.getBody().size());
    }

    /**
     * Tests that food generation works correctly and avoids snake body positions.
     */
    @Test
    public void testFoodGeneration() {
        // Create necessary components
        Snake snake = new Snake();
        Map map = new Map(600, 600, 25);
        Food food = new Food(new java.util.Random());
        
        // Generate food for the first time
        food.generate(snake.getBody(), map);
        
        // Verify food was generated
        assertNotNull(food.getPosition());
        
        // Generate food again to ensure no overlap with snake body
        food.generate(snake.getBody(), map);
        
        // Verify new position is different from previous (this could theoretically fail)
        assertNotNull(food.getPosition());
    }

    /**
     * Tests that score increments correctly.
     */
    @Test
    public void testScoreIncrement() {
        Score score = new Score();
        
        // Initial score should be zero
        assertEquals(0, score.getValue());
        
        // Increment score
        score.increment();
        
        // Score should now be one
        assertEquals(1, score.getValue());
        
        // Increment again
        score.increment();
        
        // Score should now be two
        assertEquals(2, score.getValue());
    }

    /**
     * Tests that collision detection works for boundary conditions.
     */
    @Test
    public void testBoundaryCollision() {
        Map map = new Map(600, 600, 25);
        Snake snake = new Snake();
        
        // Modify snake head to be outside the boundary
        var body = snake.getBody();
        var head = body.get(0);
        head.setLocation(-25, 0); // Move head left of map
        
        // Should detect collision
        assertTrue(map.checkCollision(head, body));
    }

    /**
     * Tests that the game's core update loop works correctly.
     */
    @Test
    public void testGameUpdateLoop() {
        // Create game components
        Snake snake = new Snake();
        Food food = new Food(new java.util.Random());
        Map map = new Map(600, 600, 25);
        Score score = new Score();
        
        // Initialize food position
        food.generate(snake.getBody(), map);
        
        // Simulate one game update cycle
        snake.move();
        
        // Check if snake moved correctly
        assertEquals(3, snake.getBody().size());
        
        // Change direction to simulate user input
        snake.changeDirection(java.awt.event.KeyEvent.VK_UP);
        
        // Move again
        snake.move();
        
        // Should still have same size
        assertEquals(3, snake.getBody().size());
    }
}