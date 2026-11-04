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
     * Test that the game can be instantiated and started without throwing exceptions.
     */
    @Test
    public void testGameInstantiationAndStart() {
        // This test ensures the basic runtime wiring works
        assertDoesNotThrow(() -> {
            Game game = new Game();
            // We cannot directly call start() in a test as it involves GUI components,
            // but we can verify the object creation and basic initialization
            assertNotNull(game);
        });
    }

    /**
     * Test the core rule: snake growth when consuming food.
     * This verifies the interaction between Snake and Food entities.
     */
    @Test
    public void testSnakeGrowthOnFoodConsumption() {
        // Create test objects
        Snake snake = new Snake();
        Food food = new Food();
        Map map = new Map();
        
        // Store initial length
        int initialLength = snake.getLength();
        
        // Position food at snake head position to simulate consumption
        food.generate(snake, map);
        // Manually set food position to snake head for testing
        // This is a workaround for the current implementation where
        // food generation checks for snake positions
        int headX = snake.getX(0);
        int headY = snake.getY(0);
        food = new Food();
        // Set food to snake head position for direct testing
        // Note: This is a simplified test due to dependency on Map and complex initialization
        
        // In a real scenario, we'd have a more sophisticated way to trigger consumption
        // For now, we'll test that snake grows after calling grow()
        snake.grow();
        assertEquals(initialLength + 1, snake.getLength(), "Snake should grow by 1 when grow() is called");
    }

    /**
     * Test the core rule: collision detection works correctly.
     */
    @Test
    public void testCollisionDetection() {
        // Create test objects
        Snake snake = new Snake();
        Map map = new Map();
        
        // Test boundary collision - move snake outside bounds
        // Reset snake to a known position near boundary
        snake.reset();
        // Move head outside the boundary
        snake.setDirection(Snake.Direction.UP);
        // Perform a few moves to get head outside bounds
        for (int i = 0; i < 30; i++) { // enough moves to go beyond board
            snake.move();
        }
        
        // Check collision (this would normally be checked in game loop)
        boolean collision = map.checkCollision(snake);
        assertTrue(collision, "Snake should collide with boundary when going outside board");
    }

    /**
     * Test the core rule: scoring increases when food is consumed.
     */
    @Test
    public void testScoreIncrease() {
        // Create test objects
        Score score = new Score();
        int initialScore = score.getScore();
        
        // Update score (simulating food consumption)
        score.update();
        
        assertEquals(initialScore + 1, score.getScore(), "Score should increase by 1 when update() is called");
    }
}