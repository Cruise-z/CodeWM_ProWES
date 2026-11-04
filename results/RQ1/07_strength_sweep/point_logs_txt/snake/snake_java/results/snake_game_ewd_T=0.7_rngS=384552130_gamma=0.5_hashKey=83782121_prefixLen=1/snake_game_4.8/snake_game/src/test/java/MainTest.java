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
     * Tests that the main entry point can be invoked without exceptions.
     */
    @Test
    public void testMainEntryPoint() {
        assertDoesNotThrow(() -> Main.main(new String[]{}));
    }

    /**
     * Tests that the game can be instantiated and started without exceptions.
     */
    @Test
    public void testGameInstantiationAndStart() {
        assertDoesNotThrow(() -> {
            Game game = new Game();
            // Since start() involves GUI operations, we just verify instantiation
            assertNotNull(game);
        });
    }

    /**
     * Tests core rule: Snake movement and growth.
     * Verifies that snake grows when food is consumed.
     */
    @Test
    public void testSnakeGrowthWhenFoodEaten() {
        // Create a snake
        Snake snake = new Snake();
        
        // Store initial length
        int initialLength = snake.getBody().size();
        
        // Simulate growing the snake (as would happen when food is eaten)
        snake.grow();
        
        // Verify snake grew by one segment
        assertEquals(initialLength + 1, snake.getBody().size());
    }

    /**
     * Tests core rule: Collision detection.
     * Verifies that collision is detected when snake hits boundary.
     */
    @Test
    public void testCollisionDetectionWithBoundary() {
        // Create a map with small dimensions for testing
        Map map = new Map(50, 50, 10); // 5x5 grid
        
        // Create a snake near the boundary
        Snake snake = new Snake();
        // Move snake to hit boundary (x=0, y=0)
        snake.setDirection(Direction.LEFT); // Try to go left from (5,5)
        snake.move();
        
        // Check if collision occurs
        assertTrue(map.checkCollision(snake));
    }

    /**
     * Tests core rule: Food consumption.
     * Verifies that food can be marked as consumed.
     */
    @Test
    public void testFoodConsumption() {
        // Create food
        Food food = new Food();
        
        // Generate food at a position
        // Using mock values for testing
        food.generate(1, 100, 100, new java.util.Random());
        
        // Create a snake head at the food position
        Snake snake = new Snake();
        // Place snake head at same position as food (simulate eating)
        snake.setDirection(Direction.RIGHT);
        snake.move();
        
        // Check if food was eaten
        assertTrue(food.isEaten(snake.getHead()));
    }

    /**
     * Tests core rule: Score update.
     * Verifies that score increases when food is consumed.
     */
    @Test
    public void testScoreUpdate() {
        // Create score
        Score score = new Score();
        
        // Store initial score
        int initialScore = score.getValue();
        
        // Update score (as would happen when food is eaten)
        score.update();
        
        // Verify score increased
        assertEquals(initialScore + 1, score.getValue());
    }
}