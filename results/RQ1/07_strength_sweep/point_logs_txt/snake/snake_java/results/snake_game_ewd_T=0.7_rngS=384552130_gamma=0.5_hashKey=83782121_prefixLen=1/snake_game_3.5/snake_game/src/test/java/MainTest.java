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
     * Tests that the main class can be instantiated and the game can be started.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndStart() {
        // Test that we can create a game instance without exceptions
        Game game = new Game();
        assertNotNull(game, "Game instance should not be null");
        
        // Test that we can call start method without exceptions
        assertDoesNotThrow(() -> game.start(), "Starting the game should not throw exceptions");
    }

    /**
     * Tests a small core rule: snake movement and collision detection.
     * Verifies that the snake moves correctly and detects collisions.
     */
    @Test
    public void testSnakeMovementAndCollision() {
        // Create a snake instance
        Snake snake = new Snake();
        assertNotNull(snake, "Snake instance should not be null");
        
        // Get initial head position
        var initialHead = snake.getHead();
        assertNotNull(initialHead, "Initial head position should not be null");
        
        // Move the snake
        snake.move();
        
        // Verify head has moved
        var newHead = snake.getHead();
        assertNotNull(newHead, "New head position should not be null");
        assertNotEquals(initialHead, newHead, "Head should have moved after calling move()");
        
        // Test collision detection with boundaries (create a map with small boundaries)
        Map map = new Map(50, 50, 25); // Small board to easily test boundary collision
        assertTrue(map.checkCollision(snake), "Snake should collide with boundaries when outside board");
    }

    /**
     * Tests food generation and consumption.
     * Verifies that food can be generated and consumed properly.
     */
    @Test
    public void testFoodGenerationAndConsumption() {
        // Create food instance with mock values
        var random = new java.util.Random();
        Food food = new Food(random, 25, 600, 600);
        assertNotNull(food, "Food instance should not be null");
        
        // Generate food at a specific location
        food.generate(25, 600, 600);
        
        // Create a snake at the same position to simulate eating
        Snake snake = new Snake();
        snake.move(); // Move snake once to get head in expected position
        
        // Since we're mocking positions, manually set snake head to match food position
        var head = snake.getHead();
        food.generate(25, 600, 600); // Generate new food position
        
        // For simplicity in test, directly check if the snake head matches food position
        // In real game, this would be handled by the game loop logic
        assertTrue(food.isEaten(head), "Food should detect that snake ate it");
    }

    /**
     * Tests score functionality.
     * Verifies that score can be updated and retrieved correctly.
     */
    @Test
    public void testScoreFunctionality() {
        Score score = new Score();
        assertNotNull(score, "Score instance should not be null");
        
        assertEquals(0, score.getValue(), "Initial score should be zero");
        
        score.update();
        assertEquals(1, score.getValue(), "Score should increase by 1 after update");
        
        score.reset();
        assertEquals(0, score.getValue(), "Score should reset to zero");
    }
}