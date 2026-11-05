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
        
        // Grow the snake (simulating eating food)
        snake.grow();
        
        // Body should now have grown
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
        java.util.Random random = new java.util.Random();
        
        // Create food instance
        Food food = new Food(random);
        
        // Generate food position
        food.generate(snake.getBody(), map);
        
        // Verify food was generated
        assertNotNull(food.getPosition());
        
        // Verify food position doesn't collide with snake body
        Point foodPos = food.getPosition();
        boolean overlaps = false;
        for (Point segment : snake.getBody()) {
            if (segment.equals(foodPos)) {
                overlaps = true;
                break;
            }
        }
        assertFalse(overlaps, "Food should not overlap with snake body");
    }

    /**
     * Tests that score increments correctly when food is consumed.
     */
    @Test
    public void testScoreIncrement() {
        // Create score instance
        Score score = new Score();
        
        // Verify initial score
        assertEquals(0, score.getValue());
        
        // Increment score
        score.increment();
        
        // Verify score increased
        assertEquals(1, score.getValue());
        
        // Reset score
        score.reset();
        
        // Verify score reset
        assertEquals(0, score.getValue());
    }

    /**
     * Tests that collision detection works for boundary collisions.
     */
    @Test
    public void testBoundaryCollisionDetection() {
        // Create map with standard dimensions
        Map map = new Map(600, 600, 25);
        
        // Create snake at boundary position (should cause collision)
        Snake snake = new Snake();
        // Manually set snake head to be outside bounds
        var body = snake.getBody();
        body.set(0, new java.awt.Point(-25, 0)); // Left boundary collision
        snake.setBody(body);
        
        // Check collision
        boolean collision = map.checkCollision(snake.getHead(), snake.getBody());
        assertTrue(collision, "Should detect boundary collision");
    }
}